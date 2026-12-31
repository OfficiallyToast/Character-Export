package com.dzwnk.exporter.tree.composite;

import java.util.Set;

import com.dzwnk.exporter.tree.TreeValue;

import net.runelite.api.Client;

public abstract class CompositeNode extends TreeValue {
	private final Set<Integer> varbits;
	private final Set<Integer> varps;

	public CompositeNode(Set<Integer> varbits, Set<Integer> varps) {
		this.varbits = varbits;
		this.varps = varps;
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
		if (varbits.contains(varbit))
			onChange(client);
	}

	@Override
	public void onVarpChange(Client client, int varp) {
		if (varps.contains(varp))
			onChange(client);
	}

	public abstract void onChange(Client client);

	@Override
	public void onContainerChange() {
	}
}
