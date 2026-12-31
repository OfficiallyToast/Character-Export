package com.dzwnk.exporter.tree.collection;

import com.dzwnk.exporter.tree.varp.VarpNumberNode;

import net.runelite.api.Client;
import net.runelite.api.annotations.Varp;
import net.runelite.api.gameval.VarPlayerID;

/** One of the game's collection log counts. They only arrive once the log is opened, so the saved value is kept until then. */
public class CollectionCountNode extends VarpNumberNode {
	public CollectionCountNode(final @Varp int varp) {
		super(varp);
	}

	@Override
	public void update(Client client) {
		if (client.getVarpValue(VarPlayerID.COLLECTION_COUNT_MAX) != 0) {
			super.update(client);
		}
	}

	/** The total can arrive after this count, so check again when it does. */
	@Override
	public void onVarpChange(Client client, int varp) {
		if (varp == this.varp || varp == VarPlayerID.COLLECTION_COUNT_MAX)
			update(client);
	}
}
