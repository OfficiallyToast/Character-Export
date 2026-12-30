package com.dzwnk.exporter.tree;

import lombok.Getter;

/**
 * Use as a convenience class when building a tree
 * TreeEntry
 */
public class TreeEntry {
	@Getter
	private final String tag;
	@Getter
	private final TreeElement element;

	public TreeEntry(String tag, TreeElement element) {
		this.tag = tag;
		this.element = element;
	}
}
