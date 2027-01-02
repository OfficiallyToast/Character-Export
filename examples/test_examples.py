"""Runs every reader on the same sample accounts. Skips C++ and Rust if they aren't installed.

Run with:  python examples/test_examples.py
"""
import json
import shutil
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

import character_export

ROOT = Path(__file__).resolve().parents[1]
EXAMPLES = ROOT / "examples"
FIXTURES = EXAMPLES / "fixtures"
JUNIPER = FIXTURES / "Juniper" / "standard"
BUILD = ROOT / "build" / "examples"

COINS = 995
RUNE_SWORD = 1289
UNOWNED = 1


def run(command):
    return subprocess.run([str(part) for part in command], cwd=ROOT, capture_output=True, text=True)


class ReaderTests:
    """The same checks for each language. Subclasses give the command to run."""
    command = None

    def count(self, folder, item_id):
        result = run([*self.command, folder, item_id])
        self.assertEqual(0, result.returncode, result.stderr)
        return result.stdout.split()

    def test_adds_up_every_place(self):
        self.assertEqual("bank 2147483652 inventory 200 equipment 0 total 2147483852".split(),
                         self.count(JUNIPER, COINS))

    def test_placeholders_are_not_owned(self):
        self.assertEqual("bank 0 inventory 0 equipment 1 total 1".split(), self.count(JUNIPER, RUNE_SWORD))

    def test_unowned_item_is_zero(self):
        self.assertEqual("bank 0 inventory 0 equipment 0 total 0".split(), self.count(JUNIPER, UNOWNED))

    def test_leagues_are_separate(self):
        self.assertEqual("bank unknown inventory 50 equipment 0 total unknown".split(),
                         self.count(FIXTURES / "Juniper" / "demonic_pacts_league", COINS))

    def test_unopened_bank_is_unknown(self):
        self.assertEqual("bank unknown inventory 25 equipment 0 total unknown".split(),
                         self.count(FIXTURES / "Iron Pebble" / "standard", COINS))

    def test_unusable_files_fail(self):
        document = json.loads((JUNIPER / "items.json").read_text(encoding="utf-8"))
        cases = {
            "missing": None,
            "broken": "{oops",
            "other version": json.dumps({**document, "version": 3}),
            "no version": json.dumps({"data": document["data"]}),
            "no bank": json.dumps({**document, "data": {"inventory": None, "equipment": None}}),
        }
        for name, text in cases.items():
            with self.subTest(name), tempfile.TemporaryDirectory() as folder:
                if text is not None:
                    (Path(folder) / "items.json").write_text(text, encoding="utf-8")
                result = run([*self.command, folder, COINS])
                self.assertNotEqual(0, result.returncode)
                self.assertEqual("", result.stdout)
                self.assertIn("Could not count the item", result.stderr)


class PythonTest(ReaderTests, unittest.TestCase):
    command = [sys.executable, EXAMPLES / "character_export.py"]

    def test_accounts_and_load(self):
        self.assertEqual([FIXTURES / "Iron Pebble" / "standard", FIXTURES / "Juniper" / "demonic_pacts_league", JUNIPER],
                         character_export.accounts(FIXTURES))
        self.assertEqual("in_progress", character_export.load(JUNIPER, "quests")["dragon_slayer_ii"])

    def test_watcher(self):
        with tempfile.TemporaryDirectory() as temp:
            folder = Path(temp) / "Juniper"
            shutil.copytree(JUNIPER, folder)
            watcher = character_export.Watcher(folder)
            self.assertEqual(["items", "quests"], watcher.poll())
            self.assertEqual([], watcher.poll())
            with (folder / "quests.json").open("a") as file:
                file.write("\n")
            self.assertEqual(["quests"], watcher.poll())


@unittest.skipUnless(shutil.which("node"), "Node.js isn't installed")
class JavaScriptTest(ReaderTests, unittest.TestCase):
    command = ["node", EXAMPLES / "character_export.js"]

    def test_library_and_viewer(self):
        result = run(["node", EXAMPLES / "test_character_export.js"])
        self.assertEqual(0, result.returncode, result.stderr)


class CppTest(ReaderTests, unittest.TestCase):
    command = [BUILD / "count_item"]

    @classmethod
    def setUpClass(cls):
        compiler = shutil.which("g++") or shutil.which("clang++")
        if not compiler:
            raise unittest.SkipTest("g++ or clang++ isn't installed")
        BUILD.mkdir(parents=True, exist_ok=True)
        for name in ("count_item", "test_character_export"):
            result = run([compiler, "-std=c++17", "-Wall", "-Wextra", EXAMPLES / f"{name}.cpp", "-o", BUILD / name])
            if "nlohmann/json.hpp" in result.stderr and result.returncode:
                raise unittest.SkipTest("The nlohmann/json header isn't installed")
            if result.returncode:
                raise AssertionError(result.stderr)

    def test_library(self):
        result = run([BUILD / "test_character_export"])
        self.assertEqual(0, result.returncode, result.stderr)


@unittest.skipUnless(shutil.which("cargo"), "Rust isn't installed")
class RustTest(ReaderTests, unittest.TestCase):
    command = [BUILD / "debug" / "character-export"]
    manifest = ["--manifest-path", EXAMPLES / "rust" / "Cargo.toml", "--target-dir", BUILD]

    @classmethod
    def setUpClass(cls):
        result = run(["cargo", "build", *cls.manifest])
        if result.returncode:
            raise AssertionError(result.stderr)

    def test_library(self):
        result = run(["cargo", "test", *self.manifest])
        self.assertEqual(0, result.returncode, result.stderr)


if __name__ == "__main__":
    unittest.main()
