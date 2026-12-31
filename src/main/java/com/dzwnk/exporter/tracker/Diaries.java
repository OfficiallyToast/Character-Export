package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.varbit.VarbitNode;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.gameval.VarbitID;

public class Diaries {
	public static TreeBranch createTree() {
		return new TreeBranch(
			branch("ardougne",
				tier("easy", VarbitID.ARDOUGNE_DIARY_EASY_COMPLETE, VarbitID.ARDOUGNE_EASY_COUNT),
				tier("medium", VarbitID.ARDOUGNE_DIARY_MEDIUM_COMPLETE, VarbitID.ARDOUGNE_MED_COUNT),
				tier("hard", VarbitID.ARDOUGNE_DIARY_HARD_COMPLETE, VarbitID.ARDOUGNE_HARD_COUNT),
				tier("elite", VarbitID.ARDOUGNE_DIARY_ELITE_COMPLETE, VarbitID.ARDOUGNE_ELITE_COUNT)
			),
			branch("desert",
				tier("easy", VarbitID.DESERT_DIARY_EASY_COMPLETE, VarbitID.DESERT_EASY_COUNT),
				tier("medium", VarbitID.DESERT_DIARY_MEDIUM_COMPLETE, VarbitID.DESERT_MED_COUNT),
				tier("hard", VarbitID.DESERT_DIARY_HARD_COMPLETE, VarbitID.DESERT_HARD_COUNT),
				tier("elite", VarbitID.DESERT_DIARY_ELITE_COMPLETE, VarbitID.DESERT_ELITE_COUNT)
			),
			branch("falador",
				tier("easy", VarbitID.FALADOR_DIARY_EASY_COMPLETE, VarbitID.FALADOR_EASY_COUNT),
				tier("medium", VarbitID.FALADOR_DIARY_MEDIUM_COMPLETE, VarbitID.FALADOR_MED_COUNT),
				tier("hard", VarbitID.FALADOR_DIARY_HARD_COMPLETE, VarbitID.FALADOR_HARD_COUNT),
				tier("elite", VarbitID.FALADOR_DIARY_ELITE_COMPLETE, VarbitID.FALADOR_ELITE_COUNT)
			),
			branch("fremennik",
				tier("easy", VarbitID.FREMENNIK_DIARY_EASY_COMPLETE, VarbitID.FREMENNIK_EASY_COUNT),
				tier("medium", VarbitID.FREMENNIK_DIARY_MEDIUM_COMPLETE, VarbitID.FREMENNIK_MED_COUNT),
				tier("hard", VarbitID.FREMENNIK_DIARY_HARD_COMPLETE, VarbitID.FREMENNIK_HARD_COUNT),
				tier("elite", VarbitID.FREMENNIK_DIARY_ELITE_COMPLETE, VarbitID.FREMENNIK_ELITE_COUNT)
			),
			branch("kandarin",
				tier("easy", VarbitID.KANDARIN_DIARY_EASY_COMPLETE, VarbitID.KANDARIN_EASY_COUNT),
				tier("medium", VarbitID.KANDARIN_DIARY_MEDIUM_COMPLETE, VarbitID.KANDARIN_MED_COUNT),
				tier("hard", VarbitID.KANDARIN_DIARY_HARD_COMPLETE, VarbitID.KANDARIN_HARD_COUNT),
				tier("elite", VarbitID.KANDARIN_DIARY_ELITE_COMPLETE, VarbitID.KANDARIN_ELITE_COUNT)
			),
			branch("karamja",
				karamjaTier("easy", VarbitID.ATJUN_EASY_DONE, VarbitID.KARAMJA_EASY_COUNT),
				karamjaTier("medium", VarbitID.ATJUN_MED_DONE, VarbitID.KARAMJA_MED_COUNT),
				karamjaTier("hard", VarbitID.ATJUN_HARD_DONE, VarbitID.KARAMJA_HARD_COUNT),
				tier("elite", VarbitID.KARAMJA_DIARY_ELITE_COMPLETE, VarbitID.KARAMJA_ELITE_COUNT)
			),
			branch("kourend_and_kebos",
				tier("easy", VarbitID.KOUREND_DIARY_EASY_COMPLETE, VarbitID.KOUREND_EASY_COUNT),
				tier("medium", VarbitID.KOUREND_DIARY_MEDIUM_COMPLETE, VarbitID.KOUREND_MED_COUNT),
				tier("hard", VarbitID.KOUREND_DIARY_HARD_COMPLETE, VarbitID.KOUREND_HARD_COUNT),
				tier("elite", VarbitID.KOUREND_DIARY_ELITE_COMPLETE, VarbitID.KOUREND_ELITE_COUNT)
			),
			branch("lumbridge_and_draynor",
				tier("easy", VarbitID.LUMBRIDGE_DIARY_EASY_COMPLETE, VarbitID.LUMBRIDGE_EASY_COUNT),
				tier("medium", VarbitID.LUMBRIDGE_DIARY_MEDIUM_COMPLETE, VarbitID.LUMBRIDGE_MED_COUNT),
				tier("hard", VarbitID.LUMBRIDGE_DIARY_HARD_COMPLETE, VarbitID.LUMBRIDGE_HARD_COUNT),
				tier("elite", VarbitID.LUMBRIDGE_DIARY_ELITE_COMPLETE, VarbitID.LUMBRIDGE_ELITE_COUNT)
			),
			branch("morytania",
				tier("easy", VarbitID.MORYTANIA_DIARY_EASY_COMPLETE, VarbitID.MORYTANIA_EASY_COUNT),
				tier("medium", VarbitID.MORYTANIA_DIARY_MEDIUM_COMPLETE, VarbitID.MORYTANIA_MED_COUNT),
				tier("hard", VarbitID.MORYTANIA_DIARY_HARD_COMPLETE, VarbitID.MORYTANIA_HARD_COUNT),
				tier("elite", VarbitID.MORYTANIA_DIARY_ELITE_COMPLETE, VarbitID.MORYTANIA_ELITE_COUNT)
			),
			branch("varrock",
				tier("easy", VarbitID.VARROCK_DIARY_EASY_COMPLETE, VarbitID.VARROCK_EASY_COUNT),
				tier("medium", VarbitID.VARROCK_DIARY_MEDIUM_COMPLETE, VarbitID.VARROCK_MED_COUNT),
				tier("hard", VarbitID.VARROCK_DIARY_HARD_COMPLETE, VarbitID.VARROCK_HARD_COUNT),
				tier("elite", VarbitID.VARROCK_DIARY_ELITE_COMPLETE, VarbitID.VARROCK_ELITE_COUNT)
			),
			branch("western_provinces",
				tier("easy", VarbitID.WESTERN_DIARY_EASY_COMPLETE, VarbitID.WESTERN_EASY_COUNT),
				tier("medium", VarbitID.WESTERN_DIARY_MEDIUM_COMPLETE, VarbitID.WESTERN_MED_COUNT),
				tier("hard", VarbitID.WESTERN_DIARY_HARD_COMPLETE, VarbitID.WESTERN_HARD_COUNT),
				tier("elite", VarbitID.WESTERN_DIARY_ELITE_COMPLETE, VarbitID.WESTERN_ELITE_COUNT)
			),
			branch("wilderness",
				tier("easy", VarbitID.WILDERNESS_DIARY_EASY_COMPLETE, VarbitID.WILDERNESS_EASY_COUNT),
				tier("medium", VarbitID.WILDERNESS_DIARY_MEDIUM_COMPLETE, VarbitID.WILDERNESS_MED_COUNT),
				tier("hard", VarbitID.WILDERNESS_DIARY_HARD_COMPLETE, VarbitID.WILDERNESS_HARD_COUNT),
				tier("elite", VarbitID.WILDERNESS_DIARY_ELITE_COMPLETE, VarbitID.WILDERNESS_ELITE_COUNT)
			)
		);
	}

	private static TreeEntry tier(final String tag, final @Varbit int complete, final @Varbit int count) {
		return branch(tag,
			varbitFlag("complete", complete),
			varbitNumber("tasks_done", count)
		);
	}

	private static TreeEntry karamjaTier(final String tag, final @Varbit int complete, final @Varbit int count) {
		return branch(tag,
			entry("complete", new KaramjaCompleteNode(complete)),
			varbitNumber("tasks_done", count)
		);
	}

	/** Karamja's easy, medium and hard varbits are 1 once the diary is started and 2 when every task is done. */
	private static class KaramjaCompleteNode extends VarbitNode {
		private static final int ALL_TASKS_DONE = 2;

		public KaramjaCompleteNode(final @Varbit int varbit) {
			super(varbit);
		}

		@Override
		public void update(Client client) {
			updateCache(new JsonPrimitive(client.getVarbitValue(varbit) == ALL_TASKS_DONE));
		}
	}
}
