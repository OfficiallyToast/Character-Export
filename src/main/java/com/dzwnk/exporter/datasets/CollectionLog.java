package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Optional;

import com.dzwnk.exporter.tree.TreeArray;
import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.script.ScriptPreFiredNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.EnumComposition;
import net.runelite.api.StructComposition;
import net.runelite.api.gameval.VarPlayerID;

/** Pages are read from the game's own data, so new ones appear after a game update. */
public class CollectionLog extends Dataset {
	// RuneLite has no names for these IDs. Each enum lists a tab's pages as struct IDs
	private static final int BOSSES_ENUM = 2103;
	private static final int RAIDS_ENUM = 2104;
	private static final int CLUES_ENUM = 2105;
	private static final int MINIGAMES_ENUM = 2106;
	private static final int OTHER_ENUM = 2107;

	/** Call on the client thread. */
	public CollectionLog(Client client) {
		super("collection_log",
			varpNumber("obtained", VarPlayerID.COLLECTION_COUNT),
			varpNumber("total", VarPlayerID.COLLECTION_COUNT_MAX),
			tab(client, "bosses", BOSSES_ENUM),
			tab(client, "raids", RAIDS_ENUM),
			tab(client, "clues", CLUES_ENUM),
			tab(client, "minigames", MINIGAMES_ENUM),
			tab(client, "other", OTHER_ENUM)
		);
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

	private static class CollectionLogPage extends TreeArray {
		CollectionLogPage(final Client client, final int pageItemsIndex) {
			for (int originalId : client.getEnum(pageItemsIndex).getIntVals()) {
				addElement(new CollectionLogNode(client, originalId));
			}
		}
	}

	private static class CollectionLogNode extends ScriptPreFiredNode {
		private static final int REPLACEMENTS_ENUM = 3721;
		private static final int ALTERNATIVES_ENUM = 2108;
		private static final int ITEM_SCRIPT = 4100;

		private final int originalId;
		private final int itemId;
		private final Optional<Integer> alternativeId;
		private Optional<JsonElement> constructedElement = Optional.empty();

		CollectionLogNode(Client client, final int originalId) {
			super(ITEM_SCRIPT);
			this.originalId = originalId;
			EnumComposition replacements = client.getEnum(REPLACEMENTS_ENUM);
			EnumComposition alternatives = client.getEnum(ALTERNATIVES_ENUM);
			int replacement = replacements.getIntValue(originalId);
			itemId = replacement > 0 ? replacement : originalId;
			int alternative = alternatives.getIntValue(originalId);
			alternativeId = alternative > 0 ? Optional.of(alternative) : Optional.empty();
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return constructedElement;
		}

		@Override
		public void onScriptPrefiredEvent(Object[] arguments) {
			final int itemId = (int) arguments[1];
			final int quantity = (int) arguments[2];
			if (itemId == originalId || itemId == this.itemId || itemId == alternativeId.orElse(-1)) {
				JsonObject obj = new JsonObject();
				obj.addProperty("id", itemId);
				obj.addProperty("quantity", quantity);
				constructedElement = Optional.of(obj);
				needsUpdate();
			}
		}
	}
}
