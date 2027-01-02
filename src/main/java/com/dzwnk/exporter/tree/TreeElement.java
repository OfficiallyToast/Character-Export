package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import net.runelite.api.Client;

public abstract class TreeElement {
	public abstract void loadJson(JsonElement element);
	public abstract JsonElement toJson();

	// Mark this element as needing changes if certain conditions are needed
	public abstract void onChange(final ChangeEvent event);
	// Actually update the element, runs on a gameTick so no collision with other scripts
	public abstract void tick(Client client, long tick);
}
