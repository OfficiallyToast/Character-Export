// Tests character_export.js and viewer.html. Run with:  node examples/test_character_export.js
'use strict';
const assert = require('node:assert/strict');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const vm = require('node:vm');
const {accounts, load, Watcher} = require('./character_export.js');

const fixtures = path.join(__dirname, 'fixtures');
const juniper = path.join(fixtures, 'Juniper', 'standard');

function testReader() {
    assert.deepEqual(accounts(fixtures), [
        path.join(fixtures, 'Iron Pebble', 'standard'),
        path.join(fixtures, 'Juniper', 'demonic_pacts_league'),
        juniper,
    ]);
    assert.equal(load(juniper, 'quests').dragon_slayer_ii, 'in_progress');

    const copy = fs.mkdtempSync(path.join(os.tmpdir(), 'character-export-'));
    try {
        fs.cpSync(juniper, copy, {recursive: true});
        const watcher = new Watcher(copy);
        assert.deepEqual(watcher.poll(), ['items', 'quests']);
        assert.deepEqual(watcher.poll(), []);
        fs.appendFileSync(path.join(copy, 'quests.json'), '\n');
        assert.deepEqual(watcher.poll(), ['quests']);
    } finally {
        fs.rmSync(copy, {recursive: true});
    }
}

/** Just enough of a web page to run the viewer's script. */
class FakeElement {
    constructor() {
        this.children = [];
        this.value = '';
        this.textContent = '';
    }

    append(...children) {
        this.children.push(...children);
    }

    replaceChildren(...children) {
        this.children = children;
    }

    get allText() {
        return [this.textContent, ...this.children.map(child => child.allText)].join(' ');
    }
}

async function testViewer() {
    const page = {};
    const html = fs.readFileSync(path.join(__dirname, 'viewer.html'), 'utf8');
    const script = html.split('<script>')[1].split('</script>')[0];
    vm.runInNewContext(script, {document: {
        getElementById: id => page[id] ??= new FakeElement(),
        createElement: () => new FakeElement(),
    }});
    const open = async text => {
        page.file.files = [{name: 'items.json', size: text.length, text: async () => text}];
        await page.file.onchange();
    };

    assert.match(page.rows.allText, /Coins/, 'The built-in example is shown first');

    await open(fs.readFileSync(path.join(juniper, 'items.json'), 'utf8'));
    assert.equal(page.problem.textContent, '');
    assert.equal(page.rows.children.length, 7);
    assert.match(page.rows.allText, /Rune sword.*Placeholder/);
    assert.match(page.cards.allText, /Group storage.*Not opened yet/);

    page.search.value = 'torstol';
    page.search.oninput();
    assert.equal(page.rows.children.length, 1);
    page.search.value = '995';
    page.search.oninput();
    assert.equal(page.rows.children.length, 2);

    await open(fs.readFileSync(path.join(fixtures, 'Iron Pebble', 'standard', 'items.json'), 'utf8'));
    assert.equal(page.rows.children.length, 1);

    for (const bad of ['{oops', 'null', '{"version": 1, "data": {}}', '{"version": 2, "data": {"attack": {}}}',
        fs.readFileSync(path.join(juniper, 'quests.json'), 'utf8')]) {
        await open(bad);
        assert.notEqual(page.problem.textContent, '', bad);
        assert.equal(page.rows.children.length, 1, 'The last good file stays on screen');
    }
}

testReader();
testViewer().then(() => console.log('OK'));
