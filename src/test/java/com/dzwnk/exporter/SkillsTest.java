package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileTime;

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
	public void savesNothingBeforeSkillsArrive() {
		login();
		logout();
		assertFalse(Files.exists(path("skills")));
	}

	@Test
	public void readsEverySkillAtLogin() {
		setHitpoints();
		login();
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
	public void boostsAloneAreNotSaved() throws IOException {
		setHitpoints();
		login();
		FileTime longAgo = FileTime.fromMillis(1_000_000_000_000L);
		Files.setLastModifiedTime(path("skills"), longAgo);
		changeSkill(Skill.HITPOINTS, 1154, 10); // Always sends a boosted level too
		logout();
		assertEquals(longAgo, Files.getLastModifiedTime(path("skills")));
	}

	@Test
	public void ignoresSpecialWorlds() {
		setHitpoints();
		login();
		startHop();
		game.worldTypes.add(WorldType.SEASONAL);
		changeSkill(Skill.ATTACK, 999, 9);
		finishHop();
		changeSkill(Skill.ATTACK, 9999, 20);
		logout();
		assertSkill(1, 0, "attack");
	}

	@Test
	public void keepsSavedSkillsUntilTheyArrive() {
		setHitpoints();
		login();
		logout();
		game.xp.clear();
		game.levels.clear();
		login();
		logout();
		assertSkill(10, 1154, "hitpoints");
	}
}
