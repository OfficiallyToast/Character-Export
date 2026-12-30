package com.dzwnk.exporter.tracker;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.VarDecoder;

import net.runelite.api.gameval.VarbitID;

import com.dzwnk.exporter.tree.Tree;

public class PlayerOwnedHouse extends TreeBranch {
	private static final VarDecoder NEXUS_TELE_DECODER = VarDecoder.fromStructEnum(1377, 660);

	PlayerOwnedHouse() {
		super(
			Tree.array("nexus_teleports", 
				Tree.varbit(VarbitID.POH_NEXUS_TELE_1, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_2, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_3, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_4, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_5, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_6, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_7, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_8, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_9, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_10, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_11, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_12, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_13, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_14, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_15, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_16, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_17, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_18, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_19, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_20, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_21, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_22, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_23, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_24, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_25, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_26, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_27, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_28, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_29, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_30, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_31, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_32, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_33, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_34, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_35, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_36, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_37, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_38, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_39, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_40, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_41, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_42, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_43, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_44, NEXUS_TELE_DECODER),
				Tree.varbit(VarbitID.POH_NEXUS_TELE_45, NEXUS_TELE_DECODER)
			)
		);
	}
}
