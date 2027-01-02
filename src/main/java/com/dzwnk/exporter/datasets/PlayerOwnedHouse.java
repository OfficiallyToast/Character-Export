package com.dzwnk.exporter.datasets;

import com.dzwnk.exporter.tree.varbit.VarbitNode;
import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.gameval.VarbitID;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Optional;

import com.dzwnk.exporter.runelite.GameDataWrapper;

public final class PlayerOwnedHouse extends Dataset {
	public PlayerOwnedHouse() {
		super("player_owned_house",
			array("nexus_teleports",
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_1),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_2),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_3),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_4),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_5),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_6),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_7),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_8),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_9),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_10),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_11),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_12),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_13),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_14),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_15),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_16),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_17),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_18),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_19),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_20),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_21),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_22),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_23),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_24),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_25),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_26),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_27),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_28),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_29),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_30),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_31),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_32),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_33),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_34),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_35),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_36),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_37),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_38),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_39),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_40),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_41),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_42),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_43),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_44),
				new NexusTeleLookup(VarbitID.POH_NEXUS_TELE_45)
			)
		);
	}

	private static class NexusTeleLookup extends VarbitNode {
		private final static int ENUM_ID = 1377;
		private final static int PARAM_ID = 660;

		public NexusTeleLookup(int varbit) {
			super(varbit);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return Optional.of(
				GameDataWrapper.getVarbitValue(client, varbit)
					.getIntegerFromEnum(ENUM_ID)
					.filter(val -> val > 0)
					.getStringFromStructID(PARAM_ID)
					.toJson()
			);
		}

	}
}
