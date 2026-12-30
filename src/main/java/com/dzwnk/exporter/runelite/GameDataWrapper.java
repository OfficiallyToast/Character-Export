package com.dzwnk.exporter.runelite;


import com.dzwnk.exporter.runelite.chain.ChainInteger;
import com.google.gson.JsonElement;

import net.runelite.api.Client;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.annotations.Varp;
import net.runelite.api.gameval.DBTableID;

public class GameDataWrapper {
	public static ChainInteger getVarbitValue(Client client, final @Varbit int varbit) {
		return new ChainInteger(client, client.getVarbitValue(varbit));
	}

	public static ChainInteger getVarpValue(Client client, final @Varp int varp) {
		return new ChainInteger(client, client.getVarpValue(varp));
	}

	public static JsonElement getSlayerMonsterName(final ChainInteger taskID) {
		return taskID.findFirstTableRowFromValue(DBTableID.SlayerTask.ID, DBTableID.SlayerTask.COL_ID, 0)
			.getStringFromTableRow(DBTableID.SlayerTask.COL_NAME_LOWERCASE)
			.toJson();
	}

	public static JsonElement getSlayerBossMonsterName(final ChainInteger bossTaskID) {
		return bossTaskID.findFirstTableRowFromValue(DBTableID.SlayerTaskSublist.ID, DBTableID.SlayerTaskSublist.COL_TASK_SUBTABLE_ID, 0)
			.getIntegerFromTableRow(DBTableID.SlayerTaskSublist.COL_TASK)
			.getStringFromTableRow(DBTableID.SlayerTask.COL_NAME_LOWERCASE)
			.toJson();
	}
}
