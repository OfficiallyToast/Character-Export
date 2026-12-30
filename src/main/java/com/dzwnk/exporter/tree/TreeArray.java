package com.dzwnk.exporter.tree;

import java.util.ArrayList;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;

import net.runelite.api.Client;

public class TreeArray extends TreeElement {
	private final ArrayList<TreeElement> elements = new ArrayList<>();

	public TreeArray(final TreeElement... elements) {
		for (TreeElement elem : elements) {
			this.elements.add(elem);
		}
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return elements.stream().anyMatch(elem -> elem.consumesVarbit(varbit));
	}

	@Override
	public boolean consumesVarp(int varp) {
		return elements.stream().anyMatch(elem -> elem.consumesVarp(varp));
	}

	@Override
	public JsonElement toGson(Client client) {
		JsonArray array = new JsonArray();
		for (TreeElement elem : elements) {
			array.add(elem.toGson(client));
		}
		return array;
	}
	
}
