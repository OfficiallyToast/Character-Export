package com.dzwnk.exporter.tree.varp;

import java.util.Optional;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarpFlagNode extends VarpNode {
	public VarpFlagNode(int varp) {
		super(varp);
	}

	@Override
	public Optional<JsonElement> updateJson(Client client) {
		return Optional.of(new JsonPrimitive(client.getVarpValue(this.varp) > 0));
	}
}
