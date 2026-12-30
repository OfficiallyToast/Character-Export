package com.dzwnk.exporter.runelite;

import java.util.List;
import java.util.Optional;

import net.runelite.api.Client;

public class RuneliteTable {
	public static Optional<Integer> findFirstRowInTable(Client client, final int tableID, final int col, final int tuple, int val) {
		List<Integer> row = client.getDBRowsByValue(tableID, col, tuple, val);
		return row.size() > 0 ? Optional.of(row.get(0)) : Optional.empty();
	}
	
	public static Optional<Integer> getIntegerFromTableRow(Client client, final int fieldID, Integer row) {
		Object[] obj = client.getDBTableField(row, fieldID, 0);
		return (obj.length > 0 && obj[0] instanceof Integer) ? Optional.of((Integer) obj[0]) : Optional.empty();
	}
	
	public static Optional<String> getStringFromTableRow(Client client, final int fieldID, Integer row) {
		Object[] obj = client.getDBTableField(row, fieldID, 0);
		return (obj.length > 0 && obj[0] instanceof String) ? Optional.of((String) obj[0]) : Optional.empty();
	}
}
