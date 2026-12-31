package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.Skill;

public class Skills {
	public static TreeBranch createTree() {
		return new TreeBranch(
			skill("attack", Skill.ATTACK),
			skill("strength", Skill.STRENGTH),
			skill("defence", Skill.DEFENCE),
			skill("hitpoints", Skill.HITPOINTS),
			skill("ranged", Skill.RANGED),
			skill("prayer", Skill.PRAYER),
			skill("magic", Skill.MAGIC),
			skill("cooking", Skill.COOKING),
			skill("woodcutting", Skill.WOODCUTTING),
			skill("fletching", Skill.FLETCHING),
			skill("fishing", Skill.FISHING),
			skill("firemaking", Skill.FIREMAKING),
			skill("crafting", Skill.CRAFTING),
			skill("smithing", Skill.SMITHING),
			skill("mining", Skill.MINING),
			skill("herblore", Skill.HERBLORE),
			skill("agility", Skill.AGILITY),
			skill("thieving", Skill.THIEVING),
			skill("slayer", Skill.SLAYER),
			skill("farming", Skill.FARMING),
			skill("runecraft", Skill.RUNECRAFT),
			skill("hunter", Skill.HUNTER),
			skill("construction", Skill.CONSTRUCTION),
			skill("sailing", Skill.SAILING)
		);
	}
}
