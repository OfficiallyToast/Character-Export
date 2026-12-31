package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeElement;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.varbit.VarbitFlagNode;

import net.runelite.api.annotations.Varbit;

class DiaryTier {
	static TreeEntry tier(final String tag, final @Varbit int complete, final @Varbit int count, final TreeEntry... tasks) {
		return tier(tag, new VarbitFlagNode(complete), count, tasks);
	}

	static TreeEntry tier(final String tag, final TreeElement complete, final @Varbit int count, final TreeEntry... tasks) {
		return branch(tag,
			entry("complete", complete),
			varbitNumber("tasks_done", count),
			branch("tasks", tasks)
		);
	}
}
