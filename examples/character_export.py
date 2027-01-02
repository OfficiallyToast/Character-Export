"""Reads Character Export files. Needs Python 3.9 or newer and no packages.

Counts one item:  python character_export.py ACCOUNT_FOLDER ITEM_ID
"""
import json
import sys
from pathlib import Path

ROOT = Path.home() / ".runelite" / "plugin-data" / "character-export"
VERSION = 2
OWNED = ("bank", "inventory", "equipment")


def accounts(root=ROOT):
    """Every folder with exported files, such as Juniper/standard. Leagues and Deadman have their own folders."""
    return sorted(folder for folder in Path(root).glob("*/*") if folder.is_dir() and any(folder.glob("*.json")))


def load(folder, name):
    """The data in one file, such as load(folder, "quests")["dragon_slayer_ii"]."""
    document = json.loads((Path(folder) / f"{name}.json").read_text(encoding="utf-8"))
    if document["version"] != VERSION:
        raise ValueError(f"{name}.json has version {document['version']}, expected {VERSION}")
    return document["data"]


def count_item(folder, item_id):
    """How many the player has in each place. None means the plugin hasn't seen that place yet, so it isn't 0."""
    items = load(folder, "items")
    counts = {}
    for place in OWNED:
        container = items[place]
        if container is None:
            counts[place] = None
            continue
        item = container["items"].get(str(item_id))
        counts[place] = item["quantity"] if item else 0
    return counts


class Watcher:
    """Call poll() every few seconds to find out which files changed."""

    def __init__(self, folder):
        self.folder = Path(folder)
        self.seen = {}

    def poll(self):
        """Names of the files that are new or changed since the last call. The first call gives all of them."""
        current = {}
        for file in self.folder.glob("*.json"):
            stat = file.stat()
            current[file.stem] = (stat.st_mtime_ns, stat.st_size)
        changed = sorted(name for name, stamp in current.items() if self.seen.get(name) != stamp)
        self.seen = current
        return changed


def main():
    if len(sys.argv) != 3:
        sys.exit("Usage: python character_export.py ACCOUNT_FOLDER ITEM_ID")
    try:
        counts = count_item(sys.argv[1], int(sys.argv[2]))
    except (OSError, ValueError, KeyError, TypeError) as error:
        sys.exit(f"Could not count the item: {error}")
    counts["total"] = None if None in counts.values() else sum(counts.values())
    for place, count in counts.items():
        print(place, "unknown" if count is None else count)


if __name__ == "__main__":
    main()
