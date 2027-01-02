package com.dzwnk.exporter.tree.container;

import java.time.Instant;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;
import com.dzwnk.exporter.tree.ChangeEvent.ContainerChangeEvent;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.ItemComposition;
import net.runelite.api.ItemContainer;
import net.runelite.api.gameval.ItemID;

public abstract class ContainerNode extends TreeValue {
	protected final int containerId;

	public ContainerNode(final int containerId) {
		this.containerId = containerId;
	}

	protected Optional<ItemContainer> getContainer(Client client) {
		ItemContainer container = client.getItemContainer(containerId);
		return container != null ? Optional.of(container) : Optional.empty();
	}

	protected JsonElement produceJson(JsonElement items) {
		JsonObject obj = new JsonObject();
		obj.add("items", items);
		obj.addProperty("last_seen", Instant.now().toString());
		return obj;
	}

	protected JsonElement processItems(Client client, ItemContainer container) {
		// Get all items and merge them into a map of Item -> Quantity
		Map<Integer, Long> quantities = Arrays.asList(container.getItems()).stream()
			.filter(item -> item.getId() >= 0)
			.filter(item -> item.getQuantity() > 0)
			.filter(item -> item.getId() != ItemID.BANK_FILLER)
			.map(item -> {
				// Resolve placeholders to 0 quantity of the base item
				ItemComposition comp = client.getItemDefinition(item.getId());
				// Check for placeholder
				if (comp.getPlaceholderTemplateId() != -1) {
					return Pair.of(comp.getPlaceholderId(), (long) 0);
				}
				// Check for note
				if (comp.getNote() != -1) {
					return Pair.of(comp.getLinkedNoteId(), (long) item.getQuantity());
				}
				// Return item
				return Pair.of(item.getId(), (long) item.getQuantity());
			})
			.collect(Collectors.toMap(
				p -> p.getLeft(),
				p -> p.getRight(),
				(quantity1, quantity2) -> quantity1 + quantity2
			));
		// Extract info for each item
		JsonObject items = new JsonObject();
		quantities.keySet().forEach(id -> {
			JsonObject entry = new JsonObject();
			entry.addProperty("id", id);
			entry.addProperty("name", client.getItemDefinition(id).getMembersName());
			entry.addProperty("quantity", quantities.get(id));
			items.add(id.toString(), entry);
		});
		return items;
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, ContainerChangeEvent.class).ifPresent(cEvent->{
			if (cEvent.getContainerId() == containerId) {
				needsUpdate();
			}
		});
	}

	public static class Cached extends ContainerNode {
		public Cached(final int containerId) {
			super(containerId);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return getContainer(client)
				.map(container->processItems(client, container))
				.map(items -> produceJson(items));
		}
	}

	public static class Live extends ContainerNode {
		public Live(final int containerId) {
			super(containerId);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return getContainer(client)
				.map(container->processItems(client, container))
				.or(() -> Optional.of(new JsonObject()))
				.map(items -> produceJson(items));
		}
	}
}
