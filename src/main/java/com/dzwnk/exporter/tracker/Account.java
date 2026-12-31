package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Map;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.varbit.VarbitNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class Account {
	public static TreeBranch createTree() {
		return new TreeBranch(
			entry("account_type", new AccountTypeNode()),
			varpNumber("quest_points", VarPlayerID.QP)
		);
	}

	private static class AccountTypeNode extends VarbitNode {
		// Same numbering as the game's enum 859, which has no entry for 0
		private static final Map<Integer, String> NAMES = Map.of(
			0, "normal",
			1, "ironman",
			2, "ultimate_ironman",
			3, "hardcore_ironman",
			4, "group_ironman",
			5, "hardcore_group_ironman",
			6, "unranked_group_ironman"
		);

		public AccountTypeNode() {
			super(VarbitID.IRONMAN);
		}

		@Override
		public void onVarbitChange(Client client) {
			String name = NAMES.get(client.getVarbitValue(varbit));
			updateCache(name == null ? JsonNull.INSTANCE : new JsonPrimitive(name));
		}
	}
}