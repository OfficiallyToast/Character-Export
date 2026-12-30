package com.dzwnk.exporter.tree;

import java.util.LinkedHashMap;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;

public class TreeBranch extends TreeElement {
	private final LinkedHashMap<String, TreeElement> elements = new LinkedHashMap<>();

	public TreeBranch(TreeEntry... entries) {
		for (TreeEntry entry : entries) {
			this.elements.put(entry.getTag(), entry.getElement());
		}
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return elements.values().stream().anyMatch(elem -> elem.consumesVarbit(varbit));
	}

	@Override
	public boolean consumesVarp(int varp) {
		return elements.values().stream().anyMatch(elem -> elem.consumesVarp(varp));
	}

	@Override
	public JsonElement toGson(Client client) {
		JsonObject obj = new JsonObject();
		this.elements.forEach((tag, element) -> {
			obj.add(tag, element.toGson(client));
		});
		return obj;
	}

}
