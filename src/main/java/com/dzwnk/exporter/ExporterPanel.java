package com.dzwnk.exporter;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import org.apache.commons.text.WordUtils;

import net.runelite.client.ui.PluginPanel;

/** Shows who is being exported in the sidebar. */
class ExporterPanel extends PluginPanel {
	private static final String LOGGED_OUT_KEY = "logged_out";
	private static final String LOGGED_IN_KEY = "logged_in";
	private final CardLayout loginLayout = new CardLayout();
	private final JPanel loginData = new JPanel(loginLayout);
	private final JLabel playerNameLabel = new JLabel();
	private final JLabel worldTypeLabel = new JLabel();

	ExporterPanel() {
		setLayout(new BorderLayout());
		add(new JLabel("Character Exporter"), BorderLayout.NORTH);
		add(loginData, BorderLayout.CENTER);
		loginData.add(createLoggedOutPanel(), LOGGED_OUT_KEY);
		loginData.add(createLoggedInPanel(), LOGGED_IN_KEY);
	}

	private final JPanel createLoggedOutPanel() {
		final JPanel loggedOutPanel = new JPanel();
		loggedOutPanel.setLayout(new BorderLayout());
		loggedOutPanel.add(new JLabel("Login to begin exporting"), BorderLayout.CENTER);
		return loggedOutPanel;
	}

	private final JPanel createLoggedInPanel() {
		final JPanel loggedInPanel = new JPanel();
		final GridLayout loggedInLayout = new GridLayout(0, 1); // One label per row
		loggedInPanel.setLayout(loggedInLayout);
		loggedInPanel.add(playerNameLabel);
		loggedInPanel.add(worldTypeLabel);
		return loggedInPanel;
	}

	void onLogout() {
		SwingUtilities.invokeLater(() -> loginLayout.show(loginData, LOGGED_OUT_KEY));
	}

	void onLogin(String playerName, String worldType) {
		SwingUtilities.invokeLater(() -> {
			playerNameLabel.setText(playerName);
			// Such as "Demonic Pacts League" for demonic_pacts_league
			worldTypeLabel.setText(WordUtils.capitalize(worldType.replace('_', ' ')));
			loginLayout.show(loginData, LOGGED_IN_KEY);
		});
	}
}
