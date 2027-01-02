package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Component;
import java.awt.Container;
import java.nio.file.Files;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import org.junit.Test;

import net.runelite.api.WorldType;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** The sidebar panel. */
public class PanelTest extends PluginTestBase {
	private List<String> shownTexts() throws Exception {
		List<String> texts = new ArrayList<>();
		Container panel = (Container) getField(CharacterStateExporterPlugin.class, plugin, "panel");
		SwingUtilities.invokeAndWait(() -> addTexts(panel, texts)); // Also waits for earlier updates
		return texts;
	}

	private static void addTexts(Container container, List<String> texts) {
		for (Component child : container.getComponents()) {
			if (!child.isVisible()) {
				continue;
			}
			if (child instanceof JLabel) {
				texts.add(((JLabel) child).getText());
			} else if (child instanceof Container) {
				addTexts((Container) child, texts);
			}
		}
	}

	@Test
	public void asksToLogInOnlyWhileLoggedOut() throws Exception {
		List<String> loggedOut = List.of("CHARACTER EXPORT", "Login to begin exporting");
		assertEquals(loggedOut, shownTexts());
		login();
		assertEquals(List.of("CHARACTER EXPORT", "Alice", "Standard"), shownTexts().subList(0, 3));
		logout();
		assertEquals(loggedOut, shownTexts());
	}

	@Test
	public void worldTypeChangesAfterHop() throws Exception {
		login();
		startHop();
		game.worldTypes.add(WorldType.DEADMAN);
		finishHop();
		assertEquals(List.of("CHARACTER EXPORT", "Alice", "Deadman"), shownTexts().subList(0, 3));
	}

	private String clickExport() throws Exception {
		Object panel = getField(CharacterStateExporterPlugin.class, plugin, "panel");
		JButton button = (JButton) getField(ExporterPanel.class, panel, "exportButton");
		SwingUtilities.invokeAndWait(button::doClick);
		waitForFiles();
		SwingUtilities.invokeAndWait(() -> {}); // Waits for the button's text to change
		return button.getText();
	}

	@Test
	public void exportButtonSavesStraightAway() throws Exception {
		game.varps.put(VarPlayerID.QP, 10);
		login();
		assertEquals("Done!", clickExport());
		assertEquals(10, at(saved("account"), "quest_points").getAsInt());

		changeVarp(VarPlayerID.QP, 11);
		tick();
		assertEquals("Done!", clickExport());
		assertEquals(11, at(saved("account"), "quest_points").getAsInt());
	}

	@Test
	public void exportButtonSaysWhenAFileFails() throws Exception {
		login();
		// A folder with something in it can't be replaced by a file
		Files.createDirectories(path("account").resolve("blocker"));
		assertEquals("Failed to export, check the log", clickExport());
		assertTrue("The other files are still saved", Files.isRegularFile(path("quests")));
	}

	/** The rows below the button, such as "Bank: Just now". */
	private List<String> shownRows() throws Exception {
		ticks(5); // The rows aren't updated every tick
		List<String> texts = shownTexts();
		List<String> rows = new ArrayList<>();
		for (int i = 3; i < texts.size(); i += 2) {
			rows.add(texts.get(i) + ": " + texts.get(i + 1));
		}
		return rows;
	}

	@Test
	public void showsWhatStillNeedsOpening() throws Exception {
		login();
		assertEquals(List.of("Bank: Not opened yet", "Collection Log: Not opened yet", "Seed Vault: Not opened yet",
			"Looting Bag: Not opened yet"), shownRows());

		changeContainer(InventoryID.BANK, item(5, 1));
		game.collectionLogOpen = true;
		assertEquals(List.of("Bank: Just now", "Collection Log: Just now", "Seed Vault: Not opened yet",
			"Looting Bag: Not opened yet"), shownRows());

		game.collectionLogOpen = false;
		relog();
		assertEquals("Loaded from the files", "Bank: Just now", shownRows().get(0));
	}

	@Test
	public void showsGroupStorageOnlyForGroupIronmen() throws Exception {
		game.varbits.put(VarbitID.IRONMAN, 1);
		login();
		assertEquals(4, shownRows().size());
		logout();

		// Group, hardcore group and unranked group
		for (int accountType : new int[] {4, 5, 6}) {
			game.varbits.put(VarbitID.IRONMAN, accountType);
			login();
			assertEquals("Group Storage: Not opened yet", shownRows().get(4));
			logout();
		}
	}

	@Test
	public void hidesGroupStorageAfterSwitchingToANormalAccount() throws Exception {
		game.varbits.put(VarbitID.IRONMAN, 4);
		login();
		changeContainer(InventoryID.INV_GROUP_TEMP, item(5, 1));
		assertEquals("Group Storage: Just now", shownRows().get(4));
		logout();

		game.varbits.put(VarbitID.IRONMAN, 0);
		login();
		assertEquals(4, shownRows().size());
	}

	@Test
	public void describesAges() {
		Instant now = Instant.now();
		assertEquals("Just now", ExporterPanel.LastSeenRow.describeAge(now.minusSeconds(50)));
		assertEquals("5 min ago", ExporterPanel.LastSeenRow.describeAge(now.minusSeconds(5 * 60 + 10)));
		assertEquals("1 hour ago", ExporterPanel.LastSeenRow.describeAge(now.minusSeconds(61 * 60)));
		assertEquals("23 hours ago", ExporterPanel.LastSeenRow.describeAge(now.minusSeconds(23 * 60 * 60 + 10)));
		assertEquals("2 days ago", ExporterPanel.LastSeenRow.describeAge(now.minusSeconds(49 * 60 * 60)));
	}
}
