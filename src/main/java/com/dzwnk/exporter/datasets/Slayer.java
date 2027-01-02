package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.dzwnk.exporter.runelite.GameDataWrapper;
import com.dzwnk.exporter.runelite.chain.ChainInteger;
import com.dzwnk.exporter.tree.composite.CompositeNode;
import com.dzwnk.exporter.tree.varbit.VarbitNode;
import com.dzwnk.exporter.tree.varp.VarpNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.gameval.DBTableID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class Slayer extends Dataset {
	public Slayer() {
		super("slayer",
			varbitNumber("slayer_points", VarbitID.SLAYER_POINTS),
			branch("current_task",
				entry("monster", new CurrentSlayerMonsterNode()),
				entry("start", new TaskOriginalCountNode()),
				entry("master", new SlayerMasterNode()),
				entry("area", new SlayerAreaNode()),
				varpNumber("remaining", VarPlayerID.SLAYER_COUNT)

			),
			branch("tasks_completed",
				varbitNumber("basic", VarbitID.SLAYER_TASKS_COMPLETED),
				varbitNumber("wilderness", VarbitID.SLAYER_WILDERNESS_TASKS_COMPLETED),
				varpNumber("mortimer", VarPlayerID.SLAYER_MORTIMER_TASKS_COMPLETED)
			),
			branch("toggle_off",
				varbitFlag("fossil_wyverns", VarbitID.SLAYER_TOGGLEOFF_FOSSILWYVERNBLOCK),
				varbitFlag("longer_revenants", VarbitID.SLAYER_TOGGLEOFF_LONGERREVENANTS),
				varbitFlag("superior_mobs", VarbitID.SLAYER_TOGGLEOFF_SUPERIORMOBS)
			),
			branch("blocked",
				array("duradel",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_DURADEL_DIARY)
				),
				array("turael",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_TURAEL_DIARY)
				),
				array("mazchna",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MAZCHNA_DIARY)
				),
				array("vannaka",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_VANNAKA_DIARY)
				),
				array("chaeldar",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_CHAELDAR_DIARY)
				),
				array("konar",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KONAR_DIARY)
				),
				array("nieve",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_NIEVE_DIARY)
				),
				array("krystilia",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_2),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_3),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_4),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_5),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_6),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_KRYSTILIA_DIARY)
				),
				array("mortimer",
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MORTIMER_1),
	                new SlayerMonsterNode(VarbitID.SLAYER_BLOCKED_MORTIMER_2)
				)
			)
		);
	}

	private static class SlayerMonsterNode extends VarbitNode {
		public SlayerMonsterNode(int varbit) {
			super(varbit);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return Optional.of(GameDataWrapper.getSlayerMonsterName(GameDataWrapper.getVarbitValue(client, varbit)));
		}
	}

	private static class CurrentSlayerMonsterNode extends CompositeNode {
		final static int VARP_TARGET = VarPlayerID.SLAYER_TARGET;
		final static int VARB_BOSS_TARGET = VarbitID.SLAYER_TARGET_BOSSID;
		final static int SLAYER_TARGET_BOSS_ID = 98;

		public CurrentSlayerMonsterNode() {
			super(Set.of(VARB_BOSS_TARGET), Set.of(VARP_TARGET));
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			ChainInteger slayerMonsterID = GameDataWrapper.getVarpValue(client, VARP_TARGET);
			if (!slayerMonsterID.valueEquals(SLAYER_TARGET_BOSS_ID)) {
				return Optional.of(GameDataWrapper.getSlayerMonsterName(slayerMonsterID));
			} else {
				return Optional.of(GameDataWrapper.getSlayerBossMonsterName(GameDataWrapper.getVarbitValue(client, VARB_BOSS_TARGET)));
			}
		}
	}

	private static class TaskOriginalCountNode extends CompositeNode {
		final static int VARB_MODIFIER_ID = VarbitID.SLAYER_MODIFIER_ID;
		final static int VARB_MODIFIER_VALUE = VarbitID.SLAYER_MODIFIER_VALUE;
		final static int VARB_MODIFIER_NEGATIVE = VarbitID.SLAYER_MODIFIER_NEGATIVE;
		final static int VARP_COUNT_ORIGINAL = VarPlayerID.SLAYER_COUNT_ORIGINAL;

		public TaskOriginalCountNode() {
			super(Set.of(VARB_MODIFIER_ID, VARB_MODIFIER_NEGATIVE, VARB_MODIFIER_VALUE), Set.of(VARP_COUNT_ORIGINAL));
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			int original = client.getVarpValue(VARP_COUNT_ORIGINAL);
			if (client.getVarbitValue(VARB_MODIFIER_ID) == 2) { // Magic value
				int value = client.getVarbitValue(VARB_MODIFIER_VALUE);
				boolean negative = client.getVarbitValue(VARB_MODIFIER_NEGATIVE) == 1;
				if (negative) {
					original -= value;
				} else {
					original += value;
				}
			}
			return Optional.of(new JsonPrimitive(original));
		}
	}

	private static class SlayerMasterNode extends VarbitNode {
        // The game has no master ID -> name lookup, so these are hardcoded
        private static final Map<Integer, String> NAMES = Map.of(
                1, "turael",
                2, "mazchna",
                3, "vannaka",
                4, "chaeldar",
                5, "duradel",
                6, "nieve",
                7, "krystilia",
                8, "konar",
                9, "spria",
                10, "mortimer"
        );

        public SlayerMasterNode() {
                super(VarbitID.SLAYER_MASTER);
        }

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			String name = NAMES.get(client.getVarbitValue(varbit));
			return Optional.of(name == null ? JsonNull.INSTANCE : new JsonPrimitive(name));
		}
}

	private static class SlayerAreaNode extends VarpNode {
        public SlayerAreaNode() {
			super(VarPlayerID.SLAYER_AREA);
        }

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return Optional.of(
				GameDataWrapper.getVarpValue(client, varp)
					.findFirstTableRowFromValue(DBTableID.SlayerArea.ID, DBTableID.SlayerArea.COL_AREA_ID, 0)
					.getStringFromTableRow(DBTableID.SlayerArea.COL_AREA_NAME_IN_HELPER)
					.toJson()
			);
		}
}
}
