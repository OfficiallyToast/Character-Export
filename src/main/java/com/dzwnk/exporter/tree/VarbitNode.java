package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.annotations.Varbit;

public class VarbitNode extends TreeElement {
	@Getter
	private final int varbit;
	@Getter
	private final VarDecoder decoder;

	VarbitNode(final @Varbit int varbit, final VarDecoder decoder) {
		this.decoder = decoder;
		this.varbit = varbit;
	}

	VarbitNode(final @Varbit int varbit) {
		this(varbit, VarDecoder.NUMBER);
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return varbit == this.varbit;
	}

	@Override
	public boolean consumesVarp(int varp) {
		return false;
	}

	@Override
	public JsonElement toGson(Client client) {
		return decoder.decode(client, client.getVarbitValue(varbit));
	}
}
