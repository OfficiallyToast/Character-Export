package com.dzwnk.exporter.datasets.diary;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeElement;
import com.dzwnk.exporter.tree.TreeEntry;

import net.runelite.api.annotations.Varbit;

class DiaryTier extends TreeBranch {
	public DiaryTier(final TreeElement completeElement, final @Varbit int count, final TreeEntry... tasks) {
		super(
			entry("complete", completeElement),
			varbitNumber("tasks_done", count),
			branch("tasks", tasks)
		);
	}

	public DiaryTier(final @Varbit int complete, final @Varbit int count, final TreeEntry... tasks) {
		super(
			varbitNumber("complete", complete),
			varbitNumber("tasks_done", count),
			branch("tasks", tasks)
		);
	}

	static TreeEntry tier(final String tag, final @Varbit int complete, final @Varbit int count, final TreeEntry... tasks) {
		return entry(tag, new DiaryTier(complete, count, tasks));
	}

	static TreeEntry tier(final String tag, final TreeElement complete, final @Varbit int count, final TreeEntry... tasks) {
		return entry(tag, new DiaryTier(complete, count, tasks));
	}
}
