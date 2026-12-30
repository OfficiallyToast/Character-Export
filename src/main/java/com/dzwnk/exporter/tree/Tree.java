package com.dzwnk.exporter.tree;

import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;

public class Tree {
	public static TreeEntry entry(final String tag, final TreeElement element) {
		return new TreeEntry(tag, element);
	}

	public static VarbitNode varbit(final @Varbit int varbit) {
		return new VarbitNode(varbit);
	}

	public static VarbitNode varbit(final @Varbit int varbit, final VarDecoder decoder) {
		return new VarbitNode(varbit, decoder);
	}

	public static VarpNode varp(final @Varp int varbit) {
		return new VarpNode(varbit);
	}

	public static VarpNode varp(final @Varp int varbit, final VarDecoder decoder) {
		return new VarpNode(varbit, decoder);
	}

	public static TreeEntry array(final String tag, final TreeElement... elements) {
		return new TreeEntry(tag, new TreeArray(elements));
	}
}
