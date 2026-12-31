package com.dzwnk.exporter.tree.composite;

import java.util.Map;
import java.util.Set;

import com.dzwnk.exporter.tree.TreeValue;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;

public abstract class CompositeNode extends TreeValue {
	private final Set<Integer> varbits;
	protected final Set<Integer> varps;

	public CompositeNode(Set<Integer> varbits, Set<Integer> varps) {
		this.varbits = varbits;
		this.varps = varps;
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
		if (varbits.contains(varbit))
			update(client);
	}

	@Override
	public void onVarpChange(Client client, int varp) {
		if (varps.contains(varp))
			update(client);
	}

	@Override
	public void onContainerChange(Client client, int containerId, ItemContainer container) {
	}

	@Override
	public void onStatChange(Client client, Skill skill) {
	}

	@Override
	public void onMinute(Client client) {
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
	}
}
