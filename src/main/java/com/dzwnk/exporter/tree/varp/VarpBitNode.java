package com.dzwnk.exporter.tree.varp;

import java.util.Optional;

import com.google.gson.JsonElement;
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
	public Optional<JsonElement> updateJson(Client client) {
		return Optional.of(new JsonPrimitive((client.getVarpValue(varp) >> bit & 1) == 1));
	}
}
