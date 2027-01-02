package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.dzwnk.exporter.datasets.Storage;
import com.google.gson.JsonElement;

import net.runelite.api.gameval.VarbitID;

/** Storage other than potions, which have their own test. */
public class StorageTest extends PluginTestBase {
	private JsonElement readWateringCan(int value) {
		game.varbits.put(VarbitID.FARMING_TOOLS_WATERINGCAN, value);
		return at(readOnce(new Storage()), "tool_leprechaun", "watering_can");
	}

	private JsonElement readBottomlessBucket(int value) {
		game.varbits.put(VarbitID.FARMING_TOOLS_BOTTOMLESS_BUCKET_TYPE, value);
		return at(readOnce(new Storage()), "tool_leprechaun", "bottomless_bucket_type");
	}

	/** The game counts an empty can as 1, so each number of doses is one higher. */
	@Test
	public void namesTheWateringCan() {
		assertTrue("No can", readWateringCan(0).isJsonNull());
		for (int doses = 0; doses <= 8; doses++) {
			assertEquals("Watering can(" + doses + ")", readWateringCan(doses + 1).getAsString());
		}
		assertEquals("Gricoller's can", readWateringCan(10).getAsString());
	}

	@Test
	public void namesTheCompostInTheBottomlessBucket() {
		assertTrue("No bucket", readBottomlessBucket(0).isJsonNull());
		assertEquals("Empty", readBottomlessBucket(1).getAsString());
		assertEquals("Compost", readBottomlessBucket(2).getAsString());
		assertEquals("Supercompost", readBottomlessBucket(3).getAsString());
		assertEquals("Ultracompost", readBottomlessBucket(4).getAsString());
	}
}
