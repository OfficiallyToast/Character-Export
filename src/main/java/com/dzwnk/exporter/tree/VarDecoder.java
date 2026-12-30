package com.dzwnk.exporter.tree;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public interface VarDecoder {
	JsonElement decode(Client client, int value);

	public static final VarDecoder NUMBER = (client, value) -> new JsonPrimitive(value);
	public static final VarDecoder FLAG = (client, value) -> new JsonPrimitive(value == 1);

	public static VarDecoder fromStringEnum(int enumId) {
		return (client, value) -> new JsonPrimitive(client.getEnum(enumId).getStringValue(value));
	}

	public static VarDecoder fromStructEnum(int enumId, int paramId) {
		return (client, value) -> {
			int structId = client.getEnum(enumId).getIntValue(value);
			if (structId < 0) {
				return JsonNull.INSTANCE; // no entry, e.g. an empty slot
			}
			return new JsonPrimitive(client.getStructComposition(structId).getStringValue(paramId));
		};
	}
}
