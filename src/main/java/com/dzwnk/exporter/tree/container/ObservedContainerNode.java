package com.dzwnk.exporter.tree.container;

import java.time.Instant;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.ItemContainer;

/** A container the client only knows after the player opens it, such as the bank. Null until it has been seen. */
@Slf4j
public class ObservedContainerNode extends ContainerNode {
	public ObservedContainerNode(final int containerId) {
		super(containerId);
	}

	/** Does nothing, so the saved contents are kept until the container is seen again. */
	@Override
	public void update(Client client) {
	}

	@Override
	protected void readContainer(Client client, ItemContainer container) {
		JsonArray items = getItems(client, container);
		log.debug("Container {} updated with {} items", containerId, items.size());
		if (items.size() == 0) {
			return; // TODO: check in game if closing a container sends this. If not, empty ones can be saved
		}
		JsonObject observed = new JsonObject();
		observed.addProperty("seen_at", Instant.now().toString());
		observed.add("items", items);
		updateCache(observed);
	}
}
