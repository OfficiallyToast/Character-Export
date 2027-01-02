package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.dzwnk.exporter.datasets.CombatAchievements;
import com.dzwnk.exporter.tree.TreeBranch;
import com.google.gson.JsonObject;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** Uses a few made-up tasks in the same layout as the game's data. */
public class CombatAchievementsTest extends PluginTestBase {
	private static final int BOSS_NAMES_ENUM = 3971;
	private static final int EASY_ENUM = 3981;
	private static final int HARD_ENUM = 3983;
	private static final int TASK_ID_PARAM = 1306;
	private static final int TASK_NAME_PARAM = 1308;
	private static final int TASK_BOSS_PARAM = 1312;
	private static final int NO_BOSS = 0;
	private static final int KREEARRA = 1;
	/** 21 varps with 32 tasks each. */
	private static final int MAX_TASKS = 672;

	@Before
	public void addTasks() {
		game.enums.put(BOSS_NAMES_ENUM, new FakeGameData().with(NO_BOSS, "None").with(KREEARRA, "Kree'arra"));
		game.enums.put(EASY_ENUM, new FakeGameData(100, 101));
		game.enums.put(HARD_ENUM, new FakeGameData(102, 103));
		addTask(100, 0, "Noxious Foe", NO_BOSS);
		addTask(101, 31, "Collector's Edition: Part 1!", KREEARRA);
		addTask(102, 32, "Swoop No More", KREEARRA);
		addTask(103, MAX_TASKS, "Task From The Future", KREEARRA);
	}

	private void addTask(int structId, int id, String name, int boss) {
		game.structs.put(structId, new FakeGameData()
			.with(TASK_ID_PARAM, id).with(TASK_NAME_PARAM, name).with(TASK_BOSS_PARAM, boss));
	}

	@Test
	public void groupsTasksByBossThenTier() {
		game.varbits.put(VarbitID.CA_TOTAL_TASKS_COMPLETED_HARD, 1);
		game.varps.put(VarPlayerID.CA_TASK_COMPLETED_1, 1);
		login();
		// Tasks the varps don't cover yet are left out
		assertEquals(parse("{\"general\": {\"easy\": {\"noxious_foe\": false}},"
			+ "\"kreearra\": {\"easy\": {\"collectors_edition_part_1\": false}, \"hard\": {\"swoop_no_more\": true}}}"),
			at(saved("combat_achievements"), "bosses"));
		assertEquals(1, at(saved("combat_achievements"), "tiers", "hard", "tasks_done").getAsInt());
		assertEquals(0, at(saved("combat_achievements"), "tiers", "easy", "tasks_done").getAsInt());
	}

	@Test
	public void savesTasksFinishedWhilePlaying() {
		login();
		changeVarp(VarPlayerID.CA_TASK_COMPLETED_0, 1 << 31);
		logout();
		JsonObject bosses = at(saved("combat_achievements"), "bosses").getAsJsonObject();
		assertTrue(at(bosses, "kreearra", "easy", "collectors_edition_part_1").getAsBoolean());
		assertFalse(at(bosses, "general", "easy", "noxious_foe").getAsBoolean());
	}

	@Test
	public void everyTaskIdHasItsOwnBit() throws ReflectiveOperationException {
		int[] structIds = new int[MAX_TASKS];
		for (int id = 0; id < MAX_TASKS; id++) {
			structIds[id] = 1000 + id;
			addTask(structIds[id], id, "Task " + id, KREEARRA);
		}
		game.enums.put(EASY_ENUM, new FakeGameData(structIds));
		TreeBranch tree = CombatAchievements.createTree(game.client);

		for (int id = 0; id < MAX_TASKS; id++) {
			game.varps.clear();
			game.varps.put(VarPlayerID.class.getField("CA_TASK_COMPLETED_" + id / 32).getInt(null), 1 << id % 32);
			tree.update(game.client);
			JsonObject tasks = at(tree.toJson(), "bosses", "kreearra", "easy").getAsJsonObject();
			assertEquals(1, tasks.entrySet().stream().filter(task -> task.getValue().getAsBoolean()).count());
			assertTrue("Task " + id, tasks.get("task_" + id).getAsBoolean());
		}
	}
}
