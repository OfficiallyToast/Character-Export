package com.dzwnk.exporter.tree.varbit;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarbitFlagNode extends VarbitNode {
	public VarbitFlagNode(int varbit) {
		super(varbit);
	}

	@Override
	public JsonElement toGson(Client client) {
		return new JsonPrimitive(client.getVarbitValue(varbit) > 0);
	}
}
