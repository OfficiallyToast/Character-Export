package com.dzwnk.exporter.tree.varp;

import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

/** True if one bit of the varp is set. Bit 0 is the lowest. */
public class VarpBitNode extends VarpNode {
	private final int bit;

	public VarpBitNode(int varp, int bit) {
		super(varp);
		this.bit = bit;
	}

	@Override
	public void update(Client client) {
		updateCache(new JsonPrimitive((client.getVarpValue(varp) >> bit & 1) == 1));
	}
}
