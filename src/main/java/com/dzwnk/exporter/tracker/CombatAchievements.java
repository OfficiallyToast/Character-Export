package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.EnumComposition;
import net.runelite.api.StructComposition;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** Tasks are read from the game's own data, so new ones appear after a game update. */
@Slf4j
public class CombatAchievements {
	// RuneLite has no names for these IDs
	private static final int BOSS_NAMES_ENUM = 3971;
	private static final int TASK_ID_PARAM = 1306;
	private static final int TASK_NAME_PARAM = 1308;
	private static final int TASK_BOSS_PARAM = 1312;

	private static final String[] TIERS = {"easy", "medium", "hard", "elite", "master", "grandmaster"};
	/** Lists each tier's tasks as struct IDs, in the same order as TIERS. */
	private static final int[] TIER_ENUMS = {3981, 3982, 3983, 3984, 3985, 3986};

	/** One bit per task: task 100 is bit 4 of the varp at index 3. */
	private static final int[] TASK_VARPS = {
		VarPlayerID.CA_TASK_COMPLETED_0, VarPlayerID.CA_TASK_COMPLETED_1, VarPlayerID.CA_TASK_COMPLETED_2,
		VarPlayerID.CA_TASK_COMPLETED_3, VarPlayerID.CA_TASK_COMPLETED_4, VarPlayerID.CA_TASK_COMPLETED_5,
		VarPlayerID.CA_TASK_COMPLETED_6, VarPlayerID.CA_TASK_COMPLETED_7, VarPlayerID.CA_TASK_COMPLETED_8,
		VarPlayerID.CA_TASK_COMPLETED_9, VarPlayerID.CA_TASK_COMPLETED_10, VarPlayerID.CA_TASK_COMPLETED_11,
		VarPlayerID.CA_TASK_COMPLETED_12, VarPlayerID.CA_TASK_COMPLETED_13, VarPlayerID.CA_TASK_COMPLETED_14,
		VarPlayerID.CA_TASK_COMPLETED_15, VarPlayerID.CA_TASK_COMPLETED_16, VarPlayerID.CA_TASK_COMPLETED_17,
		VarPlayerID.CA_TASK_COMPLETED_18, VarPlayerID.CA_TASK_COMPLETED_19, VarPlayerID.CA_TASK_COMPLETED_20,
	};

	/** Call on the client thread. */
	public static TreeBranch createTree(Client client) {
		return new TreeBranch(
			branch("tiers",
				tier("easy", VarbitID.CA_TOTAL_TASKS_COMPLETED_EASY),
				tier("medium", VarbitID.CA_TOTAL_TASKS_COMPLETED_MEDIUM),
				tier("hard", VarbitID.CA_TOTAL_TASKS_COMPLETED_HARD),
				tier("elite", VarbitID.CA_TOTAL_TASKS_COMPLETED_ELITE),
				tier("master", VarbitID.CA_TOTAL_TASKS_COMPLETED_MASTER),
				tier("grandmaster", VarbitID.CA_TOTAL_TASKS_COMPLETED_GRANDMASTER)
			),
			entry("bosses", createBosses(client))
		);
	}

	private static TreeEntry tier(String tag, int tasksDoneVarbit) {
		return branch(tag, varbitNumber("tasks_done", tasksDoneVarbit));
	}

	private static TreeBranch createBosses(Client client) {
		// Boss -> tier -> tasks. Bosses are sorted by name, and tiers go from easy to grandmaster
		Map<String, Map<String, List<TreeEntry>>> bosses = new TreeMap<>();
		EnumComposition bossNames = client.getEnum(BOSS_NAMES_ENUM);

		for (int i = 0; i < TIERS.length; i++) {
			for (int structId : client.getEnum(TIER_ENUMS[i]).getIntVals()) {
				StructComposition task = client.getStructComposition(structId);
				int id = task.getIntValue(TASK_ID_PARAM);
				String name = task.getStringValue(TASK_NAME_PARAM);
				if (id < 0 || id / 32 >= TASK_VARPS.length) {
					log.warn("Skipping combat achievement {} ({}), TASK_VARPS needs the next varp", id, name);
					continue;
				}
				String boss = toBossKey(bossNames.getStringValue(task.getIntValue(TASK_BOSS_PARAM)));
				bosses.computeIfAbsent(boss, key -> new LinkedHashMap<>())
					.computeIfAbsent(TIERS[i], key -> new ArrayList<>())
					.add(varpBit(toKey(name), TASK_VARPS[id / 32], id % 32));
			}
		}

		List<TreeEntry> entries = new ArrayList<>();
		bosses.forEach((boss, tiers) -> entries.add(entry(boss, createBoss(tiers))));
		return new TreeBranch(entries.toArray(new TreeEntry[0]));
	}

	private static TreeBranch createBoss(Map<String, List<TreeEntry>> tiers) {
		List<TreeEntry> entries = new ArrayList<>();
		tiers.forEach((tier, tasks) -> entries.add(branch(tier, tasks.toArray(new TreeEntry[0]))));
		return new TreeBranch(entries.toArray(new TreeEntry[0]));
	}

	/** The game uses "None" for tasks that don't belong to a boss. */
	private static String toBossKey(String name) {
		String key = toKey(name);
		return key.equals("none") ? "general" : key;
	}

	/** "Kree'arra" becomes "kreearra", and "Theatre of Blood: Hard Mode" becomes "theatre_of_blood_hard_mode". */
	private static String toKey(String name) {
		return name.toLowerCase(Locale.ROOT)
			.replace("'", "")
			.replaceAll("[^a-z0-9]+", "_")
			.replaceAll("^_|_$", "");
	}
}
