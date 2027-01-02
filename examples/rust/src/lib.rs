//! Reads Character Export files.
use serde_json::Value;
use std::collections::BTreeMap;
use std::error::Error;
use std::fs;
use std::io;
use std::path::{Path, PathBuf};
use std::time::SystemTime;

const VERSION: u64 = 2;

fn exported_files(folder: &Path) -> io::Result<Vec<PathBuf>> {
    let mut files = Vec::new();
    for entry in fs::read_dir(folder)? {
        let path = entry?.path();
        if path.extension().is_some_and(|extension| extension == "json") {
            files.push(path);
        }
    }
    Ok(files)
}

/// Every folder with exported files, such as `Juniper/standard`. Leagues and Deadman have their own folders.
/// The root is `.runelite/plugin-data/character-export` in the user's home.
pub fn accounts(root: &Path) -> io::Result<Vec<PathBuf>> {
    let mut folders = Vec::new();
    for player in fs::read_dir(root)? {
        let player = player?.path();
        if !player.is_dir() {
            continue;
        }
        for world_type in fs::read_dir(player)? {
            let path = world_type?.path();
            if path.is_dir() && !exported_files(&path)?.is_empty() {
                folders.push(path);
            }
        }
    }
    folders.sort();
    Ok(folders)
}

/// The data in one file, such as `load(folder, "quests")?["dragon_slayer_ii"]`.
pub fn load(folder: &Path, name: &str) -> Result<Value, Box<dyn Error>> {
    let text = fs::read_to_string(folder.join(format!("{name}.json")))?;
    let mut document: Value = serde_json::from_str(&text)?;
    if document["version"] != VERSION {
        return Err(format!("{name}.json has version {}, expected {VERSION}", document["version"]).into());
    }
    Ok(document["data"].take())
}

/// How many the player has in each place. `None` means the plugin hasn't seen that place yet, so it isn't 0.
pub struct ItemCount {
    pub bank: Option<u64>,
    pub inventory: Option<u64>,
    pub equipment: Option<u64>,
}

impl ItemCount {
    /// `None` if any place hasn't been seen.
    pub fn total(&self) -> Option<u64> {
        Some(self.bank? + self.inventory? + self.equipment?)
    }
}

pub fn count_item(folder: &Path, item_id: u64) -> Result<ItemCount, Box<dyn Error>> {
    let items = load(folder, "items")?;
    Ok(ItemCount {
        bank: count_in(&items, "bank", item_id)?,
        inventory: count_in(&items, "inventory", item_id)?,
        equipment: count_in(&items, "equipment", item_id)?,
    })
}

fn count_in(items: &Value, place: &str, item_id: u64) -> Result<Option<u64>, Box<dyn Error>> {
    let container = items.get(place).ok_or_else(|| format!("items.json has no {place}"))?;
    if container.is_null() {
        return Ok(None);
    }
    let items = container["items"].as_object().ok_or_else(|| format!("{place} has no items"))?;
    match items.get(&item_id.to_string()) {
        Some(item) => Ok(Some(item["quantity"].as_u64().ok_or("an item has no quantity")?)),
        None => Ok(Some(0)),
    }
}

/// Call `poll()` every few seconds to find out which files changed.
pub struct Watcher {
    folder: PathBuf,
    seen: BTreeMap<String, (SystemTime, u64)>,
}

impl Watcher {
    pub fn new(folder: &Path) -> Self {
        Watcher { folder: folder.to_owned(), seen: BTreeMap::new() }
    }

    /// Names of the files that are new or changed since the last call. The first call gives all of them.
    pub fn poll(&mut self) -> io::Result<Vec<String>> {
        let mut current = BTreeMap::new();
        for file in exported_files(&self.folder)? {
            let metadata = fs::metadata(&file)?;
            let name = file.file_stem().unwrap_or_default().to_string_lossy().into_owned();
            current.insert(name, (metadata.modified()?, metadata.len()));
        }
        let changed = current
            .iter()
            .filter(|(name, stamp)| self.seen.get(*name) != Some(*stamp))
            .map(|(name, _)| name.clone())
            .collect();
        self.seen = current;
        Ok(changed)
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn reads_the_sample_accounts() {
        let fixtures = Path::new(env!("CARGO_MANIFEST_DIR")).join("../fixtures");
        assert_eq!(accounts(&fixtures).unwrap().len(), 3);
        let juniper = fixtures.join("Juniper/standard");
        assert_eq!(load(&juniper, "quests").unwrap()["dragon_slayer_ii"], "in_progress");
        let mut watcher = Watcher::new(&juniper);
        assert_eq!(watcher.poll().unwrap(), ["items", "quests"]);
        assert!(watcher.poll().unwrap().is_empty());
    }
}
