package com.dzwnk.exporter.tree.container;

import com.google.gson.JsonArray;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;

/** A container the client always knows while logged in, such as the inventory. */
public class LiveContainerNode extends ContainerNode {
	public LiveContainerNode(final int containerId) {
		super(containerId);
	}

	@Override
	public void update(Client client) {
		ItemContainer container = client.getItemContainer(containerId);
		if (container == null) {
			updateCache(new JsonArray()); // The game doesn't send empty containers at login
			return;
		}
		readContainer(client, container);
	}

	@Override
	protected void readContainer(Client client, ItemContainer container) {
		updateCache(getItems(client, container));
	}
}
