package com.dzwnk.exporter.tree.varp;

import java.util.Map;

import com.dzwnk.exporter.tree.TreeValue;

import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.api.annotations.Varp;

public abstract class VarpNode extends TreeValue {
	@Getter
	protected final int varp;

	public VarpNode(final @Varp int varp) {
		this.varp = varp;
	}
	@Override
	public void onVarpChange(Client client, int varp) {
		if (varp == this.varp)
			update(client);
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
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
