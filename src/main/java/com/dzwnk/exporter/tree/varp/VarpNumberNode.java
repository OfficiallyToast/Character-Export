package com.dzwnk.exporter.tree.varp;

import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarpNumberNode extends VarpNode {
	public VarpNumberNode(int varp) {
		super(varp);
	}

	@Override
	public void update(Client client) {
		updateCache(new JsonPrimitive(client.getVarpValue(varp)));
	}
}
