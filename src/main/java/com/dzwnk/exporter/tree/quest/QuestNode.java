package com.dzwnk.exporter.tree.quest;

import java.util.Locale;
import java.util.Map;

import com.dzwnk.exporter.tree.TreeValue;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Quest;
import net.runelite.api.Skill;

/** "not_started", "in_progress" or "finished". Checked every minute, as quests have no event of their own. */
public class QuestNode extends TreeValue {
	private final Quest quest;

	public QuestNode(final Quest quest) {
		this.quest = quest;
	}

	/** Runs a client script, so never call this from an event that can fire inside another script. */
	@Override
	public void update(Client client) {
		updateCache(new JsonPrimitive(quest.getState(client).name().toLowerCase(Locale.ROOT)));
	}

	@Override
	public void onMinute(Client client) {
		update(client);
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
	}

	@Override
	public void onVarbitChange(Client client, int varbit) {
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
}
