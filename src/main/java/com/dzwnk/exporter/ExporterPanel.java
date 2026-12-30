package com.dzwnk.exporter;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JLabel;

import com.dzwnk.exporter.export.Exporter;

import net.runelite.client.ui.PluginPanel;

public class ExporterPanel extends PluginPanel {
	private final Exporter exporter;
	private final JLabel status = new JLabel(" ");

	public ExporterPanel(final Exporter exporter) {
		this.exporter = exporter;
		setLayout(new BorderLayout(0, 8));

		JButton saveNow = new JButton("Save now");
		saveNow.setToolTipText("Save any changes now instead of waiting for the next export");
		saveNow.addActionListener(event -> saveNow());

		add(saveNow, BorderLayout.NORTH);
		add(status, BorderLayout.CENTER);
	}

	private void saveNow() {
		int files = exporter.saveChanges().size();
		if (files == 0) {
			status.setText("No changes to save");
		} else {
			status.setText("Saving " + files + (files == 1 ? " file" : " files"));
		}
	}
}
