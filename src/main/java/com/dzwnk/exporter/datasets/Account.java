package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Map;
import java.util.Optional;

import com.dzwnk.exporter.tree.varbit.VarbitNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class Account extends Dataset {
	public Account() {
		super("account",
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
		public Optional<JsonElement> updateJson(Client client) {
			String name = NAMES.get(client.getVarbitValue(varbit));
			return Optional.of(name == null ? JsonNull.INSTANCE : new JsonPrimitive(name));
		}
	}
}