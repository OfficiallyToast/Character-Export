package com.dzwnk.exporter.tree.widget;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.WidgetChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;

import lombok.Getter;

public abstract class WidgetNode extends TreeValue {
	@Getter
	protected final int groupId;

	public WidgetNode(final int groupId) {
		this.groupId = groupId;
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, WidgetChangeEvent.class).ifPresent(cEvent->{
			if (cEvent.getGroupId() == groupId) {
				needsUpdate();
			}
		});
	}
}
