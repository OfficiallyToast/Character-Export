// Reads Character Export files. Needs C++17 and the nlohmann/json header.
#pragma once
#include <cstdint>
#include <filesystem>
#include <fstream>
#include <map>
#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>
#include <nlohmann/json.hpp>

namespace character_export {
namespace fs = std::filesystem;
using json = nlohmann::json;

constexpr int VERSION = 2;

inline std::vector<fs::path> exported_files(const fs::path& folder)
{
    std::vector<fs::path> files;
    for (const auto& entry : fs::directory_iterator(folder))
        if (entry.path().extension() == ".json")
            files.push_back(entry.path());
    return files;
}

/// Every folder with exported files, such as Juniper/standard. Leagues and Deadman have their own folders.
/// The root is .runelite/plugin-data/character-export in the user's home.
inline std::vector<fs::path> accounts(const fs::path& root)
{
    std::vector<fs::path> folders;
    for (const auto& player : fs::directory_iterator(root)) {
        if (!player.is_directory())
            continue;
        for (const auto& world_type : fs::directory_iterator(player))
            if (world_type.is_directory() && !exported_files(world_type.path()).empty())
                folders.push_back(world_type.path());
    }
    return folders;
}

/// The data in one file, such as load(folder, "quests").at("dragon_slayer_ii").
inline json load(const fs::path& folder, const std::string& name)
{
    std::ifstream file(folder / (name + ".json"));
    if (!file)
        throw std::runtime_error("could not open " + name + ".json");
    const json document = json::parse(file);
    if (document.at("version") != VERSION)
        throw std::runtime_error(name + ".json has version " + document.at("version").dump()
            + ", expected " + std::to_string(VERSION));
    return document.at("data");
}

/// Empty means the plugin hasn't seen that place yet, so it isn't 0.
using Count = std::optional<std::uint64_t>;

struct ItemCount {
    Count bank, inventory, equipment;

    /// Empty if any place hasn't been seen.
    Count total() const
    {
        if (!bank || !inventory || !equipment)
            return std::nullopt;
        return *bank + *inventory + *equipment;
    }
};

inline Count count_in(const json& container, int item_id)
{
    if (container.is_null())
        return std::nullopt;
    const json& items = container.at("items");
    const auto item = items.find(std::to_string(item_id));
    return item == items.end() ? 0 : item->at("quantity").get<std::uint64_t>();
}

/// How many the player has in each place.
inline ItemCount count_item(const fs::path& folder, int item_id)
{
    const json items = load(folder, "items");
    return {
        count_in(items.at("bank"), item_id),
        count_in(items.at("inventory"), item_id),
        count_in(items.at("equipment"), item_id),
    };
}

/// Call poll() every few seconds to find out which files changed.
class Watcher {
    using Stamp = std::pair<fs::file_time_type, std::uintmax_t>;
    fs::path folder;
    std::map<std::string, Stamp> seen;

public:
    explicit Watcher(fs::path folder) : folder(std::move(folder)) {}

    /// Names of the files that are new or changed since the last call. The first call gives all of them.
    std::vector<std::string> poll()
    {
        std::map<std::string, Stamp> current;
        std::vector<std::string> changed;
        for (const auto& file : exported_files(folder))
            current[file.stem().string()] = {fs::last_write_time(file), fs::file_size(file)};
        for (const auto& [name, stamp] : current) {
            const auto previous = seen.find(name);
            if (previous == seen.end() || previous->second != stamp)
                changed.push_back(name);
        }
        seen = std::move(current);
        return changed;
    }
};
}
