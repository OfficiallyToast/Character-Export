package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.InventoryID;

public class Items {
	public static TreeBranch createTree() {
		return new TreeBranch(
			liveContainer("inventory", InventoryID.INV),
			liveContainer("equipment", InventoryID.WORN),
			observedContainer("bank", InventoryID.BANK),
			observedContainer("seed_vault", InventoryID.SEED_VAULT),
			observedContainer("looting_bag", InventoryID.LOOTING_BAG),
			// Shared with the whole group, so don't count these as the player's own
			observedContainer("group_storage", InventoryID.INV_GROUP_TEMP)
		);
	}
}
