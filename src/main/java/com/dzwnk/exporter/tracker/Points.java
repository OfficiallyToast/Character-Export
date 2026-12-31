package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class Points {
	public static TreeBranch createTree() {
		return new TreeBranch(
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
