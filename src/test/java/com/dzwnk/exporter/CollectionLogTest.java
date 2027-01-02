package com.dzwnk.exporter;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import com.google.gson.JsonElement;

import net.runelite.api.MenuAction;
import net.runelite.api.ScriptEvent;
import net.runelite.api.events.ScriptPreFired;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** Uses a small made-up log: two bosses that share item 103, and a raid with two items the game sends under other IDs. */
public class CollectionLogTest extends PluginTestBase {
	private static final int ITEM_SCRIPT = 4100;
	private static final int BOSSES_ENUM = 2103;
	private static final int RAIDS_ENUM = 2104;
	private static final int REPLACEMENTS_ENUM = 3721;
	private static final int ALTERNATIVES_ENUM = 2108;
	private static final int PAGE_NAME_PARAM = 689;
	private static final int PAGE_ITEMS_PARAM = 690;

	@Before
	public void addPages() {
		game.enums.put(BOSSES_ENUM, new FakeGameData(1, 2));
		game.enums.put(RAIDS_ENUM, new FakeGameData(3));
		addPage(1, "Kree'arra", 101, 102, 103);
		addPage(2, "Zulrah", 103, 104);
		addPage(3, "Chambers of Xeric", 105, 106);
		game.enums.put(REPLACEMENTS_ENUM, new FakeGameData().with(105, 205));
		game.enums.put(ALTERNATIVES_ENUM, new FakeGameData().with(106, 306));
		setCounts(3, 5);
	}

	private void addPage(int structId, String name, int... items) {
		int itemsEnum = 7000 + structId;
		game.structs.put(structId, new FakeGameData().with(PAGE_NAME_PARAM, name).with(PAGE_ITEMS_PARAM, itemsEnum));
		game.enums.put(itemsEnum, new FakeGameData(items));
	}

	private void setCounts(int obtained, int total) {
		game.varps.put(VarPlayerID.COLLECTION_COUNT, obtained);
		game.varps.put(VarPlayerID.COLLECTION_COUNT_MAX, total);
	}

	private void openLog() {
		game.collectionLogOpen = true;
	}

	private void closeLog() {
		game.collectionLogOpen = false;
		tick();
	}

	/** The game sends one of these per item, first when Search opens and also when a page is opened. */
	private void sendItem(int id, int quantity) {
		ScriptPreFired event = new ScriptPreFired(ITEM_SCRIPT);
		event.setScriptEvent(FakeObject.create(ScriptEvent.class,
			Map.of("getArguments", new Object[]{ITEM_SCRIPT, id, quantity})));
		game.insideEvent = true;
		plugin.onScriptPreFired(event);
		game.insideEvent = false;
	}

	private void readWholeLog() {
		openLog();
		tick();
		sendItem(101, 7);
		sendItem(103, 2);
		sendItem(205, 1);
		closeLog();
	}

	/** The saved page as "id:quantity". */
	private String savedPage(String tab, String page) {
		StringBuilder text = new StringBuilder();
		for (Map.Entry<String, JsonElement> item : at(saved("collection_log"), tab, page).getAsJsonObject().entrySet()) {
			assertEquals(item.getKey(), at(item.getValue(), "id").getAsString());
			assertEquals("item" + item.getKey(), at(item.getValue(), "name").getAsString());
			text.append(item.getKey()).append(':').append(at(item.getValue(), "quantity")).append(' ');
		}
		return text.toString().trim();
	}

	private int savedCount(String key) {
		return at(saved("collection_log"), key).getAsInt();
	}

	@Test
	public void opensSearchOnceWithTheOnlyAllowedAction() {
		login();
		openLog();
		tick();
		assertEquals("Not while the log is loading", 0, game.menuActions);
		tick();
		assertEquals(1, game.menuActions);
		assertEquals("Goes back to the normal log", 1, game.collectionLogRedraws);
		// The Plugin Hub rejects any other menuAction
		assertArrayEquals(new Object[]{-1, InterfaceID.Collection.SEARCH_TOGGLE, MenuAction.CC_OP, 1, -1, "Search", null},
			game.lastMenuAction);
		ticks(10);
		assertEquals(1, game.menuActions);
	}

	@Test
	public void leavesOpenSearchAlone() {
		login();
		game.collectionSearchOpen = true;
		openLog();
		ticks(3);
		assertEquals(0, game.menuActions);
	}

	@Test
	public void doesNothingIfTheLogClosesStraightAway() {
		login();
		openLog();
		tick();
		closeLog();
		ticks(2);
		assertEquals(0, game.menuActions);
	}

	@Test
	public void savesEveryItem() {
		login();
		openLog();
		ticks(2);
		sendItem(101, 7);
		tick(); // Items can take more than one tick
		sendItem(103, 2);
		sendItem(205, 1); // What the game sends for 105
		sendItem(306, 3); // The same for 106
		logout();
		assertEquals("101:7 102:0 103:2", savedPage("bosses", "kreearra"));
		assertEquals("103:2 104:0", savedPage("bosses", "zulrah"));
		assertEquals("Saved under the ID of the real item", "105:1 106:3", savedPage("raids", "chambers_of_xeric"));
	}

	@Test
	public void keepsSavedItemsAndAddsNewOnes() {
		login();
		readWholeLog();
		relog();
		openLog();
		sendItem(102, 4);
		closeLog();
		logout();
		assertEquals("101:7 102:4 103:2", savedPage("bosses", "kreearra"));
	}

	@Test
	public void ignoresSomeoneElsesLog() {
		login();
		readWholeLog();
		int actionsBefore = game.menuActions;
		game.varbits.put(VarbitID.COLLECTION_POH_HOST_BOOK_OPEN, 1);
		openLog();
		ticks(3);
		for (int id : new int[]{101, 102, 103, 104, 205}) {
			sendItem(id, 99);
		}
		logout();
		assertEquals(actionsBefore, game.menuActions);
		assertEquals("101:7 102:0 103:2", savedPage("bosses", "kreearra"));
	}

	@Test
	public void savesTheCounts() {
		login();
		logout();
		assertEquals(3, savedCount("obtained"));
		assertEquals(5, savedCount("total"));

		login();
		changeVarp(VarPlayerID.COLLECTION_COUNT, 4);
		changeVarp(VarPlayerID.COLLECTION_COUNT_MAX, 6);
		logout();
		assertEquals(4, savedCount("obtained"));
		assertEquals(6, savedCount("total"));
	}
}
