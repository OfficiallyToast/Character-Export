package com.dzwnk.exporter;

import java.util.Optional;

public class CastOptional {
	public static <T> Optional<T> cast(Object value, Class<T> type) {
		if (type.isInstance(value)) {
			return Optional.of(type.cast(value));
		}
		return Optional.empty();
	}
}
