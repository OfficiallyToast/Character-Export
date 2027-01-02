package com.dzwnk.exporter;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Optional;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.apache.commons.text.WordUtils;

import net.runelite.api.gameval.VarbitID;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.PluginPanel;

/** Shows who is being exported in the sidebar. */
class ExporterPanel extends PluginPanel {
	private static final Color PARCHMENT = new Color(251, 210, 148);
	private static final String LOGGED_OUT_KEY = "logged_out";
	private static final String LOGGED_IN_KEY = "logged_in";
	private static final String EXPORT_TEXT = "Export All";
	private static final int RESULT_SHOWN_MS = 2000;
	private final CharacterStateExporterPlugin plugin;
	private final CardLayout loginLayout = new CardLayout();
	private final JPanel loginData = new JPanel(loginLayout);
	private final JButton exportButton = new JButton(EXPORT_TEXT);
	private final Timer exportTextTimer = new Timer(RESULT_SHOWN_MS, event -> exportButton.setText(EXPORT_TEXT));
	private final JLabel playerNameLabel = createLabel("", FontManager.getRunescapeBoldFont(), Color.WHITE);
	private final JLabel worldTypeLabel = createLabel("", FontManager.getRunescapeSmallFont(), ColorScheme.LIGHT_GRAY_COLOR);
	private final LinkedHashMap<LastSeen, LastSeenRow> lastSeenRows = new LinkedHashMap<>();

	ExporterPanel(CharacterStateExporterPlugin plugin) {
		super(false); // Fills the sidebar's height instead of scrolling, so text can be centered in it
		this.plugin = plugin;
		setBorder(new EmptyBorder(BORDER_OFFSET, BORDER_OFFSET, BORDER_OFFSET, BORDER_OFFSET));
		setBackground(ColorScheme.DARK_GRAY_COLOR);
		setLayout(new BorderLayout());
		add(createHeading(), BorderLayout.NORTH);
		add(loginData, BorderLayout.CENTER);
		loginData.add(createLoggedOutPanel(), LOGGED_OUT_KEY);
		loginData.add(createLoggedInPanel(), LOGGED_IN_KEY);
	}

	private static JLabel createLabel(String text, Font font, Color color) {
		final JLabel label = new JLabel(text, JLabel.CENTER);
		label.setFont(font);
		label.setForeground(color);
		return label;
	}

	private static JLabel createHeading() {
		final JLabel heading = createLabel("CHARACTER EXPORT", FontManager.getRunescapeBoldFont(), PARCHMENT);
		heading.setBorder(new EmptyBorder(0, 0, 8, 0)); // Gap below
		return heading;
	}

	private final JPanel createLoggedOutPanel() {
		final JPanel loggedOutPanel = new JPanel();
		loggedOutPanel.setLayout(new BorderLayout());
		loggedOutPanel.add(
			createLabel("Login to begin exporting", FontManager.getRunescapeFont(), ColorScheme.LIGHT_GRAY_COLOR),
			BorderLayout.CENTER);
		return loggedOutPanel;
	}

	private final JPanel createLoggedInPanel() {
		final JPanel labels = new JPanel(new GridLayout(0, 1)); // One label per row
		labels.add(playerNameLabel);
		labels.add(worldTypeLabel);
		final JPanel loggedInPanel = new JPanel(new BorderLayout());
		final JPanel content = new JPanel(new BorderLayout(0, 10)); // Gaps around the button
		content.add(labels, BorderLayout.NORTH);
		content.add(createExportButton(), BorderLayout.CENTER);
		JPanel lastSeenBox = new JPanel(); // One thing per row
		lastSeenBox.setLayout(new BoxLayout(lastSeenBox, BoxLayout.Y_AXIS));
		for (LastSeen lastSeen : LastSeen.values()) {
			LastSeenRow lastSeenRow = new LastSeenRow(lastSeen);
			lastSeenRows.put(lastSeen, lastSeenRow);
			lastSeenBox.add(lastSeenRow);
		}
		lastSeenBox.setBorder(new LineBorder(ColorScheme.MEDIUM_GRAY_COLOR));
		content.add(lastSeenBox, BorderLayout.SOUTH);
		loggedInPanel.add(content, BorderLayout.NORTH); // Stays at the top
		return loggedInPanel;
	}

