package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Optional;

import com.dzwnk.exporter.tree.TreeArray;
import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.varp.VarpBitNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.StructComposition;
import net.runelite.api.annotations.Varp;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class CombatAchievements extends Dataset {
	private static final int EASY_TIER = 3981;
	private static final int MEDIUM_TIER = 3982;
	private static final int HARD_TIER = 3983;
	private static final int ELITE_TIER = 3984;
	private static final int MASTER_TIER = 3985;
	private static final int GRANDMASTER_TIER = 3986;

	/** One bit per task: task 100 is bit 4 of the varp at index 3. */
	private static final int[] TASK_VARPS = {
		VarPlayerID.CA_TASK_COMPLETED_0,
		VarPlayerID.CA_TASK_COMPLETED_1,
		VarPlayerID.CA_TASK_COMPLETED_2,
		VarPlayerID.CA_TASK_COMPLETED_3,
		VarPlayerID.CA_TASK_COMPLETED_4,
		VarPlayerID.CA_TASK_COMPLETED_5,
		VarPlayerID.CA_TASK_COMPLETED_6,
		VarPlayerID.CA_TASK_COMPLETED_7,
		VarPlayerID.CA_TASK_COMPLETED_8,
		VarPlayerID.CA_TASK_COMPLETED_9,
		VarPlayerID.CA_TASK_COMPLETED_10,
		VarPlayerID.CA_TASK_COMPLETED_11,
		VarPlayerID.CA_TASK_COMPLETED_12,
		VarPlayerID.CA_TASK_COMPLETED_13,
		VarPlayerID.CA_TASK_COMPLETED_14,
		VarPlayerID.CA_TASK_COMPLETED_15,
		VarPlayerID.CA_TASK_COMPLETED_16,
		VarPlayerID.CA_TASK_COMPLETED_17,
		VarPlayerID.CA_TASK_COMPLETED_18,
		VarPlayerID.CA_TASK_COMPLETED_19,
		VarPlayerID.CA_TASK_COMPLETED_20,
	};

	/** Call on the client thread. */
	public CombatAchievements(Client client) {
		super("combat_achievements",
			tier(client, "easy", VarbitID.CA_TOTAL_TASKS_COMPLETED_EASY, EASY_TIER),
			tier(client, "medium", VarbitID.CA_TOTAL_TASKS_COMPLETED_MEDIUM, MEDIUM_TIER),
			tier(client, "hard", VarbitID.CA_TOTAL_TASKS_COMPLETED_HARD, HARD_TIER),
			tier(client, "elite", VarbitID.CA_TOTAL_TASKS_COMPLETED_ELITE, ELITE_TIER),
			tier(client, "master", VarbitID.CA_TOTAL_TASKS_COMPLETED_MASTER, MASTER_TIER),
			tier(client, "grandmaster", VarbitID.CA_TOTAL_TASKS_COMPLETED_GRANDMASTER, GRANDMASTER_TIER)
		);
	}

	private static TreeEntry tier(Client client, String key, final int totalId, final int tierId) {
		return new TreeEntry(key, new CombatAchievementsTier(client, totalId, tierId));
	}

	private static class CombatAchievementsTier extends TreeBranch {
		CombatAchievementsTier(final Client client, final int totalId, final int tierId) {
			super(
				varbitNumber("completed", totalId),
				entry("tasks", new CombatAchievementsTasks(client, tierId))
			);
		}
	}

	private static class CombatAchievementsTasks extends TreeArray {
		private static final int TASK_ID_PARAM = 1306;

		CombatAchievementsTasks(final Client client, final int tierId) {
			super();
			for (int structId : client.getEnum(tierId).getIntVals()) {
				final StructComposition taskStruct = client.getStructComposition(structId);
				final int taskId = taskStruct.getIntValue(TASK_ID_PARAM);
				final int varpIndex = taskId / 32;
				if (varpIndex < TASK_VARPS.length) {
					final int bit = taskId % 32;
					addElement(new CombatAchievementsTask(client, taskStruct, TASK_VARPS[varpIndex], bit));
				}
			}
		}
	}

	private static class CombatAchievementsTask extends VarpBitNode {
		private static final int BOSS_NAMES_ENUM = 3971;
		private static final int TASK_NAME_PARAM = 1308;
		private static final int TASK_BOSS_PARAM = 1312;

		private final String taskName;
		private final String bossName;
		CombatAchievementsTask(Client client, StructComposition taskStruct, final @Varp int varp, final int bit) {
			super(varp, bit);
			taskName = taskStruct.getStringValue(TASK_NAME_PARAM);
			bossName = client.getEnum(BOSS_NAMES_ENUM).getStringValue(taskStruct.getIntValue(TASK_BOSS_PARAM));
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return super.updateJson(client).map(complete -> {
				JsonObject obj = new JsonObject();
				obj.addProperty("name", taskName);
				obj.addProperty("boss", bossName);
				obj.add("complete", complete);
				return obj;
			});
		}
	}
}
