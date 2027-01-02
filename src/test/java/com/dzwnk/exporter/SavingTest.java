package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.stream.Stream;

import org.junit.Test;

import net.runelite.api.GameState;
import net.runelite.api.WorldType;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.client.config.RuneScapeProfileType;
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

	/** Logs in with a file that already has these quest points. */
	private void loginWithSavedQuestPoints(int points) {
		loginWithQuestPoints(points);
		relog();
	}

	@Test
	public void savesEveryFiveMinutes() {
		assertEquals(Duration.ofMinutes(5), plugin.getConfig().exportFrequency().getInterval());
		loginWithSavedQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);

		setTimeSinceSave(Duration.ofMinutes(4));
		tickUntilSaveCheck();
		assertEquals(10, savedQuestPoints());

		setTimeSinceSave(Duration.ofMinutes(6));
		tickUntilSaveCheck();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void savesWhenTheCheckIsSlightlyEarly() {
		loginWithSavedQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		tick();
		setTimeSinceSave(Duration.ofMinutes(5).minusSeconds(10));
		tickUntilSaveCheck();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void savesOnLogout() throws IOException {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		logout();
		assertEquals(11, savedQuestPoints());
		try (Stream<Path> files = Files.list(path("account").getParent())) {
			assertTrue("Only finished files are left", files.allMatch(file ->
				Files.isRegularFile(file) && !file.getFileName().toString().startsWith(".")));
		}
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
		tick();
		changeGameState(GameState.LOGIN_SCREEN); // Doesn't wait for the file to be written
		game.containers.clear();
		login();
		changeContainer(InventoryID.INV, item(6, 1));
		logout();
		assertEquals(1, at(saved("items"), "bank", "items").getAsJsonObject().size());
	}

	@Test
	public void normalHopKeepsGoing() {
		loginWithSavedQuestPoints(10);
		startHop();
		changeVarp(VarPlayerID.QP, 11);
		finishHop();
		waitForFiles();
		assertEquals("Hopping doesn't save early", 10, savedQuestPoints());
		logout();
		assertEquals("Changes during the hop are caught up on", 11, savedQuestPoints());
	}

	@Test
	public void leaguesHaveTheirOwnFiles() {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		tick();
		startHop();
		game.worldTypes.add(WorldType.SEASONAL);
		changeVarp(VarPlayerID.QP, 998);
		finishHop();
		assertEquals(11, savedQuestPoints());

		changeVarp(VarPlayerID.QP, 999);
		logout();
		assertEquals(11, savedQuestPoints());
		// RuneLite decides the league's name, and changes it for each new league
		String league = RuneScapeProfileType.getCurrent(game.client).name().toLowerCase(Locale.ROOT);
		assertEquals(999, at(saved(league, "account"), "quest_points").getAsInt());
	}

	@Test
	public void hopToBetaWorldSavesOnlyTheNormalValues() {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		tick();
		startHop();
		game.worldTypes.add(WorldType.BETA_WORLD);
		changeVarp(VarPlayerID.QP, 999);
		finishHop();
		assertEquals(11, savedQuestPoints());

		changeVarp(VarPlayerID.QP, 998);
		ticks(5);
		logout();
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void ignoresLoginToBetaWorld() {
		game.worldTypes.add(WorldType.BETA_WORLD);
		game.varps.put(VarPlayerID.QP, 999);
		login();
		ticks(5);
		logout();
		assertFalse(Files.exists(folder().resolve("Alice")));
	}

	@Test
	public void retriesFailedWrite() throws IOException {
		loginWithSavedQuestPoints(10);
		// A folder with something in it can't be replaced by a file
		Files.delete(path("account"));
		Files.createDirectory(path("account"));
		Path blocker = Files.createFile(path("account").resolve("blocker"));

		changeVarp(VarPlayerID.QP, 11);
		setTimeSinceSave(Duration.ofMinutes(6));
		tickUntilSaveCheck();
		assertTrue(Files.isDirectory(path("account")));

		Files.delete(blocker);
		Files.delete(path("account"));
		setTimeSinceSave(Duration.ofMinutes(6));
		tickUntilSaveCheck();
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
		logout();
		assertEquals(10, savedQuestPoints());
	}

	@Test
	public void replacesBrokenFile() throws IOException {
		writeAccountFile("{oops");
		loginWithQuestPoints(10);
		logout();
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
		tick();
		ClientShutdown event = new ClientShutdown();
		plugin.onClientShutdown(event);
		assertEquals(1, event.getTasks().size()); // One task writes every file
		for (Future<?> task : event.getTasks()) {
			task.get();
		}
		assertEquals(11, savedQuestPoints());
	}

	@Test
	public void turningThePluginOffAndOnKeepsWorking() throws IOException {
		loginWithQuestPoints(10);
		changeVarp(VarPlayerID.QP, 11);
		tick();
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
