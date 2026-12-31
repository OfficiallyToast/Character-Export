package com.dzwnk.exporter.tree;

import lombok.Getter;

public class TreeEntry {
	@Getter
	private final String key;
	@Getter
	private final TreeElement element;

	public TreeEntry(final String key, final TreeElement element) {
		this.key = key;
		this.element = element;
	}
}