	private JButton createExportButton() {
		exportTextTimer.setRepeats(false);
		exportButton.setFont(FontManager.getRunescapeBoldFont());
		exportButton.setFocusPainted(false);
		exportButton.setToolTipText("Saves everything seen so far. Open your bank or collection log first to update them.");
		exportButton.addActionListener(event -> plugin.getDatasets().ifPresent(datasets -> datasets.forceSaveAllDatasets().thenAccept(exported -> {
			SwingUtilities.invokeLater(() -> {
				String newButtonText = exported.entrySet()
					.stream()
					.filter(entry -> !entry.getValue())
					.map(entry -> "Failed to export, check the log")
					.findFirst()
					.orElse("Done!");
				exportButton.setText(newButtonText);
				exportTextTimer.restart();
			});
		})));
		return exportButton;
	}

	void onLogout() {
		SwingUtilities.invokeLater(() -> loginLayout.show(loginData, LOGGED_OUT_KEY));
	}

	void onLogin(String playerName, String worldType) {
		boolean isGroupIron = plugin.getClient().getVarbitValue(VarbitID.IRONMAN) >= 4;
		SwingUtilities.invokeLater(() -> {
			playerNameLabel.setText(playerName);
			// Such as "Demonic Pacts League" for demonic_pacts_league
			worldTypeLabel.setText(WordUtils.capitalize(worldType.replace('_', ' ')));
			loginLayout.show(loginData, LOGGED_IN_KEY);
			lastSeenRows.get(LastSeen.GROUP_STORAGE).setVisible(isGroupIron);
		});
	}

	private static final int PANEL_UPDATE_TICKS = 5;

	void onGameTick() {
		if (plugin.getClient().getTickCount() % PANEL_UPDATE_TICKS == 0) {
			onUpdate();
		}
	}

	void onUpdate() {
		plugin.getDatasets().ifPresent(datasets -> {
			datasets.getLastSeen().entrySet().forEach(entry -> {
				SwingUtilities.invokeLater(() -> {
					lastSeenRows.get(entry.getKey()).updateLastSeen(entry.getValue());
				});
			});
		});
	}

	static class LastSeenRow extends JPanel {
		private JLabel statusLabel;

		public LastSeenRow(LastSeen lastSeen) {
			super(new BorderLayout());
			setBackground(ColorScheme.DARKER_GRAY_COLOR);
			setBorder(new EmptyBorder(4, 10, 4, 10));
			statusLabel = createLabel("Not opened yet", FontManager.getRunescapeSmallFont(), ColorScheme.BRAND_ORANGE);
			add(createLabel(lastSeen.getName(), FontManager.getRunescapeFont(), Color.WHITE), BorderLayout.WEST);
			add(statusLabel, BorderLayout.EAST);
		}

		public void updateLastSeen(Optional<Instant> lastSeen) {
			lastSeen.ifPresentOrElse(seen -> {
				statusLabel.setText(describeAge(seen));
				statusLabel.setForeground(ColorScheme.LIGHT_GRAY_COLOR);
			}, () -> {
				statusLabel.setText("Not opened yet");
				statusLabel.setForeground(ColorScheme.BRAND_ORANGE);
			});
		}

		static String describeAge(Instant time) {
			final Duration age = Duration.between(time, Instant.now());
			if (age.toMinutes() < 1) {
				return "Just now";
			}
			if (age.toHours() < 1) {
				return age.toMinutes() + " min ago";
			}
			if (age.toDays() < 1) {
				return age.toHours() + (age.toHours() == 1 ? " hour ago" : " hours ago");
			}
			return age.toDays() + (age.toDays() == 1 ? " day ago" : " days ago");
		}
	}
}
