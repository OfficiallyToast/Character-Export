package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.junit.Test;

import com.dzwnk.exporter.tracker.Diaries;
import com.dzwnk.exporter.tree.TreeBranch;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Varbits;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class DiariesTest extends PluginTestBase {
	private static final int TASKS = 492;
	private static final String IRONMAN_TASK = "desert/medium/teleport_to_pollnivneach";
	/** Our keys, and the names RuneLite uses for the same areas. */
	private static final String[][] AREAS = {
		{"ardougne", "ARDOUGNE"}, {"desert", "DESERT"}, {"falador", "FALADOR"}, {"fremennik", "FREMENNIK"},
		{"kandarin", "KANDARIN"}, {"karamja", "KARAMJA"}, {"kourend_and_kebos", "KOUREND"},
		{"lumbridge_and_draynor", "LUMBRIDGE"}, {"morytania", "MORYTANIA"}, {"varrock", "VARROCK"},
		{"western_provinces", "WESTERN"}, {"wilderness", "WILDERNESS"},
	};
	private static final String[] TIERS = {"easy", "medium", "hard", "elite"};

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

	private static int id(Class<?> ids, String name) throws ReflectiveOperationException {
		return ids.getField(name).getInt(null);
	}

	@Test
	public void everyTierHasItsOwnFlagAndCount() throws ReflectiveOperationException {
		assertEquals(AREAS.length, readTree().size());
		for (String[] area : AREAS) {
			for (String tier : TIERS) {
				String name = area[1] + "_" + tier.toUpperCase();
				boolean startsAtOne = area[0].equals("karamja") && !tier.equals("elite");
				// Varbits is RuneLite's older list, so this checks our IDs against a second source
				checkOnlyThisChanges(id(Varbits.class, "DIARY_" + name), startsAtOne ? 2 : 1, area[0], tier, "complete");
				checkOnlyThisChanges(id(VarbitID.class, name.replace("MEDIUM", "MED") + "_COUNT"), 7, area[0], tier, "tasks_done");
			}
		}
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
		game.varbits.put(Varbits.DIARY_KARAMJA_EASY, 1);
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
		changeVarbit(Varbits.DIARY_VARROCK_HARD, 1);
		logout();
		JsonElement varrock = at(saved("diaries"), "varrock");
		assertTrue(at(varrock, "easy", "tasks", "browse_thessalias_store").getAsBoolean());
		assertTrue(at(varrock, "hard", "tasks", "make_waka_canoe_near_edgeville").getAsBoolean());
		assertTrue(at(varrock, "hard", "complete").getAsBoolean());
		assertFalse(at(varrock, "elite", "complete").getAsBoolean());
	}
}
