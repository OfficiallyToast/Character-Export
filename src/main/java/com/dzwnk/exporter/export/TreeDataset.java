package com.dzwnk.exporter.export;

import com.dzwnk.exporter.tree.TreeElement;
import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.events.VarbitChanged;

public class TreeDataset extends Dataset {
	private final TreeElement tree;

	public TreeDataset(final String name, final TreeElement tree) {
		super(name);
		this.tree = tree;
	}

	@Override
	protected boolean isAffectedBy(VarbitChanged event) {
		return tree.consumesVarbit(event.getVarbitId()) || tree.consumesVarp(event.getVarpId());
	}

	@Override
	protected JsonElement capture(Client client) {
		return tree.toGson(client);
	}
}
