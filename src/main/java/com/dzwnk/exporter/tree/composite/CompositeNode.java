package com.dzwnk.exporter.tree.composite;

import java.util.Set;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.VarbitChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.VarpChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;

import lombok.Getter;

public abstract class CompositeNode extends TreeValue {
	@Getter
	private final Set<Integer> varbits;
	@Getter
	private final Set<Integer> varps;

	public CompositeNode(final Set<Integer> varbits, final Set<Integer> varps) {
		this.varbits = varbits;
		this.varps = varps;
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, VarbitChangeEvent.class).ifPresent(cEvent->{
			if (varbits.contains(cEvent.getVarbit())) {
				needsUpdate();
			}
		});
		CastOptional.cast(event, VarpChangeEvent.class).ifPresent(cEvent->{
			if (varps.contains(cEvent.getVarp())) {
				needsUpdate();
			}
		});
	}
}
