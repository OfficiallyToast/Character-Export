package com.dzwnk.exporter;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;

/** Stands in for one of RuneLite's interfaces. Methods without an answer give 0, false, or something empty. */
class FakeObject implements InvocationHandler {
	private final Map<String, Object> answers;

	/** Always gives the same answer for each method name. */
	FakeObject(Map<String, Object> answers) {
		this.answers = answers;
	}

	static <T> T create(Class<T> type, Map<String, Object> answers) {
		return new FakeObject(answers).as(type);
	}

	<T> T as(Class<T> type) {
		return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type}, this));
	}

	/** Override for answers that depend on the arguments. */
	protected Object answer(Method method, Object[] args) {
		if (answers.containsKey(method.getName())) {
			return answers.get(method.getName());
		}
		return emptyAnswer(method.getReturnType());
	}

	@Override
	public Object invoke(Object proxy, Method method, Object[] args) {
		switch (method.getName()) {
			case "equals":
				return proxy == args[0];
			case "hashCode":
				return System.identityHashCode(proxy);
			case "toString":
				return getClass().getSimpleName();
			default:
				return answer(method, args);
		}
	}

	private static Object emptyAnswer(Class<?> type) {
		if (type == int.class) {
			return 0;
		} else if (type == long.class) {
			return 0L;
		} else if (type == boolean.class) {
			return false;
		} else if (type == String.class) {
			return "unknown";
		} else if (type == List.class) {
			return List.of();
		} else if (type == int[].class) {
			return new int[0];
		} else if (type == Object[].class) {
			return new Object[0];
		} else if (type.isInterface()) {
			return create(type, Map.of());
		}
		return null;
	}
}
