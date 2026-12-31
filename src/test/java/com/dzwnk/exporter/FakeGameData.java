package com.dzwnk.exporter;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/** One of the game's enums or structs: numbers and names looked up by key. */
class FakeGameData extends FakeObject {
	private final int[] list;
	private final Map<Integer, Integer> numbers = new HashMap<>();
	private final Map<Integer, String> names = new HashMap<>();

	/** The list is what an enum's getIntVals() gives. */
	FakeGameData(int... list) {
		super(Map.of());
		this.list = list;
	}

	FakeGameData with(int key, int number) {
		numbers.put(key, number);
		return this;
	}

	FakeGameData with(int key, String name) {
		names.put(key, name);
		return this;
	}

	@Override
	protected Object answer(Method method, Object[] args) {
		switch (method.getName()) {
			case "getIntVals":
				return list;
			case "getIntValue":
				return numbers.getOrDefault(args[0], -1);
			case "getStringValue":
				return names.getOrDefault(args[0], "unknown");
			default:
				return super.answer(method, args);
		}
	}
}
