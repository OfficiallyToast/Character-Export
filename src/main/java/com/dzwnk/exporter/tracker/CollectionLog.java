package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.ArrayList;
import java.util.List;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.collection.CollectionCountNode;
import com.dzwnk.exporter.tree.collection.CollectionPageNode;
import com.dzwnk.exporter.tree.collection.CollectionSyncTimeNode;

import net.runelite.api.Client;
import net.runelite.api.StructComposition;
import net.runelite.api.gameval.VarPlayerID;

/** Pages are read from the game's own data, so new ones appear after a game update. */
public class CollectionLog {
	// RuneLite has no names for these IDs. Each enum lists a tab's pages as struct IDs
	private static final int BOSSES_ENUM = 2103;
	private static final int RAIDS_ENUM = 2104;
	private static final int CLUES_ENUM = 2105;
	private static final int MINIGAMES_ENUM = 2106;
	private static final int OTHER_ENUM = 2107;
	private static final int PAGE_NAME_PARAM = 689;
	private static final int PAGE_ITEMS_PARAM = 690;

	/** Call on the client thread. */
	public static TreeBranch createTree(Client client) {
		return new TreeBranch(
			entry("obtained", new CollectionCountNode(VarPlayerID.COLLECTION_COUNT)),
			entry("total", new CollectionCountNode(VarPlayerID.COLLECTION_COUNT_MAX)),
			entry("synced_at", new CollectionSyncTimeNode()),
			tab(client, "bosses", BOSSES_ENUM),
			tab(client, "raids", RAIDS_ENUM),
			tab(client, "clues", CLUES_ENUM),
			tab(client, "minigames", MINIGAMES_ENUM),
			tab(client, "other", OTHER_ENUM)
		);
	}

	private static TreeEntry tab(Client client, String tag, int pagesEnum) {
		List<TreeEntry> pages = new ArrayList<>();
		for (int structId : client.getEnum(pagesEnum).getIntVals()) {
			StructComposition page = client.getStructComposition(structId);
			String key = JsonKey.fromName(page.getStringValue(PAGE_NAME_PARAM));
			pages.add(entry(key, new CollectionPageNode(client, page.getIntValue(PAGE_ITEMS_PARAM))));
		}
		return branch(tag, pages.toArray(new TreeEntry[0]));
	}
}
