package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.Duration;
import java.util.concurrent.Future;
import java.util.stream.Stream;

import org.junit.Test;

import net.runelite.api.GameState;
import net.runelite.api.WorldType;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.client.events.ClientShutdown;

/** When files are written, and what must never be. Uses quest points in account.json as an example value. */
public class SavingTest extends PluginTestBase {
	private int savedQuestPoints() {
		return at(saved("account"), "quest_points").getAsInt();
	}

	private void loginWithQuestPoints(int points) {
		game.varps.put(VarPlayerID.QP, points);
		login();
	}

	@Test
	public void savesRightAfterLogin() throws IOException {
		loginWithQuestPoints(10);
		assertEquals(10, savedQuestPoints());
		try (Stream<Path> files = Files.list(folder().resolve("Alice"))) {
			assertTrue("Only finished files are left", files.allMatch(file -> file.toString().endsWith(".json")));
		}
	}

	@Test
	public void savesEveryFiveMinutes() {
		assertEquals(Duration.ofMinutes(5), plugin.getConfig().exportFrequency().getInterval());
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);

		setMinutesSinceSave("account", 4);
		tick();
		waitForFiles();
		assertEquals(10, savedQuestPoints());

		setMinutesSinceSave("account", 6);
		tick();
		waitForFiles();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void savesOnLogout() {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		logout();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void doesNotRewriteUnchangedFiles() throws IOException {
		loginWithQuestPoints(10);
		logout();
		FileTime longAgo = FileTime.fromMillis(1_000_000_000_000L);
		Files.setLastModifiedTime(path("account"), longAgo);
		login();
		logout();
		assertEquals(longAgo, Files.getLastModifiedTime(path("account")));
	}

	@Test
	public void keepsAccountsSeparate() {
		loginWithQuestPoints(10);
		logout();
		game.playerName = "Iron Bob";
		loginWithQuestPoints(50);
		logout();
		assertEquals(50, savedQuestPoints());
		game.playerName = "Alice";
		assertEquals(10, savedQuestPoints());
	}

	@Test
	public void quickRelogLoadsTheLastSave() {
		login();
		changeContainer(InventoryID.BANK, item(5, 1));
		changeGameState(GameState.LOGIN_SCREEN); // Doesn't wait for the file to be written
		login();
		changeContainer(InventoryID.INV, item(6, 1));
		logout();
		assertEquals(1, at(saved("items"), "bank", "items").getAsJsonArray().size());
	}

	@Test
	public void normalHopKeepsGoing() {
		loginWithQuestPoints(10);
		startHop();
		changeVarp(VarPlayerID.QP, 11);
		finishHop();
		assertEquals("Hopping doesn't save early", 10, savedQuestPoints());
		logout();
		assertEquals("Changes during the hop are caught up on", 11, savedQuestPoints());
	}

	@Test
	public void hopToSpecialWorldSavesOnlyTheNormalValues() {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		startHop();
		game.worldTypes.add(WorldType.SEASONAL);
		changeVarp(VarPlayerID.QP, 999);
		finishHop();
		assertEquals(11, savedQuestPoints());

		changeVarp(VarPlayerID.QP, 998);
		ticks(5);
		logout();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void ignoresLoginToSpecialWorld() {
		game.worldTypes.add(WorldType.SEASONAL);
		game.gameState = GameState.LOGGED_IN;
		game.varps.put(VarPlayerID.QP, 999);
		ticks(5);
		logout();
		assertFalse(Files.exists(path("account")));
	}

	@Test
	public void retriesFailedWrite() throws IOException {
		loginWithQuestPoints(10);
		// A folder with something in it can't be replaced by a file
		Files.delete(path("account"));
		Files.createDirectory(path("account"));
		Path blocker = Files.createFile(path("account").resolve("blocker"));

		changeVarp(VarPlayerID.QP, 11);
		setMinutesSinceSave("account", 6);
		tick();
		waitForFiles();
		assertFalse(dataset("account").getLastWrite().join());

		Files.delete(blocker);
		Files.delete(path("account"));
		logout();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void leavesUnreadableFileAlone() throws IOException {
		Files.createDirectories(path("account")); // A folder can't be read as a file
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		logout();
		assertTrue(Files.isDirectory(path("account")));
	}

	@Test
	public void replacesOldFormat() throws IOException {
		writeAccountFile("{\"exported_at\": \"x\", \"data\": {\"quest_points\": 3}}");
		loginWithQuestPoints(10);
		assertEquals(10, savedQuestPoints());
	}

	@Test
	public void replacesBrokenFile() throws IOException {
		writeAccountFile("{oops");
		loginWithQuestPoints(10);
		assertEquals(10, savedQuestPoints());
	}

	private void writeAccountFile(String text) throws IOException {
		Files.createDirectories(path("account").getParent());
		Files.writeString(path("account"), text);
	}

	@Test
	public void clientShutdownWaitsForEveryFile() throws Exception {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		ClientShutdown event = new ClientShutdown();
		plugin.onClientShutdown(event);
		assertEquals(plugin.datasets.size(), event.getTasks().size());
		for (Future<?> task : event.getTasks()) {
			task.get();
		}
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void turningThePluginOffAndOnKeepsWorking() throws IOException {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		plugin.shutDown();
		waitForFiles();
		assertEquals(11, savedQuestPoints());

		plugin.startUp();
		login();
		changeVarp(VarPlayerID.QP, 12);
		logout();
		assertEquals(12, savedQuestPoints());
	}
}
