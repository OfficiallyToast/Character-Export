package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Arrays;
import java.util.Locale;

import com.dzwnk.exporter.tree.TreeEntry;

import net.runelite.api.Quest;

public class Quests extends Dataset {
	/** Every quest and miniquest RuneLite knows, so new ones appear when RuneLite adds them. */
	public Quests() {
		super("quests",
			Arrays.stream(Quest.values())
				.map(quest -> quest(quest.name().toLowerCase(Locale.ROOT), quest))
				.toArray(TreeEntry[]::new)
		);
	}
}
