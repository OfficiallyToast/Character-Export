package com.dzwnk.exporter.tree.varp;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarpNumberNode extends VarpNode {
	public VarpNumberNode(int varp) {
		super(varp);
	}

	@Override
	public JsonElement toGson(Client client) {
		return new JsonPrimitive(client.getVarpValue(varp));
	}
}
