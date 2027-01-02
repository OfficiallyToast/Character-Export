package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.time.Instant;
import java.util.Optional;

import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.TreeValue;
import com.dzwnk.exporter.tree.script.ScriptPreFiredNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.MenuAction;
import net.runelite.api.StructComposition;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;
import net.runelite.api.widgets.Widget;

public class CollectionLog extends Dataset {
	// RuneLite has no names for these IDs. Each enum lists a tab's pages as struct IDs
	private static final int BOSSES_ENUM = 2103;
	private static final int RAIDS_ENUM = 2104;
	private static final int CLUES_ENUM = 2105;
	private static final int MINIGAMES_ENUM = 2106;
	private static final int OTHER_ENUM = 2107;
	// Script that redraws the normal log after hitting the search button
	private static final int DRAW_LOG_SCRIPT = 2240;
	private int collectionLogOpenFor = 0;

	/** Call on the client thread. */
	public CollectionLog(Client client) {
		super("collection_log",
				varpNumber("obtained", VarPlayerID.COLLECTION_COUNT),
				varpNumber("total", VarPlayerID.COLLECTION_COUNT_MAX),
				tab(client, "bosses", BOSSES_ENUM),
				tab(client, "raids", RAIDS_ENUM),
				tab(client, "clues", CLUES_ENUM),
				tab(client, "minigames", MINIGAMES_ENUM),
				tab(client, "other", OTHER_ENUM),
				entry("last_seen", new LastSeenNode()));
	}

	private static boolean pohLogOpen(Client client) {
		return client.getVarbitValue(VarbitID.COLLECTION_POH_HOST_BOOK_OPEN) != 0;
	}

	private static Optional<Widget> getOwnLog(Client client) {
		return pohLogOpen(client) ? Optional.empty() : Optional.ofNullable(client.getWidget(InterfaceID.Collection.FRAME));
	}

	private static Optional<Widget> getOwnLogIfShown(Client client) {
		return getOwnLog(client).filter(log -> !log.isHidden());
	}

	private static Optional<Widget> getSearch(Client client) {
		return Optional.ofNullable(client.getWidget(InterfaceID.Collection.CONTENT_SEARCH));
	}

	private static Optional<Widget> getSearchIfHidden(Client client) {
		return getSearch(client).filter(search -> search.isSelfHidden());
	}

	@Override
	public void tick(Client client) {
		getOwnLogIfShown(client).ifPresentOrElse(log -> {
			collectionLogOpenFor++;
			if (collectionLogOpenFor == 2) {
				getSearchIfHidden(client).ifPresent(search -> {
					// Log is open, not in a POH and the search has not been pressed already
					// The Plugin Hub only allows menuAction for this exact call
					// Hit search
					client.menuAction(-1, InterfaceID.Collection.SEARCH_TOGGLE, MenuAction.CC_OP, 1, -1, "Search", null);
					// Redraw normal view
					client.runScript(DRAW_LOG_SCRIPT);
				});
			}
		}, () -> collectionLogOpenFor = 0);
		super.tick(client);
	}

	private static TreeEntry tab(Client client, String key, final int tabEnumId) {
		return new TreeEntry(key, new CollectionLogTab(client, tabEnumId));
	}

	private static class CollectionLogTab extends TreeBranch {
		private static final int PAGE_NAME_PARAM = 689;
		private static final int PAGE_ITEMS_PARAM = 690;

		CollectionLogTab(Client client, final int tabEnumId) {
			super();
			for (int structId : client.getEnum(tabEnumId).getIntVals()) {
				StructComposition page = client.getStructComposition(structId);
				String pageName = JsonKey.fromName(page.getStringValue(PAGE_NAME_PARAM));
				putElement(pageName, new CollectionLogPage(client, page.getIntValue(PAGE_ITEMS_PARAM)));
			}
		}
	}

	private static class CollectionLogPage extends TreeBranch {
		CollectionLogPage(final Client client, final int pageItemsIndex) {
			for (int originalId : client.getEnum(pageItemsIndex).getIntVals()) {
				putElement(String.valueOf(originalId), new CollectionLogNode(client, originalId));
			}
		}
	}

	private static class CollectionLogNode extends ScriptPreFiredNode {
		private static final int REPLACEMENTS_ENUM = 3721;
		private static final int ALTERNATIVES_ENUM = 2108;
		private static final int ITEM_SCRIPT = 4100;

		private final Client client;
		private final int originalId;
		private final int replacementId;
		private final int alternativeId;
		// Quantity of an item that was seen
		private Optional<Integer> quantity = Optional.empty();

		CollectionLogNode(Client client, final int originalId) {
			super(ITEM_SCRIPT);
			this.client = client;
			this.originalId = originalId;
			int replacement = client.getEnum(REPLACEMENTS_ENUM).getIntValue(originalId);
			int alternative = client.getEnum(ALTERNATIVES_ENUM).getIntValue(originalId);
			this.replacementId = replacement > 0 ? replacement : originalId;
			this.alternativeId = alternative > 0 ? alternative : originalId;
			// Set an initial value for the json
			// the load comes after so we will overwrite it if we have some other values
			this.loadJson(createJson(client, 0));
		}

		private JsonElement createJson(Client client, int quantity) {
			JsonObject obj = new JsonObject();
			obj.addProperty("id", originalId);
			obj.addProperty("name", client.getItemDefinition(originalId).getMembersName());
			obj.addProperty("quantity", quantity);
			return obj;
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return quantity.map(quantity -> createJson(client, quantity));
		}

		@Override
		public void onScriptPrefiredEvent(Object[] arguments) {
			final int itemId = (int) arguments[1];
			if (itemId == originalId || itemId == this.replacementId || itemId == alternativeId) {
				// This event is for our item, now check the log is still open and is ours
				if (getOwnLogIfShown(client).isPresent()) {
					quantity = Optional.of((int) arguments[2]);
					needsUpdate();
				}
			}
		}
	}

	private static class LastSeenNode extends TreeValue {
		// Search is pressed on the 2nd tick and the items can arrive a little later
		private static final int TICKS_TO_FINISH_READING = 2;
		private int openFor = 0;

		@Override
		public void onChange(ChangeEvent event) {
		}

		@Override
		public synchronized void tick(Client client) {
			openFor = getOwnLogIfShown(client).isPresent() ? openFor + 1 : 0;
			if (openFor >= TICKS_TO_FINISH_READING) {
				needsUpdate();
			}
			super.tick(client);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return openFor >= TICKS_TO_FINISH_READING
					? Optional.of(new JsonPrimitive(Instant.now().toString()))
					: Optional.empty(); // Keeps the last time
		}
	}
}
