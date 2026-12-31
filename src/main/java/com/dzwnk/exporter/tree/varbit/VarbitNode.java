package com.dzwnk.exporter.tree.varbit;

import com.dzwnk.exporter.tree.TreeValue;

import lombok.Getter;
import net.runelite.api.Client;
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
			onVarbitChange(client);
	}

	public abstract void onVarbitChange(Client client);

	@Override
	public void onVarpChange(Client client, int varp) {
	}

	@Override
	public void onContainerChange() {
	}
}
