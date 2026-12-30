package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;

public abstract class TreeElement {
	public abstract boolean consumesVarbit(final @Varbit int varbit);
	public abstract boolean consumesVarp(final @Varp int varp);
	public abstract JsonElement toGson(Client client);
}
