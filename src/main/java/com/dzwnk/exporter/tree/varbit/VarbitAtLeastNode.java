package com.dzwnk.exporter.tree.varbit;

import java.util.Optional;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

/** True once the varbit reaches a number, for things that are counted before they are done. */
public class VarbitAtLeastNode extends VarbitNode {
	private final int required;

	public VarbitAtLeastNode(int varbit, int required) {
		super(varbit);
		this.required = required;
	}
	
	@Override
	public Optional<JsonElement> updateJson(Client client) {
		return Optional.of(new JsonPrimitive(client.getVarbitValue(this.varbit) >= required));
	}
}
