package com.dzwnk.exporter.tree.varbit;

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
	public void update(Client client) {
		updateCache(new JsonPrimitive(client.getVarbitValue(varbit) >= required));
	}
}
