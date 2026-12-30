package com.dzwnk.exporter.runelite.chain;

import java.util.Optional;
import java.util.function.Function;

import com.dzwnk.exporter.runelite.RuneliteEnum;
import com.dzwnk.exporter.runelite.RuneliteStruct;
import com.dzwnk.exporter.runelite.RuneliteTable;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;

public class ChainInteger extends ChainObject<Integer> {
	public ChainInteger(final Client client, Integer i) {
		super(client, i);
	}

	public ChainInteger(final Client client, Optional<Integer> i) {
		super(client, i);
	}

	public ChainInteger filter(final Function<Integer, Boolean> predicate) {
		return new ChainInteger(client, obj.flatMap(val -> predicate.apply(val) ? Optional.of(val) : Optional.empty()));
	}

	public ChainInteger findFirstTableRowFromValue(final int tableID, final int col, final int tuple) {
		return new ChainInteger(client, obj.flatMap(val -> RuneliteTable.findFirstRowInTable(client, tableID, col, tuple, val)));
	}
	
	public ChainInteger getIntegerFromTableRow(final int fieldID) {
		return new ChainInteger(client, obj.flatMap(row -> RuneliteTable.getIntegerFromTableRow(client, fieldID, row)));
	}
	
	public ChainString getStringFromTableRow(final int fieldID) {
		return new ChainString(client, obj.flatMap(row -> RuneliteTable.getStringFromTableRow(client, fieldID, row)));
	}

	public ChainInteger getIntegerFromEnum(final int enumID) {
		return new ChainInteger(client, obj.map(val -> RuneliteEnum.getIntegerFromEnum(client, enumID, val)));
	}

	public ChainString getStringFromStructID(final int paramID) {
		return new ChainString(client, obj.map(structID -> RuneliteStruct.getStringFromStruct(client, structID, paramID)));
	}

	public ChainString getItemNameFromItemID() {
        return new ChainString(client, obj.map(itemID -> client.getItemDefinition(itemID).getName()));
	}
	
	public JsonElement toJson() {
		return obj.map(i -> (JsonElement) new JsonPrimitive(i))
			.orElse(JsonNull.INSTANCE);
	}
}
