package com.dzwnk.exporter;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Map;

import org.junit.Before;
import org.junit.Test;

import com.google.gson.JsonElement;

import net.runelite.api.MenuAction;
import net.runelite.api.ScriptEvent;
import net.runelite.api.events.ScriptPreFired;
import net.runelite.api.events.WidgetLoaded;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** Uses a small made-up log: two bosses that share item 103, and a raid with an item the log shows as another. */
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
		addPage(3, "Chambers of Xeric", 105);
		game.enums.put(REPLACEMENTS_ENUM, new FakeGameData().with(105, 205));
		game.enums.put(ALTERNATIVES_ENUM, new FakeGameData().with(205, 305));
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
		WidgetLoaded event = new WidgetLoaded();
		event.setGroupId(InterfaceID.COLLECTION);
		game.insideEvent = true;
		plugin.onWidgetLoaded(event);
		game.insideEvent = false;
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
		sendItem(105, 1);
		ticks(3);
	}

	/** The saved page as "id:quantity", or "null". */
	private String savedPage(String tab, String page) {
		JsonElement items = at(saved("collection_log"), tab, page);
		if (items.isJsonNull()) {
			return "null";
		}
		StringBuilder text = new StringBuilder();
		for (JsonElement item : items.getAsJsonArray()) {
			text.append(at(item, "id")).append(':').append(at(item, "quantity")).append(' ');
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
		ticks(2);
		assertEquals(0, game.menuActions);
	}

	@Test
	public void doesNothingIfTheLogClosesStraightAway() {
		login();
		openLog();
		game.collectionLogOpen = false;
		ticks(2);
		assertEquals(0, game.menuActions);
	}

	@Test
	public void savesFullRead() {
		login();
		openLog();
		tick();
		sendItem(101, 7);
		tick(); // Items can take more than one tick
		sendItem(103, 2);
		sendItem(105, 1);
		ticks(3);
		logout();
		assertEquals("101:7 102:0 103:2", savedPage("bosses", "kreearra"));
		assertEquals("103:2 104:0", savedPage("bosses", "zulrah"));
		assertEquals("Saved under the ID the log shows", "205:1", savedPage("raids", "chambers_of_xeric"));
		assertFalse(at(saved("collection_log"), "synced_at").isJsonNull());
	}

	@Test
	public void partialReadBeforeTheFirstFullOneStaysNull() {
		login();
		openLog();
		tick();
		sendItem(101, 1);
		ticks(3);
		logout();
		assertEquals("null", savedPage("bosses", "kreearra"));
		assertTrue(at(saved("collection_log"), "synced_at").isJsonNull());
		assertEquals(3, savedCount("obtained"));
	}

	@Test
	public void partialReadAfterwardsOnlyAdds() {
		login();
		readWholeLog();
		logout();
		String syncedAt = at(saved("collection_log"), "synced_at").getAsString();
		login();
		sendItem(102, 4);
		ticks(3);
		logout();
		assertEquals("101:7 102:4 103:2", savedPage("bosses", "kreearra"));
		assertEquals(syncedAt, at(saved("collection_log"), "synced_at").getAsString());
	}

	@Test
	public void nextFullReadReplacesEverything() {
		login();
		readWholeLog();
		changeVarp(VarPlayerID.COLLECTION_COUNT, 1);
		sendItem(305, 3); // The raid item's other ID
		ticks(3);
		logout();
		assertEquals("101:0 102:0 103:0", savedPage("bosses", "kreearra"));
		assertEquals("205:3", savedPage("raids", "chambers_of_xeric"));
	}

	@Test
	public void newItemIsAddedWhilePlaying() {
		login();
		readWholeLog();
		changeVarp(VarPlayerID.COLLECTION_COUNT, 4);
		changeVarp(VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM0_DATE, 102); // A date, not an item ID
		changeVarp(VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM0, 104);
		changeVarp(VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM1, 101); // Already has 7
		logout();
		assertEquals("103:2 104:1", savedPage("bosses", "zulrah"));
		assertEquals("101:7 102:0 103:2", savedPage("bosses", "kreearra"));
		assertEquals(4, savedCount("obtained"));
	}

	@Test
	public void ignoresSomeoneElsesLog() {
		login();
		readWholeLog();
		int actionsBefore = game.menuActions;
		game.varbits.put(VarbitID.COLLECTION_POH_HOST_BOOK_OPEN, 1);
		openLog();
		ticks(2);
		for (int id : new int[]{101, 102, 103, 104, 205}) {
			sendItem(id, 99);
		}
		changeVarp(VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM1, 102);
		ticks(3);
		logout();
		assertEquals(actionsBefore, game.menuActions);
		assertEquals("101:7 102:0 103:2", savedPage("bosses", "kreearra"));
	}

	@Test
	public void keepsSavedCountsUntilTheGameSendsThem() {
		login();
		logout();
		setCounts(0, 0);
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

	@Test
	public void hopDropsHalfReadLog() {
		login();
		readWholeLog();
		sendItem(101, 50);
		startHop();
		sendItem(101, 60);
		finishHop();
		ticks(4);
		logout();
		assertEquals("101:7 102:0 103:2", savedPage("bosses", "kreearra"));
	}
}
