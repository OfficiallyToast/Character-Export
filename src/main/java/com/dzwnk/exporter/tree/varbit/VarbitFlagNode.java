package com.dzwnk.exporter.tree.varbit;

import java.util.Optional;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarbitFlagNode extends VarbitNode {
	public VarbitFlagNode(int varbit) {
		super(varbit);
	}

	@Override
	public Optional<JsonElement> updateJson(Client client) {
		return Optional.of(new JsonPrimitive(client.getVarbitValue(this.varbit) > 0));
	}
}
