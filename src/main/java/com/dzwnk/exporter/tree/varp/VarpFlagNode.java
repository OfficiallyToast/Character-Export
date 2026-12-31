package com.dzwnk.exporter.tree.varp;

import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarpFlagNode extends VarpNode {
	public VarpFlagNode(int varp) {
		super(varp);
	}

	@Override
	public void onVarpChange(Client client) {
		updateCache(new JsonPrimitive(client.getVarpValue(varp) > 0));
	}
}
