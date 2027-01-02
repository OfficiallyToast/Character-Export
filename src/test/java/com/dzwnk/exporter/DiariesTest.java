package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.junit.Test;

import com.dzwnk.exporter.datasets.Diaries;
import com.dzwnk.exporter.tree.TreeBranch;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class DiariesTest extends PluginTestBase {
	private static final int TASKS = 492;
	private static final String IRONMAN_TASK = "desert/medium/teleport_to_pollnivneach";

	private final TreeBranch tree = Diaries.createTree();

	private JsonObject readTree() {
		tree.update(game.client);
		return tree.toJson().getAsJsonObject();
	}

	/** The finished tasks as "area/tier/task". */
	private Set<String> finishedTasks() {
		Set<String> finished = new TreeSet<>();
		for (Map.Entry<String, JsonElement> area : readTree().entrySet()) {
			for (Map.Entry<String, JsonElement> tier : area.getValue().getAsJsonObject().entrySet()) {
				for (Map.Entry<String, JsonElement> task : at(tier.getValue(), "tasks").getAsJsonObject().entrySet()) {
					if (task.getValue().getAsBoolean()) {
						finished.add(area.getKey() + "/" + tier.getKey() + "/" + task.getKey());
					}
				}
			}
		}
		return finished;
	}

	@Test
	public void everyTierHasItsOwnFlagAndCount() {
		assertEquals(12, readTree().size());

		checkOnlyThisChanges(VarbitID.ARDOUGNE_DIARY_EASY_COMPLETE, 1, "ardougne", "easy", "complete");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_EASY_COUNT, 7, "ardougne", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_DIARY_MEDIUM_COMPLETE, 1, "ardougne", "medium", "complete");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_MED_COUNT, 7, "ardougne", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_DIARY_HARD_COMPLETE, 1, "ardougne", "hard", "complete");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_HARD_COUNT, 7, "ardougne", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_DIARY_ELITE_COMPLETE, 1, "ardougne", "elite", "complete");
		checkOnlyThisChanges(VarbitID.ARDOUGNE_ELITE_COUNT, 7, "ardougne", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.DESERT_DIARY_EASY_COMPLETE, 1, "desert", "easy", "complete");
		checkOnlyThisChanges(VarbitID.DESERT_EASY_COUNT, 7, "desert", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.DESERT_DIARY_MEDIUM_COMPLETE, 1, "desert", "medium", "complete");
		checkOnlyThisChanges(VarbitID.DESERT_MED_COUNT, 7, "desert", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.DESERT_DIARY_HARD_COMPLETE, 1, "desert", "hard", "complete");
		checkOnlyThisChanges(VarbitID.DESERT_HARD_COUNT, 7, "desert", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.DESERT_DIARY_ELITE_COMPLETE, 1, "desert", "elite", "complete");
		checkOnlyThisChanges(VarbitID.DESERT_ELITE_COUNT, 7, "desert", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.FALADOR_DIARY_EASY_COMPLETE, 1, "falador", "easy", "complete");
		checkOnlyThisChanges(VarbitID.FALADOR_EASY_COUNT, 7, "falador", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.FALADOR_DIARY_MEDIUM_COMPLETE, 1, "falador", "medium", "complete");
		checkOnlyThisChanges(VarbitID.FALADOR_MED_COUNT, 7, "falador", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.FALADOR_DIARY_HARD_COMPLETE, 1, "falador", "hard", "complete");
		checkOnlyThisChanges(VarbitID.FALADOR_HARD_COUNT, 7, "falador", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.FALADOR_DIARY_ELITE_COMPLETE, 1, "falador", "elite", "complete");
		checkOnlyThisChanges(VarbitID.FALADOR_ELITE_COUNT, 7, "falador", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.FREMENNIK_DIARY_EASY_COMPLETE, 1, "fremennik", "easy", "complete");
		checkOnlyThisChanges(VarbitID.FREMENNIK_EASY_COUNT, 7, "fremennik", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.FREMENNIK_DIARY_MEDIUM_COMPLETE, 1, "fremennik", "medium", "complete");
		checkOnlyThisChanges(VarbitID.FREMENNIK_MED_COUNT, 7, "fremennik", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.FREMENNIK_DIARY_HARD_COMPLETE, 1, "fremennik", "hard", "complete");
		checkOnlyThisChanges(VarbitID.FREMENNIK_HARD_COUNT, 7, "fremennik", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.FREMENNIK_DIARY_ELITE_COMPLETE, 1, "fremennik", "elite", "complete");
		checkOnlyThisChanges(VarbitID.FREMENNIK_ELITE_COUNT, 7, "fremennik", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.KANDARIN_DIARY_EASY_COMPLETE, 1, "kandarin", "easy", "complete");
		checkOnlyThisChanges(VarbitID.KANDARIN_EASY_COUNT, 7, "kandarin", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.KANDARIN_DIARY_MEDIUM_COMPLETE, 1, "kandarin", "medium", "complete");
		checkOnlyThisChanges(VarbitID.KANDARIN_MED_COUNT, 7, "kandarin", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.KANDARIN_DIARY_HARD_COMPLETE, 1, "kandarin", "hard", "complete");
		checkOnlyThisChanges(VarbitID.KANDARIN_HARD_COUNT, 7, "kandarin", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.KANDARIN_DIARY_ELITE_COMPLETE, 1, "kandarin", "elite", "complete");
		checkOnlyThisChanges(VarbitID.KANDARIN_ELITE_COUNT, 7, "kandarin", "elite", "tasks_done");

		// The first three tiers are older, with other names and 1 for started
		checkOnlyThisChanges(VarbitID.ATJUN_EASY_DONE, 2, "karamja", "easy", "complete");
		checkOnlyThisChanges(VarbitID.KARAMJA_EASY_COUNT, 7, "karamja", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.ATJUN_MED_DONE, 2, "karamja", "medium", "complete");
		checkOnlyThisChanges(VarbitID.KARAMJA_MED_COUNT, 7, "karamja", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.ATJUN_HARD_DONE, 2, "karamja", "hard", "complete");
		checkOnlyThisChanges(VarbitID.KARAMJA_HARD_COUNT, 7, "karamja", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.KARAMJA_DIARY_ELITE_COMPLETE, 1, "karamja", "elite", "complete");
		checkOnlyThisChanges(VarbitID.KARAMJA_ELITE_COUNT, 7, "karamja", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.KOUREND_DIARY_EASY_COMPLETE, 1, "kourend_and_kebos", "easy", "complete");
		checkOnlyThisChanges(VarbitID.KOUREND_EASY_COUNT, 7, "kourend_and_kebos", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.KOUREND_DIARY_MEDIUM_COMPLETE, 1, "kourend_and_kebos", "medium", "complete");
		checkOnlyThisChanges(VarbitID.KOUREND_MED_COUNT, 7, "kourend_and_kebos", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.KOUREND_DIARY_HARD_COMPLETE, 1, "kourend_and_kebos", "hard", "complete");
		checkOnlyThisChanges(VarbitID.KOUREND_HARD_COUNT, 7, "kourend_and_kebos", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.KOUREND_DIARY_ELITE_COMPLETE, 1, "kourend_and_kebos", "elite", "complete");
		checkOnlyThisChanges(VarbitID.KOUREND_ELITE_COUNT, 7, "kourend_and_kebos", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.LUMBRIDGE_DIARY_EASY_COMPLETE, 1, "lumbridge_and_draynor", "easy", "complete");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_EASY_COUNT, 7, "lumbridge_and_draynor", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_DIARY_MEDIUM_COMPLETE, 1, "lumbridge_and_draynor", "medium", "complete");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_MED_COUNT, 7, "lumbridge_and_draynor", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_DIARY_HARD_COMPLETE, 1, "lumbridge_and_draynor", "hard", "complete");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_HARD_COUNT, 7, "lumbridge_and_draynor", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_DIARY_ELITE_COMPLETE, 1, "lumbridge_and_draynor", "elite", "complete");
		checkOnlyThisChanges(VarbitID.LUMBRIDGE_ELITE_COUNT, 7, "lumbridge_and_draynor", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.MORYTANIA_DIARY_EASY_COMPLETE, 1, "morytania", "easy", "complete");
		checkOnlyThisChanges(VarbitID.MORYTANIA_EASY_COUNT, 7, "morytania", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.MORYTANIA_DIARY_MEDIUM_COMPLETE, 1, "morytania", "medium", "complete");
		checkOnlyThisChanges(VarbitID.MORYTANIA_MED_COUNT, 7, "morytania", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.MORYTANIA_DIARY_HARD_COMPLETE, 1, "morytania", "hard", "complete");
		checkOnlyThisChanges(VarbitID.MORYTANIA_HARD_COUNT, 7, "morytania", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.MORYTANIA_DIARY_ELITE_COMPLETE, 1, "morytania", "elite", "complete");
		checkOnlyThisChanges(VarbitID.MORYTANIA_ELITE_COUNT, 7, "morytania", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.VARROCK_DIARY_EASY_COMPLETE, 1, "varrock", "easy", "complete");
		checkOnlyThisChanges(VarbitID.VARROCK_EASY_COUNT, 7, "varrock", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.VARROCK_DIARY_MEDIUM_COMPLETE, 1, "varrock", "medium", "complete");
		checkOnlyThisChanges(VarbitID.VARROCK_MED_COUNT, 7, "varrock", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.VARROCK_DIARY_HARD_COMPLETE, 1, "varrock", "hard", "complete");
		checkOnlyThisChanges(VarbitID.VARROCK_HARD_COUNT, 7, "varrock", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.VARROCK_DIARY_ELITE_COMPLETE, 1, "varrock", "elite", "complete");
		checkOnlyThisChanges(VarbitID.VARROCK_ELITE_COUNT, 7, "varrock", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.WESTERN_DIARY_EASY_COMPLETE, 1, "western_provinces", "easy", "complete");
		checkOnlyThisChanges(VarbitID.WESTERN_EASY_COUNT, 7, "western_provinces", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.WESTERN_DIARY_MEDIUM_COMPLETE, 1, "western_provinces", "medium", "complete");
		checkOnlyThisChanges(VarbitID.WESTERN_MED_COUNT, 7, "western_provinces", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.WESTERN_DIARY_HARD_COMPLETE, 1, "western_provinces", "hard", "complete");
		checkOnlyThisChanges(VarbitID.WESTERN_HARD_COUNT, 7, "western_provinces", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.WESTERN_DIARY_ELITE_COMPLETE, 1, "western_provinces", "elite", "complete");
		checkOnlyThisChanges(VarbitID.WESTERN_ELITE_COUNT, 7, "western_provinces", "elite", "tasks_done");

		checkOnlyThisChanges(VarbitID.WILDERNESS_DIARY_EASY_COMPLETE, 1, "wilderness", "easy", "complete");
		checkOnlyThisChanges(VarbitID.WILDERNESS_EASY_COUNT, 7, "wilderness", "easy", "tasks_done");
		checkOnlyThisChanges(VarbitID.WILDERNESS_DIARY_MEDIUM_COMPLETE, 1, "wilderness", "medium", "complete");
		checkOnlyThisChanges(VarbitID.WILDERNESS_MED_COUNT, 7, "wilderness", "medium", "tasks_done");
		checkOnlyThisChanges(VarbitID.WILDERNESS_DIARY_HARD_COMPLETE, 1, "wilderness", "hard", "complete");
		checkOnlyThisChanges(VarbitID.WILDERNESS_HARD_COUNT, 7, "wilderness", "hard", "tasks_done");
		checkOnlyThisChanges(VarbitID.WILDERNESS_DIARY_ELITE_COMPLETE, 1, "wilderness", "elite", "complete");
		checkOnlyThisChanges(VarbitID.WILDERNESS_ELITE_COUNT, 7, "wilderness", "elite", "tasks_done");
	}

	private void checkOnlyThisChanges(int varbit, int value, String area, String tier, String key) {
		JsonObject expected = readTree().deepCopy();
		JsonObject expectedTier = at(expected, area, tier).getAsJsonObject();
		if (key.equals("complete")) {
			expectedTier.addProperty(key, true);
		} else {
			expectedTier.addProperty(key, value);
		}
		game.varbits.put(varbit, value);
		// Numbers have different types, so compare the text
		assertEquals(area + " " + tier, expected.toString(), readTree().toString());
		game.varbits.clear();
	}

	@Test
	public void startedKaramjaDiaryIsNotComplete() {
		game.varbits.put(VarbitID.ATJUN_EASY_DONE, 1);
		assertFalse(at(readTree(), "karamja", "easy", "complete").getAsBoolean());
	}

	/** Sets every bit the diaries could use, one at a time. */
	@Test
	public void everyTaskHasItsOwnBit() throws IllegalAccessException {
		assertEquals(Set.of(), finishedTasks());
		Set<String> found = new TreeSet<>();
		for (Field field : VarPlayerID.class.getFields()) {
			if (field.getName().matches("\\w+_ACHIEVEMENT_DIARY2?|ATJUN_TASKS_4")) {
				int varp = field.getInt(null);
				for (int bit = 0; bit < 32; bit++) {
					game.varps.put(varp, 1 << bit);
					addNewTask(found, field.getName() + " bit " + bit);
				}
				game.varps.clear();
			}
		}
		// Most Karamja tasks have a varbit each, and some of those count to 5
		for (Field field : VarbitID.class.getFields()) {
			if (field.getName().matches("ATJUN_(EASY|MED|HARD)_(?!DONE|REWARD).*")) {
				int varbit = field.getInt(null);
				boolean isCounted = field.getName().matches(".*(BANANA|SEAWEED|PALM)");
				if (isCounted) {
					game.varbits.put(varbit, 4);
					assertEquals(field.getName(), Set.of(), finishedTasks());
				}
				game.varbits.put(varbit, isCounted ? 5 : 1);
				assertEquals(field.getName(), 1, finishedTasks().size());
				addNewTask(found, field.getName());
				game.varbits.clear();
			}
		}
		assertEquals(TASKS, found.size());
	}

	private void addNewTask(Set<String> found, String source) {
		Set<String> finished = finishedTasks();
		assertTrue(source + " sets " + finished, finished.size() <= 1);
		for (String task : finished) {
			boolean isNew = found.add(task);
			assertTrue(source + " sets " + task + " again", isNew || task.equals(IRONMAN_TASK));
		}
	}

	@Test
	public void ironmenHaveTheirOwnBitForPollnivneach() {
		game.varps.put(VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 1 << 22);
		assertEquals("House tablet", Set.of(IRONMAN_TASK), finishedTasks());
		game.varps.clear();
		game.varps.put(VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 1 << 9);
		assertEquals("House portal", Set.of(IRONMAN_TASK), finishedTasks());
	}

	@Test
	public void savesTasksFinishedWhilePlaying() {
		login();
		changeVarp(VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 1 << 31 | 1 << 1);
		changeVarbit(VarbitID.VARROCK_DIARY_HARD_COMPLETE, 1);
		logout();
		JsonElement varrock = at(saved("diaries"), "varrock");
		assertTrue(at(varrock, "easy", "tasks", "browse_thessalias_store").getAsBoolean());
		assertTrue(at(varrock, "hard", "tasks", "make_waka_canoe_near_edgeville").getAsBoolean());
		assertTrue(at(varrock, "hard", "complete").getAsBoolean());
		assertFalse(at(varrock, "elite", "complete").getAsBoolean());
	}
}
