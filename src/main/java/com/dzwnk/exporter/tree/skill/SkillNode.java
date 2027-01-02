package com.dzwnk.exporter.tree.skill;

import java.util.Optional;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.SkillChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.Skill;

/** The real level and XP of a skill. Ignores boosts and drains. */
public class SkillNode extends TreeValue {
	private final Skill skill;

	public SkillNode(final Skill skill) {
		this.skill = skill;
	}

	@Override
	public Optional<JsonElement> updateJson(Client client) {
		JsonObject value = new JsonObject();
		value.addProperty("level", client.getRealSkillLevel(skill));
		value.addProperty("xp", client.getSkillExperience(skill));
		return Optional.of(value);
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, SkillChangeEvent.class).ifPresent(cEvent->{
			if (cEvent.getSkill() == skill) {
				needsUpdate();
			}
		});
	}
}
