package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;

import net.runelite.api.Client;

public abstract class GsonSerializable {
	public abstract JsonElement toGson(Client client);
}
