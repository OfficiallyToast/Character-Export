package com.dzwnk.exporter.tree.varp;

import com.dzwnk.exporter.tree.TreeElement;

import lombok.Getter;
import net.runelite.api.annotations.Varp;

public abstract class VarpNode extends TreeElement {
	@Getter
	protected final int varp;

	public VarpNode(final @Varp int varp) {
		this.varp = varp;
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return false;
	}

	@Override
	public boolean consumesVarp(int varp) {
		return varp == this.varp;
	}
}
