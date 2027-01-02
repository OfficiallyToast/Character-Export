package com.dzwnk.exporter.tree.varp;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;
import com.dzwnk.exporter.tree.ChangeEvent.VarpChangeEvent;

import lombok.Getter;
import net.runelite.api.annotations.Varp;

public abstract class VarpNode extends TreeValue {
	@Getter
	protected final int varp;

	public VarpNode(final @Varp int varp) {
		this.varp = varp;
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, VarpChangeEvent.class).ifPresent(cEvent->{
			if (cEvent.getVarp() == varp) {
				needsUpdate();
			}
		});
	}
}
