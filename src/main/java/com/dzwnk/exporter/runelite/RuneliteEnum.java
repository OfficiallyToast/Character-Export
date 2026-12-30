package com.dzwnk.exporter.runelite;

import net.runelite.api.Client;

public class RuneliteEnum {
	public static Integer getIntegerFromEnum(Client client, final int enumID, final int val) {
		int value = client.getEnum(enumID).getIntValue(val);
		return value;
	}
}
