package com.dzwnk.exporter.runelite;

import net.runelite.api.Client;

public class RuneliteStruct {
	public static String getStringFromStruct(Client client, final int structID, final int paramID) {
		return client.getStructComposition(structID).getStringValue(paramID);
	}
}
