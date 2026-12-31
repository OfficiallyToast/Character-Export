package com.dzwnk.exporter.tree.varbit;

import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class VarbitNumberNode extends VarbitNode {
	public VarbitNumberNode(int varbit) {
		super(varbit);
	}
	
	@Override
	public void update(Client client) {
		updateCache(new JsonPrimitive(client.getVarbitValue(varbit)));
	}
}
