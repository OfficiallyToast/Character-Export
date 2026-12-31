package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;

public abstract class TreeElement {
	public abstract void loadJson(JsonElement element);
	public abstract JsonElement toJson();

	/** Re-reads the value from the client. Does nothing for elements that only learn their value from events. */
	public abstract void update(Client client);
	public abstract void onVarbitChange(Client client, final @Varbit int varbit);
	public abstract void onVarpChange(Client client, final @Varp int varp);
	public abstract void onContainerChange(Client client, int containerId, ItemContainer container);
	public abstract void onStatChange(Client client, Skill skill);
	public abstract boolean hasChanged();
	public abstract void clearChanged();
}
