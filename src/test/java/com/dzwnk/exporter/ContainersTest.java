package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.nio.file.Files;

import org.junit.Test;

import com.google.gson.JsonElement;

import net.runelite.api.WorldType;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.gameval.ItemID;

public class ContainersTest extends PluginTestBase {
	/** The saved items as "id:quantity", such as "5:12 8:0". */
	private String savedItems(String container) {
		JsonElement items = at(saved("items"), container);
		if (items.isJsonObject()) {
			items = at(items, "items");
		}
		StringBuilder text = new StringBuilder();
		for (JsonElement item : items.getAsJsonArray()) {
			assertEquals("item" + at(item, "id"), at(item, "name").getAsString());
			text.append(at(item, "id")).append(':').append(at(item, "quantity")).append(' ');
		}
		return text.toString().trim();
	}

	private boolean isNull(String container) {
		return at(saved("items"), container).isJsonNull();
	}

	@Test
	public void readsInventoryAndEquipmentAtLogin() {
		game.containers.put(InventoryID.INV, container(item(5, 1), item(-1, 0), item(5, 1), item(FakeClient.noteOf(5), 10)));
		game.containers.put(InventoryID.WORN, container(item(6, 1)));
		login();
		assertEquals("Stacks and notes of one item are added up", "5:12", savedItems("inventory"));
		assertEquals("6:1", savedItems("equipment"));
	}

	/** The game doesn't send empty containers at login. */
	@Test
	public void missingInventoryAtLoginMeansEmpty() throws IOException {
		Files.createDirectories(path("items").getParent());
		Files.writeString(path("items"), "{\"version\": 2, \"exported_at\": \"x\", \"data\": {"
			+ "\"inventory\": [{\"id\": 5, \"name\": \"item5\", \"quantity\": 1}],"
			+ "\"bank\": {\"seen_at\": \"y\", \"items\": [{\"id\": 6, \"name\": \"item6\", \"quantity\": 9}]}}}");
		login();
		assertEquals("", savedItems("inventory"));
		assertEquals("", savedItems("equipment"));
		assertEquals("The bank just hasn't been opened yet", "6:9", savedItems("bank"));
		assertEquals("y", at(saved("items"), "bank", "seen_at").getAsString());
	}

	@Test
	public void inventoryCanBecomeEmpty() {
		game.containers.put(InventoryID.INV, container(item(5, 1)));
		login();
		changeContainer(InventoryID.INV);
		logout();
		assertEquals("", savedItems("inventory"));
	}

	@Test
	public void containersAreNullUntilOpened() {
		login();
		for (String container : new String[]{"bank", "seed_vault", "looting_bag", "group_storage"}) {
			assertTrue(container, isNull(container));
		}
	}

	@Test
	public void eachContainerHasItsOwnKey() {
		login();
		changeContainer(InventoryID.BANK, item(1, 1));
		changeContainer(InventoryID.SEED_VAULT, item(2, 2));
		changeContainer(InventoryID.LOOTING_BAG, item(3, 3));
		changeContainer(InventoryID.INV_GROUP_TEMP, item(4, 4));
		changeContainer(9999, item(5, 5)); // Not exported
		logout();
		assertEquals("1:1", savedItems("bank"));
		assertEquals("2:2", savedItems("seed_vault"));
		assertEquals("3:3", savedItems("looting_bag"));
		assertEquals("4:4", savedItems("group_storage"));
		assertEquals("", savedItems("inventory"));
	}

	@Test
	public void bankPlaceholdersAreZeroAndFillersAreSkipped() {
		login();
		changeContainer(InventoryID.BANK,
			item(7, Integer.MAX_VALUE), item(FakeClient.noteOf(7), 5),
			item(FakeClient.placeholderOf(8), 1),
			item(9, 3), item(FakeClient.placeholderOf(9), 1),
			item(ItemID.BANK_FILLER, 1), item(-1, 0));
		logout();
		assertEquals("7:2147483652 8:0 9:3", savedItems("bank"));
	}

	@Test
	public void openedContainersAreKeptUntilOpenedAgain() {
		login();
		changeContainer(InventoryID.BANK, item(5, 1), item(6, 1));
		relog();
		String before = saved("items").get("bank").toString();
		changeContainer(InventoryID.INV, item(7, 1));
		logout();
		assertEquals("7:1", savedItems("inventory"));
		assertEquals("Same items and seen_at", before, saved("items").get("bank").toString());

		login();
		changeContainer(InventoryID.BANK, item(8, 1));
		logout();
		assertEquals("8:1", savedItems("bank"));
	}

	@Test
	public void emptiedContainerIsSavedAsEmpty() {
		login();
		changeContainer(InventoryID.LOOTING_BAG, item(5, 2));
		changeContainer(InventoryID.LOOTING_BAG);
		logout();
		assertEquals("", savedItems("looting_bag"));
		assertTrue(at(saved("items"), "looting_bag").getAsJsonObject().has("seen_at"));
	}

	@Test
	public void ignoresBankOnSpecialWorld() {
		login();
		changeContainer(InventoryID.BANK, item(5, 1));
		startHop();
		game.worldTypes.add(WorldType.SEASONAL);
		changeContainer(InventoryID.BANK, item(5, 99));
		finishHop();
		changeContainer(InventoryID.BANK, item(5, 98));
		ticks(2);
		logout();
		assertEquals("5:1", savedItems("bank"));
	}

	@Test
	public void bankIsNotSharedBetweenAccounts() {
		login();
		changeContainer(InventoryID.BANK, item(5, 1));
		logout();
		game.playerName = "Bob";
		login();
		assertTrue(isNull("bank"));
	}
}
