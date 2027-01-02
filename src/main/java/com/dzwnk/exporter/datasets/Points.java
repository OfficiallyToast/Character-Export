package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class Points extends Dataset {
	public Points() {
		super("points",
			varbitNumber("tithe_farm", VarbitID.HOSIDIUS_TITHE_REWARDPOINTS),
			varpNumber("giants_foundry", VarPlayerID.GIANTS_FOUNDRY_REWARD_SHOP_POINTS),
			// Not in the old plugin
			varpNumber("nightmare_zone", VarPlayerID.NZONE_REWARDPOINTS),
			varpNumber("mixology_mox", VarPlayerID.MIXOLOGY_MOX_POINTS),
			varpNumber("mixology_aga", VarPlayerID.MIXOLOGY_AGA_POINTS),
			varpNumber("mixology_lye", VarPlayerID.MIXOLOGY_LYE_POINTS)
		);
	}
}
