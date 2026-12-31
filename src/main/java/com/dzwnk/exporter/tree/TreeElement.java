package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;

public abstract class TreeElement {
	public abstract void loadJson(JsonElement element);
	public abstract JsonElement toJson();

	public abstract void onVarbitChange(Client client, final @Varbit int varbit);
	public abstract void onVarpChange(Client client, final @Varp int varp);
	public abstract void onContainerChange();
	public abstract boolean hasChanged();
	public abstract void clearChanged();
}
