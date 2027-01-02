# Examples

Provided are some readers that consume the json files from this plugin. Use these as a basis for your own tools if you want to write some sort of static analysis tool.

| Language | File | Needs |
|---|---|---|
| Python | `character_export.py` | Python 3.9 |
| JavaScript | `character_export.js` | Node.js |
| C++ | `character_export.hpp` | C++17 and [nlohmann/json](https://github.com/nlohmann/json) |
| Rust | `rust/` | Cargo |

`viewer.html` shows an `items.json` file in your local directory, it is not published.

## Execution

There is example data in `fixtures/` that you can use to test your tool. Find below commands that will execute the example readers against the example data. The handlers count how many coins (995) you have in each storage container and print:

```
bank 2147483652
inventory 200
equipment 0
total 2147483852
```

### Python
```
python examples/character_export.py examples/fixtures/Juniper/standard 995
```
### Javascript
```
node examples/character_export.js examples/fixtures/Juniper/standard 995
```
### Rust
```
cargo run --manifest-path examples/rust/Cargo.toml -- examples/fixtures/Juniper/standard 995
```
### C++
```
g++ -std=c++17 examples/count_item.cpp -o count_item && ./count_item examples/fixtures/Juniper/standard 995
```
### All

`test_examples.py` runs every reader on the same accounts. It skips C++ and Rust if they aren't
installed.
```
python examples/test_examples.py
```

The real exported files are found at `.runelite/plugin-data/character-export/<player name>/<world type>/` in your user
folder. Normal worlds use `standard`. Leagues and Deadman have their own folders, such as `demonic_pacts_league` and
`deadman`, so their items never mix with your main game's.

## Important notes

- Every file has a `version`, an `exported_at` time and the `data`. The readers stop if the version isn't 2.
- `null` means the plugin hasn't seen the value yet. It doesn't mean 0 or empty.
- An item with a quantity of 0 is a bank placeholder, so the player doesn't own it.
- Items are stored by ID, such as `data.bank.items["995"].quantity`. An ID that isn't there means the player has none.
- Every container has a `last_seen` time. The bank, seed vault, looting bag and group storage only update when opened, so
  theirs can be old.
- Group storage is shared, so be aware someone else may change it without an export being created.
- Quantities can be larger than 2,147,483,647, so use a 64-bit number.
