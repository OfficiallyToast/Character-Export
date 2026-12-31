package com.dzwnk.exporter.tree.collection;

import java.time.Instant;
import java.util.Map;

import com.dzwnk.exporter.tree.TreeValue;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;

/** When the whole collection log was last read. */
public class CollectionSyncTimeNode extends TreeValue {
	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
		if (complete)
			updateCache(new JsonPrimitive(Instant.now().toString()));
	}

	@Override
	public void update(Client client) {
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
	}

	@Override
	public void onVarpChange(Client client, int varp) {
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
