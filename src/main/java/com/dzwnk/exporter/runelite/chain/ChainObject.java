package com.dzwnk.exporter.runelite.chain;

import java.util.Optional;

import com.google.gson.JsonElement;

import net.runelite.api.Client;

public abstract class ChainObject <T> {
	protected final Optional<T> obj;
	protected final Client client;

	public ChainObject(final Client client, T obj) {
		this(client, Optional.ofNullable(obj));
	}

	public ChainObject(final Client client, Optional<T> obj) {
		this.client = client;
		this.obj = obj;
	}

	public boolean valueEquals(final T t) {
		return obj.map(o -> t.equals(o)).orElse(false);
	}
	
	public abstract JsonElement toJson();
}
