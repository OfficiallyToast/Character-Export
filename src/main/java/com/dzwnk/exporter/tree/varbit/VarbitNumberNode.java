package com.dzwnk.exporter.tree.varbit;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarbitNumberNode extends VarbitNode {
	public VarbitNumberNode(int varbit) {
		super(varbit);
	}

	@Override
	public JsonElement toGson(Client client) {
		return new JsonPrimitive(client.getVarbitValue(varbit));
	}
}
