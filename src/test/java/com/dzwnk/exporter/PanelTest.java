package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import org.junit.Test;

import net.runelite.api.WorldType;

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
		List<String> loggedOut = List.of("Character Exporter", "Login to begin exporting");
		assertEquals(loggedOut, shownTexts());
		login();
		assertEquals(List.of("Character Exporter", "Alice", "Standard"), shownTexts());
		logout();
		assertEquals(loggedOut, shownTexts());
	}

	@Test
	public void worldTypeChangesAfterHop() throws Exception {
		login();
		startHop();
		game.worldTypes.add(WorldType.DEADMAN);
		finishHop();
		assertEquals(List.of("Character Exporter", "Alice", "Deadman"), shownTexts());
	}
}
