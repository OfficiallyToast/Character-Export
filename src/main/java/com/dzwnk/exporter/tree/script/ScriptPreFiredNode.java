package com.dzwnk.exporter.tree.script;

import java.util.HashSet;
import java.util.Set;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;
import com.dzwnk.exporter.tree.ChangeEvent.ScriptPreFiredEvent;

public abstract class ScriptPreFiredNode extends TreeValue {
	private static Set<Integer> subscribedScripts = new HashSet<>();
	final int scriptId;

	public ScriptPreFiredNode(final int scriptId) {
		this.scriptId = scriptId;
		subscribedScripts.add(this.scriptId);
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, ScriptPreFiredEvent.class).ifPresent(cEvent->{
			if (cEvent.getScriptId() == scriptId) {
				onScriptPrefiredEvent(cEvent.getArguments());
			}
		});
	}

	public abstract void onScriptPrefiredEvent(Object[] arguments);

	public static boolean anySubscribedTo(final Integer scriptId) {
		return subscribedScripts.contains(scriptId);
	}
}
