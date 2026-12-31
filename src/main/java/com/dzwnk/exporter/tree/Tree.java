package com.dzwnk.exporter.tree;

import com.dzwnk.exporter.tree.container.LiveContainerNode;
import com.dzwnk.exporter.tree.container.ObservedContainerNode;
import com.dzwnk.exporter.tree.quest.QuestNode;
import com.dzwnk.exporter.tree.skill.SkillNode;
import com.dzwnk.exporter.tree.varbit.VarbitAtLeastNode;
import com.dzwnk.exporter.tree.varbit.VarbitFlagNode;
import com.dzwnk.exporter.tree.varbit.VarbitNumberNode;
import com.dzwnk.exporter.tree.varp.VarpBitNode;
import com.dzwnk.exporter.tree.varp.VarpFlagNode;
import com.dzwnk.exporter.tree.varp.VarpNumberNode;

import net.runelite.api.Quest;
import net.runelite.api.Skill;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;

public class Tree {
	public static TreeEntry entry(final String tag, final TreeElement element) {
		return new TreeEntry(tag, element);
	}

	public static TreeEntry branch(final String tag, final TreeEntry... entries) {
		return entry(tag, new TreeBranch(entries));
	}

	public static TreeEntry varbitFlag(final String tag, final @Varbit int varbit) {
		return entry(tag, new VarbitFlagNode(varbit));
	}

	public static TreeEntry varbitNumber(final String tag, final @Varbit int varbit) {
		return entry(tag, new VarbitNumberNode(varbit));
	}

	public static TreeEntry varbitAtLeast(final String tag, final @Varbit int varbit, final int required) {
		return entry(tag, new VarbitAtLeastNode(varbit, required));
	}

	public static TreeEntry varpBit(final String tag, final @Varp int varp, final int bit) {
		return entry(tag, new VarpBitNode(varp, bit));
	}

	public static TreeEntry varpFlag(final String tag, final @Varp int varp) {
		return entry(tag, new VarpFlagNode(varp));
	}

	public static TreeEntry varpNumber(final String tag, final @Varp int varp) {
		return entry(tag, new VarpNumberNode(varp));
	}

	public static TreeEntry liveContainer(final String tag, final int containerId) {
		return entry(tag, new LiveContainerNode(containerId));
	}

	public static TreeEntry observedContainer(final String tag, final int containerId) {
		return entry(tag, new ObservedContainerNode(containerId));
	}

	public static TreeEntry skill(final String tag, final Skill skill) {
		return entry(tag, new SkillNode(skill));
	}

	public static TreeEntry quest(final String tag, final Quest quest) {
		return entry(tag, new QuestNode(quest));
	}

	public static TreeEntry array(final String tag, final TreeElement... elements) {
		return entry(tag, new TreeArray(elements));
	}
}
