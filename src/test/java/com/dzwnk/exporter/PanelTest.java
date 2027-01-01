package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import org.junit.Test;

/** The list of datasets in the sidebar. */
public class PanelTest extends PluginTestBase {
	private List<String> shownTexts() throws Exception {
		List<String> texts = new ArrayList<>();
		SwingUtilities.invokeAndWait(() -> addTexts(plugin.panel, texts)); // Also waits for earlier updates
		return texts;
	}

	private static void addTexts(Container container, List<String> texts) {
		for (Component child : container.getComponents()) {
			if (child instanceof JLabel) {
				texts.add(((JLabel) child).getText());
			} else if (child instanceof Container) {
				addTexts((Container) child, texts);
			}
		}
	}

	@Test
	public void listsTheDatasetsAfterLogin() throws Exception {
		assertEquals(List.of("Character Export", "Log in to see your data"), shownTexts());
		login();
		List<String> expected = List.of("Character Export", "Alice",
			"Account", "Bosses", "Collection log", "Combat achievements", "Diaries", "Farming", "Items",
			"Player owned house", "Points", "Quests", "Skills", "Slayer", "Storage", "Unlocks");
		assertEquals(expected, shownTexts());
		logout();
		assertEquals("Stays after logout", expected, shownTexts());
	}

	@Test
	public void showsTheNewPlayerAfterSwitching() throws Exception {
		login();
		logout();
		game.playerName = "Iron Bob";
		login();
		List<String> texts = shownTexts();
		assertEquals("Iron Bob", texts.get(1));
		assertEquals(2 + plugin.datasets.size(), texts.size());
	}
}
