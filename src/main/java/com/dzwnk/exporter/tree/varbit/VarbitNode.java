package com.dzwnk.exporter.tree.varbit;

import com.dzwnk.exporter.tree.TreeElement;

import lombok.Getter;
import net.runelite.api.annotations.Varbit;

public abstract class VarbitNode extends TreeElement {
	@Getter
	protected final int varbit;

	public VarbitNode(final @Varbit int varbit) {
		this.varbit = varbit;
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return varbit == this.varbit;
	}

	@Override
	public boolean consumesVarp(int varp) {
		return false;
	}
}
