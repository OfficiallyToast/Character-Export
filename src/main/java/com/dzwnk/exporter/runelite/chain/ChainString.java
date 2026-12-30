package com.dzwnk.exporter.runelite.chain;

import java.util.Optional;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class ChainString extends ChainObject<String> {
	public ChainString(final Client client, String s) {
		super(client, s);
	}

	public ChainString(final Client client, Optional<String> s) {
		super(client, s);
	}
	
	public JsonElement toJson() {
		return obj.map(s -> (JsonElement) new JsonPrimitive(s))
			.orElse(JsonNull.INSTANCE);
	}
}
