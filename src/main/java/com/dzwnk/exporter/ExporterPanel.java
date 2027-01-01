package com.dzwnk.exporter;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

import net.runelite.client.ui.PluginPanel;

/** Lists the player's datasets in the sidebar. */
class ExporterPanel extends PluginPanel {
	private static final String LOGGED_OUT_KEY = "logged_out";
	private static final String LOGGED_IN_KEY = "logged_in";
	private final CardLayout loginLayout = new CardLayout();

	ExporterPanel() {
		setLayout(new BorderLayout());
		final JPanel loginData = new JPanel(loginLayout);
		add(new JLabel("Character Exporter"), BorderLayout.NORTH);
		add(loginData, BorderLayout.CENTER);
		loginLayout.addLayoutComponent(createLoggedOutPanel(), LOGGED_OUT_KEY);
		loginLayout.addLayoutComponent(createLoggedInPanel(), LOGGED_IN_KEY);
	}

	private final JPanel createLoggedOutPanel() {
		final JPanel loggedOutPanel = new JPanel();
		loggedOutPanel.setLayout(new BorderLayout());
		loggedOutPanel.add(new JLabel("Login to begin exporting"), BorderLayout.CENTER);
		return loggedOutPanel;
	}

	private final JPanel createLoggedInPanel() {
		final JPanel loggedInPanel = new JPanel();
		final GridLayout loggedInLayout = new GridLayout();
		loggedInPanel.setLayout(loggedInLayout);
		return loggedInPanel;
	}

	void onLogout() {
		loginLayout.show(this, LOGGED_OUT_KEY);
	}

	void onLogin(String playerName) {
		loginLayout.show(this, LOGGED_IN_KEY);
	}
}
