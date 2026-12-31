package com.dzwnk.exporter.tree.varp;

import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarpNumberNode extends VarpNode {
	public VarpNumberNode(int varp) {
		super(varp);
	}

	@Override
	public void onVarpChange(Client client) {
		if (varp == this.varp)
			updateCache(new JsonPrimitive(client.getVarpValue(varp)));
	}
}
