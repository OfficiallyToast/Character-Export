package com.dzwnk.exporter.tree.container;

import java.util.LinkedHashMap;
import java.util.Map;

import com.dzwnk.exporter.tree.TreeValue;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.Item;
import net.runelite.api.ItemComposition;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.api.gameval.ItemID;

public abstract class ContainerNode extends TreeValue {
	protected final int containerId;

	public ContainerNode(final int containerId) {
		this.containerId = containerId;
	}

	/** Called with this node's container only. */
	protected abstract void readContainer(Client client, ItemContainer container);

	@Override
	public void onContainerChange(Client client, int containerId, ItemContainer container) {
		if (containerId == this.containerId)
			readContainer(client, container);
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
	}

	@Override
	public void onVarpChange(Client client, int varp) {
	}

	@Override
	public void onStatChange(Client client, Skill skill) {
	}

	@Override
	public void onMinute(Client client) {
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
	}

	/** One entry per item, in container order. Noted items count as the normal item, and placeholders have a quantity of 0. */
	protected static JsonArray getItems(Client client, ItemContainer container) {
		Map<Integer, Long> quantities = new LinkedHashMap<>();
		for (Item item : container.getItems()) {
			if (item.getId() < 0 || item.getQuantity() <= 0 || item.getId() == ItemID.BANK_FILLER) {
				continue;
			}
			ItemComposition composition = client.getItemDefinition(item.getId());
			if (composition.getPlaceholderTemplateId() != -1) {
				// Has a quantity of 1 but isn't owned. 0 shows there's a placeholder for it
				quantities.merge(composition.getPlaceholderId(), 0L, Long::sum);
				continue;
			}
			int id = composition.getNote() == -1 ? item.getId() : composition.getLinkedNoteId();
			quantities.merge(id, (long) item.getQuantity(), Long::sum);
		}

		JsonArray items = new JsonArray();
		quantities.forEach((id, quantity) -> {
			JsonObject entry = new JsonObject();
			entry.addProperty("id", id);
			entry.addProperty("name", client.getItemDefinition(id).getMembersName());
			entry.addProperty("quantity", quantity);
			items.add(entry);
		});
		return items;
	}
}
