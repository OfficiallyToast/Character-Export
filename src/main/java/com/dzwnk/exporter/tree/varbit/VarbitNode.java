package com.dzwnk.exporter.tree.varbit;

import java.util.Map;

import com.dzwnk.exporter.tree.TreeValue;

import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.api.annotations.Varbit;

public abstract class VarbitNode extends TreeValue {
	@Getter
	protected final int varbit;

	public VarbitNode(final @Varbit int varbit) {
		this.varbit = varbit;
	}
	
	@Override
	public void onVarbitChange(Client client, int varbit) {
		if (varbit == this.varbit) 
			update(client);
	}

	@Override
	public void onVarpChange(Client client, int varp) {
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
