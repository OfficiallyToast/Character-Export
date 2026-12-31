package com.dzwnk.exporter.tree.skill;

import java.util.Map;

import com.dzwnk.exporter.tree.TreeValue;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;

/** The real level and XP of a skill. Ignores boosts and drains. */
public class SkillNode extends TreeValue {
	private final Skill skill;

	public SkillNode(final Skill skill) {
		this.skill = skill;
	}

	@Override
	public void update(Client client) {
		// Every account starts with Hitpoints XP, so 0 means the skills haven't arrived yet
		if (client.getSkillExperience(Skill.HITPOINTS) == 0) {
			return;
		}
		JsonObject value = new JsonObject();
		value.addProperty("level", client.getRealSkillLevel(skill));
		value.addProperty("xp", client.getSkillExperience(skill));
		updateCache(value);
	}

	@Override
	public void onStatChange(Client client, Skill skill) {
		if (skill == this.skill)
			update(client);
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
	public void onMinute(Client client) {
	}

	@Override
	public void onCollectionItems(Client client, Map<Integer, Integer> items, boolean complete) {
	}
}
