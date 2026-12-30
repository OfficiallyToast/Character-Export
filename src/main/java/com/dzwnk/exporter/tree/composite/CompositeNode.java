package com.dzwnk.exporter.tree.composite;

import java.util.Set;

import com.dzwnk.exporter.tree.TreeElement;

public abstract class CompositeNode extends TreeElement {
	private final Set<Integer> varbits;
	private final Set<Integer> varps;

	public CompositeNode(Set<Integer> varbits, Set<Integer> varps) {
		this.varbits = varbits;
		this.varps = varps;
	}

	@Override
	public boolean consumesVarbit(int varbit) {
		return varbits.contains(varbit);
	}

	@Override
	public boolean consumesVarp(int varp) {
		return varps.contains(varp);
	}
}
