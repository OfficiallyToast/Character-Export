package com.dzwnk.exporter.tree.varbit;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.VarbitChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;

import lombok.Getter;
import net.runelite.api.annotations.Varp;

public abstract class VarbitNode extends TreeValue {
	@Getter
	protected final int varbit;

	public VarbitNode(final @Varp int varbit) {
		this.varbit = varbit;
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, VarbitChangeEvent.class).ifPresent(cEvent->{
			if (cEvent.getVarbit() == varbit) {
				needsUpdate();
			}
		});
	}
}
