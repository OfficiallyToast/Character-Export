package com.dzwnk.exporter.tree.collection;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import com.dzwnk.exporter.tree.TreeValue;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.EnumComposition;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** One collection log page. Null until the whole log has been read, then a quantity of 0 means not obtained. */
public class CollectionPageNode extends TreeValue {
	// Items the log shows as another item. RuneLite has no names for these enums
	private static final int REPLACEMENTS_ENUM = 3721;
	private static final int ALTERNATIVES_ENUM = 2108;

	/** The page's items as the log shows them, in page order. */
	private final Set<Integer> itemIds = new LinkedHashSet<>();
	/** Every ID the game may use for an item -> the ID in itemIds. */
	private final Map<Integer, Integer> knownIds = new HashMap<>();
	/** Null until the whole log has been read. */
	private Map<Integer, Integer> quantities;

	public CollectionPageNode(final Client client, final int itemsEnum) {
		EnumComposition replacements = client.getEnum(REPLACEMENTS_ENUM);
		EnumComposition alternatives = client.getEnum(ALTERNATIVES_ENUM);
		for (int originalId : client.getEnum(itemsEnum).getIntVals()) {
			int replacement = replacements.getIntValue(originalId);
			int id = replacement > 0 ? replacement : originalId;
			itemIds.add(id);
			knownIds.put(originalId, id);
			knownIds.put(id, id);
			int alternative = alternatives.getIntValue(id);
			if (alternative > 0) {
				knownIds.put(alternative, id);
			}
		}
	}

	@Override
	public void loadJson(JsonElement element) {
		super.loadJson(element);
		if (!element.isJsonArray()) {
			return;
		}
		quantities = new HashMap<>();
		for (JsonElement item : element.getAsJsonArray()) {
			JsonObject entry = item.getAsJsonObject();
			quantities.put(entry.get("id").getAsInt(), entry.get("quantity").getAsInt());
		}
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
		if (complete) {
			quantities = new HashMap<>();
		} else if (quantities == null || Collections.disjoint(items.keySet(), knownIds.keySet())) {
			return; // Before the first full read the missing items are unknown, so don't call them 0
		}
		items.forEach((itemId, quantity) -> {
			if (knownIds.containsKey(itemId)) {
				quantities.put(knownIds.get(itemId), quantity);
			}
		});
		saveQuantities(client);
	}

	/** Adds the player's latest items. Their real quantity is read when the log is next opened. */
	@Override
	public void update(Client client) {
		// Someone else's log may be open in their house
		if (quantities == null || client.getVarbitValue(VarbitID.COLLECTION_POH_HOST_BOOK_OPEN) != 0) {
			return;
		}
		boolean added = false;
		// The varps in between hold dates
		for (int varp = VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM0; varp <= VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM11; varp += 2) {
			Integer id = knownIds.get(client.getVarpValue(varp));
			if (id != null && quantities.getOrDefault(id, 0) == 0) {
				quantities.put(id, 1);
				added = true;
			}
		}
		if (added) {
			saveQuantities(client);
		}
	}

	private void saveQuantities(Client client) {
		JsonArray page = new JsonArray();
		for (int id : itemIds) {
			JsonObject item = new JsonObject();
			item.addProperty("id", id);
			item.addProperty("name", client.getItemDefinition(id).getMembersName());
			item.addProperty("quantity", quantities.getOrDefault(id, 0));
			page.add(item);
		}
		updateCache(page);
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
	}

	@Override
	public void onVarpChange(Client client, int varp) {
		if (varp >= VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM0 && varp <= VarPlayerID.COLLECTION_OVERVIEW_LAST_ITEM11)
			update(client);
	}

	@Override
	public void onContainerChange(Client client, int containerId, ItemContainer container) {
	}

	@Override
	public void onStatChange(Client client, Skill skill) {
	}

	@Override
	public void onMinute(Client client) {
	}
}
