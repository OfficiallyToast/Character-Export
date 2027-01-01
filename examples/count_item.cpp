// Counts one item:  count_item ACCOUNT_FOLDER ITEM_ID
#include "character_export.hpp"
#include <iostream>

static void print(const char* place, const character_export::Count& count)
{
    std::cout << place << ' ' << (count ? std::to_string(*count) : "unknown") << '\n';
}

int main(int argc, char** argv)
{
    if (argc != 3) {
        std::cerr << "Usage: count_item ACCOUNT_FOLDER ITEM_ID\n";
        return 1;
    }
    try {
        const auto counts = character_export::count_item(argv[1], std::stoi(argv[2]));
        print("bank", counts.bank);
        print("inventory", counts.inventory);
        print("equipment", counts.equipment);
        print("total", counts.total());
        return 0;
    } catch (const std::exception& error) {
        std::cerr << "Could not count the item: " << error.what() << '\n';
        return 1;
    }
}
