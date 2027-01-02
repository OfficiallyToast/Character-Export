// Tests the parts of character_export.hpp that count_item doesn't use. Run it from the repository root.
#include "character_export.hpp"
#include <iostream>

static void check(bool passed, const char* what)
{
    if (!passed)
        throw std::runtime_error(what);
}

int main()
{
    namespace fs = std::filesystem;
    const fs::path fixtures = "examples/fixtures";
    const fs::path juniper = fixtures / "Juniper" / "standard";
    const fs::path copy = fs::temp_directory_path() / "character-export-cpp-test";
    try {
        check(character_export::accounts(fixtures).size() == 3, "accounts");
        check(character_export::load(juniper, "quests").at("dragon_slayer_ii") == "in_progress", "load");

        fs::remove_all(copy);
        fs::copy(juniper, copy);
        character_export::Watcher watcher(copy);
        check(watcher.poll().size() == 2, "first poll gives every file");
        check(watcher.poll().empty(), "nothing changed");
        std::ofstream(copy / "quests.json", std::ios::app) << '\n';
        check(watcher.poll() == std::vector<std::string>{"quests"}, "changed file");
        fs::remove_all(copy);
        return 0;
    } catch (const std::exception& error) {
        std::cerr << "Failed: " << error.what() << '\n';
        return 1;
    }
}
