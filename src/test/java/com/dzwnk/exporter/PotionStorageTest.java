package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.junit.Test;

import com.dzwnk.exporter.datasets.Storage;
import com.dzwnk.exporter.tree.TreeBranch;
import com.google.gson.JsonElement;

import net.runelite.api.gameval.VarPlayerID;

public class PotionStorageTest extends PluginTestBase {
	private JsonElement savedPotions() {
		return at(saved("storage"), "potion_storage");
	}

	private int savedPrayerDoses() {
		return at(savedPotions(), "potion_doses", "prayer_potion").getAsInt();
	}

	@Test
	public void isNullUntilSeen() {
		TreeBranch tree = Storage.createTree();
		tree.update(game.client);
		assertTrue(at(tree.toJson(), "potion_storage").isJsonNull());
	}

	@Test
	public void readsPotionsThatArriveLater() {
		login();
		changeVarp(VarPlayerID.POTIONSTORE_VIALS, 5);
		changeVarp(VarPlayerID.POTIONSTORE_PRAYER_POTION, 40);
		changeVarp(VarPlayerID.POTIONSTORE_GUAMVIAL, 3);
		logout();
		assertEquals(5, at(savedPotions(), "vials").getAsInt());
		assertEquals(40, savedPrayerDoses());
		assertEquals(3, at(savedPotions(), "unfinished_potions", "guam_potion").getAsInt());
		assertEquals(0, at(savedPotions(), "potion_doses", "zamorak_mix").getAsInt());
	}

	@Test
	public void keepsSavedPotionsWhileEverythingIsZeroAtLogin() {
		game.varps.put(VarPlayerID.POTIONSTORE_PRAYER_POTION, 40);
		login();
		logout();
		game.varps.clear();
		login();
		logout();
		assertEquals(40, savedPrayerDoses());
	}

	@Test
	public void savesEmptyingItWhilePlaying() {
		game.varps.put(VarPlayerID.POTIONSTORE_PRAYER_POTION, 40);
		login();
		changeVarp(VarPlayerID.POTIONSTORE_PRAYER_POTION, 0);
		logout();
		assertEquals(0, savedPrayerDoses());
	}

	/** Fails when RuneLite adds a potion we don't export yet. */
	@Test
	public void everyPotionHasItsOwnKey() throws IllegalAccessException {
		TreeBranch tree = Storage.createTree();
		Set<String> found = new TreeSet<>();
		for (Field field : VarPlayerID.class.getFields()) {
			if (!field.getName().matches("POTIONSTORE_(?!BASE_|FAVOURITE_|VIALS).*")) {
				continue;
			}
			game.varps.clear();
			game.varps.put(field.getInt(null), 7);
			tree.update(game.client);
			Set<String> changed = new TreeSet<>();
			for (String group : new String[]{"potion_doses", "unfinished_potions"}) {
				for (Map.Entry<String, JsonElement> potion : at(tree.toJson(), "potion_storage", group).getAsJsonObject().entrySet()) {
					if (potion.getValue().getAsInt() == 7) {
						changed.add(potion.getKey());
					}
				}
			}
			assertEquals(field.getName() + " sets " + changed, 1, changed.size());
			assertTrue(field.getName() + " sets " + changed + " again", found.addAll(changed));
		}
		int listed = at(tree.toJson(), "potion_storage", "potion_doses").getAsJsonObject().size()
			+ at(tree.toJson(), "potion_storage", "unfinished_potions").getAsJsonObject().size();
		assertEquals(listed, found.size());
	}
}
