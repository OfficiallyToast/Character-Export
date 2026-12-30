package com.dzwnk.exporter.tree;

import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;

public abstract class TreeElement extends GsonSerializable {
	public abstract boolean consumesVarbit(final @Varbit int varbit);
	public abstract boolean consumesVarp(final @Varp int varp);
}
