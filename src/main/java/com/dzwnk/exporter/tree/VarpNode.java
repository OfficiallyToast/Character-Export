package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.annotations.Varp;

public class VarpNode extends TreeElement {
	@Getter
	private final int varp;
	@Getter
	private final VarDecoder decoder;

	VarpNode(final @Varp int varp, final VarDecoder decoder) {
		this.decoder = decoder;
		this.varp = varp;
	}

	VarpNode(final @Varp int varp) {
		this(varp, VarDecoder.NUMBER);
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return false;
	}

	@Override
	public boolean consumesVarp(int varp) {
		return varp == this.varp;
	}

	@Override
	public JsonElement toGson(Client client) {
		return decoder.decode(client, client.getVarpValue(varp));
	}
}
