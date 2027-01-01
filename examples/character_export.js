// Reads Character Export files. Needs Node.js and no packages.
//
// Counts one item:  node character_export.js ACCOUNT_FOLDER ITEM_ID
'use strict';
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');

const ROOT = path.join(os.homedir(), '.runelite', 'plugin-data', 'character-export');
const VERSION = 2;
const OWNED = ['bank', 'inventory', 'equipment'];

function exportedFiles(folder) {
    return fs.readdirSync(folder).filter(file => file.endsWith('.json')).sort();
}

/** The folder of every exported account. */
function accounts(root = ROOT) {
    return fs.readdirSync(root, {withFileTypes: true})
        .filter(entry => entry.isDirectory())
        .map(entry => path.join(root, entry.name))
        .filter(folder => exportedFiles(folder).length > 0)
        .sort();
}

/** The data in one file, such as load(folder, 'quests').dragon_slayer_ii. */
function load(folder, name) {
    const document = JSON.parse(fs.readFileSync(path.join(folder, name + '.json'), 'utf8'));
    if (document.version !== VERSION) {
        throw new Error(`${name}.json has version ${document.version}, expected ${VERSION}`);
    }
    return document.data;
}

/** How many the player has in each place. null means the plugin hasn't seen that place yet, so it isn't 0. */
function countItem(folder, itemId) {
    const items = load(folder, 'items');
    const counts = {};
    for (const place of OWNED) {
        const container = items[place];
        if (container === null) {
            counts[place] = null;
            continue;
        }
        const list = Array.isArray(container) ? container : container.items; // The bank also has a seen_at time
        counts[place] = list.filter(item => item.id === itemId).reduce((sum, item) => sum + item.quantity, 0);
    }
    return counts;
}

/** Call poll() every few seconds to find out which files changed. */
class Watcher {
    constructor(folder) {
        this.folder = folder;
        this.seen = new Map();
    }

    /** Names of the files that are new or changed since the last call. The first call gives all of them. */
    poll() {
        const current = new Map();
        for (const file of exportedFiles(this.folder)) {
            const stat = fs.statSync(path.join(this.folder, file));
            current.set(path.basename(file, '.json'), `${stat.mtimeMs} ${stat.size}`);
        }
        const changed = [...current.keys()].filter(name => this.seen.get(name) !== current.get(name));
        this.seen = current;
        return changed;
    }
}

function main(args) {
    const itemId = Number(args[1]);
    if (args.length !== 2 || !Number.isInteger(itemId)) {
        console.error('Usage: node character_export.js ACCOUNT_FOLDER ITEM_ID');
        process.exitCode = 1;
        return;
    }
    try {
        const counts = countItem(args[0], itemId);
        const values = Object.values(counts);
        counts.total = values.includes(null) ? null : values.reduce((sum, count) => sum + count, 0);
        for (const [place, count] of Object.entries(counts)) {
            console.log(place, count === null ? 'unknown' : String(count));
        }
    } catch (error) {
        console.error('Could not count the item: ' + error.message);
        process.exitCode = 1;
    }
}

if (require.main === module) {
    main(process.argv.slice(2));
}
module.exports = {ROOT, accounts, load, countItem, Watcher};
