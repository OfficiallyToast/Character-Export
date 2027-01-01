//! Counts one item:  cargo run -- ACCOUNT_FOLDER ITEM_ID
use std::path::Path;
use std::process::ExitCode;

fn print(place: &str, count: Option<u64>) {
    match count {
        Some(count) => println!("{place} {count}"),
        None => println!("{place} unknown"),
    }
}

fn main() -> ExitCode {
    let args: Vec<String> = std::env::args().skip(1).collect();
    let item_id = args.get(1).and_then(|id| id.parse().ok());
    let (2, Some(item_id)) = (args.len(), item_id) else {
        eprintln!("Usage: character-export ACCOUNT_FOLDER ITEM_ID");
        return ExitCode::FAILURE;
    };
    match character_export::count_item(Path::new(&args[0]), item_id) {
        Ok(counts) => {
            print("bank", counts.bank);
            print("inventory", counts.inventory);
            print("equipment", counts.equipment);
            print("total", counts.total());
            ExitCode::SUCCESS
        }
        Err(error) => {
            eprintln!("Could not count the item: {error}");
            ExitCode::FAILURE
        }
    }
}
