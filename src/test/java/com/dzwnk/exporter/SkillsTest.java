package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.google.gson.JsonElement;

import net.runelite.api.Skill;
import net.runelite.api.WorldType;

public class SkillsTest extends PluginTestBase {
	private void assertSkill(int level, int xp, String skill) {
		JsonElement saved = at(saved("skills"), skill);
		assertEquals(level, at(saved, "level").getAsInt());
		assertEquals(xp, at(saved, "xp").getAsInt());
	}

	private void setHitpoints() {
		game.xp.put(Skill.HITPOINTS, 1154);
		game.levels.put(Skill.HITPOINTS, 10);
	}

	@Test
	public void readsEverySkillAtLogin() {
		setHitpoints();
		login();
		logout();
		assertSkill(10, 1154, "hitpoints");
		assertSkill(1, 0, "attack");
		assertEquals(Skill.values().length, saved("skills").size());
	}

	@Test
	public void savesXpGainsWithoutBoosts() {
		setHitpoints();
		login();
		changeSkill(Skill.SAILING, 83, 2);
		logout();
		assertSkill(2, 83, "sailing");
	}

	@Test
	public void boostsAreNotSaved() {
		setHitpoints();
		login();
		changeSkill(Skill.HITPOINTS, 1154, 10); // Always sends a boosted level too
		logout();
		assertSkill(10, 1154, "hitpoints");
	}

	@Test
	public void ignoresBetaWorlds() {
		setHitpoints();
		login();
		startHop();
		game.worldTypes.add(WorldType.BETA_WORLD);
		changeSkill(Skill.ATTACK, 999, 9);
		finishHop();
		changeSkill(Skill.ATTACK, 9999, 20);
		logout();
		assertSkill(1, 0, "attack");
	}
}
