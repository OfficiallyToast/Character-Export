package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import net.runelite.api.gameval.InventoryID;

public class Items extends Dataset {
	public Items() {
		super("items",
			liveContainer("inventory", InventoryID.INV),
			liveContainer("equipment", InventoryID.WORN),
			cachedContainer("bank", InventoryID.BANK),
			cachedContainer("seed_vault", InventoryID.SEED_VAULT),
			cachedContainer("looting_bag", InventoryID.LOOTING_BAG),
			// Shared with the whole group, so don't count these as the player's own
			cachedContainer("group_storage", InventoryID.INV_GROUP_TEMP)
		);
	}
}
