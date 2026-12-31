package com.dzwnk.exporter;

import java.util.HashMap;
import java.util.Map;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.MenuAction;
import net.runelite.api.events.ScriptPreFired;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;
import net.runelite.api.widgets.Widget;

/**
 * Reads the whole collection log each time the player opens it.
 * The game only sends every item when the log's Search is opened, so this opens it and goes straight back.
 */
@Slf4j
class CollectionLogReader {
	// RuneLite has no names for these scripts
	/** Runs once for each obtained item. Its arguments start with the script ID, item ID and quantity. */
	private static final int ITEM_SCRIPT = 4100;
	/** Draws the normal log. */
	private static final int INIT_SCRIPT = 2240;
	/** The items have all arrived once none have come in for this long. */
	private static final int QUIET_TICKS = 2;

	private final Client client;
	private final Map<Integer, Integer> items = new HashMap<>();
	private int lastItemTick;
	private boolean opened = false;
	private int openedTick;

	CollectionLogReader(Client client) {
		this.client = client;
	}

	void reset() {
		items.clear();
		opened = false;
	}

	void onWidgetLoaded(int groupId) {
		if (groupId == InterfaceID.COLLECTION) {
			opened = true;
			openedTick = client.getTickCount();
		}
	}

	void onScriptPreFired(ScriptPreFired event) {
		if (event.getScriptId() != ITEM_SCRIPT || event.getScriptEvent() == null || isSomeoneElsesLog()) {
			return;
		}
		Object[] arguments = event.getScriptEvent().getArguments();
		if (arguments == null || arguments.length < 3) {
			return;
		}
		items.put((Integer) arguments[1], (Integer) arguments[2]);
		lastItemTick = client.getTickCount();
	}

	/** Opens Search on the tick after the log was opened, as the log isn't drawn yet before that. */
	void onGameTick() {
		if (opened && client.getTickCount() > openedTick) {
			opened = false;
			requestItems();
		}
	}

	boolean hasItems() {
		return !items.isEmpty() && client.getTickCount() >= lastItemTick + QUIET_TICKS;
	}

	/** False if only some items arrived, such as when the log was closed early. */
	boolean isComplete() {
		int obtained = client.getVarpValue(VarPlayerID.COLLECTION_COUNT);
		log.debug("Read {} of {} collection log items", items.size(), obtained);
		return obtained > 0 && items.size() >= obtained;
	}

	Map<Integer, Integer> takeItems() {
		Map<Integer, Integer> taken = new HashMap<>(items);
		items.clear();
		return taken;
	}

	private void requestItems() {
		Widget log = client.getWidget(InterfaceID.Collection.FRAME);
		Widget search = client.getWidget(InterfaceID.Collection.CONTENT_SEARCH);
		// If the player already opened Search, the items are on their way and this would close it
		if (log == null || log.isHidden() || search == null || !search.isSelfHidden() || isSomeoneElsesLog()) {
			return;
		}
		// The Plugin Hub only allows menuAction for this exact call
		client.menuAction(-1, InterfaceID.Collection.SEARCH_TOGGLE, MenuAction.CC_OP, 1, -1, "Search", null);
		client.runScript(INIT_SCRIPT);
	}

	/** True for a log opened in another player's house. */
	private boolean isSomeoneElsesLog() {
		return client.getVarbitValue(VarbitID.COLLECTION_POH_HOST_BOOK_OPEN) != 0;
	}
}
