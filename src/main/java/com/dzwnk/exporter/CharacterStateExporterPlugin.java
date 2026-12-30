/*
 * Copyright (c) 2026, DZWNK
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */
package com.dzwnk.exporter;

import com.dzwnk.exporter.export.Exporter;
import com.dzwnk.exporter.export.SnapshotWriter;
import com.dzwnk.exporter.export.TreeDataset;
import com.dzwnk.exporter.tracker.Account;
import com.dzwnk.exporter.tracker.Bosses;
import com.dzwnk.exporter.tracker.Farming;
import com.dzwnk.exporter.tracker.PlayerOwnedHouse;
import com.dzwnk.exporter.tracker.Points;
import com.dzwnk.exporter.tracker.Slayer;
import com.dzwnk.exporter.tracker.Storage;
import com.dzwnk.exporter.tracker.Unlocks;
import com.google.gson.Gson;
import com.google.inject.Provides;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Player;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.VarbitChanged;
import net.runelite.client.RuneLite;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.config.RuneScapeProfileType;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ClientShutdown;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.ImageUtil;

@Slf4j
@PluginDescriptor(
    name = "Character Export",
    internalName = "character-export",
    description = "Exports character data to local JSON files for external tools.",
    tags = {"export", "data", "bank", "potion", "quests", "stats", "seed", "inventory", "equipment", "diary", "combat", "collection", "log"}
)
public class CharacterStateExporterPlugin extends Plugin
{
    static final String PLUGIN_VERSION = "1.0.0";

	@Inject
	private Client client;
	@Inject
	private Gson gson;
	@Inject
	private CharacterStateExporterConfig config;
	@Inject
	private ClientToolbar clientToolbar;

	private SnapshotWriter writer;
	private Exporter exporter;
	private NavigationButton navButton;
	private boolean inSession;

	@Provides
	CharacterStateExporterConfig provideConfig(ConfigManager configManager) {
		return configManager.getConfig(CharacterStateExporterConfig.class);
	}

	@Override
	protected void startUp() {
		writer = new SnapshotWriter(gson);
		exporter = new Exporter(List.of(
			new TreeDataset("account", Account.TREE),
			new TreeDataset("bosses", Bosses.TREE),
			new TreeDataset("farming", Farming.TREE),
			new TreeDataset("player_owned_house", PlayerOwnedHouse.TREE),
			new TreeDataset("points", Points.TREE),
			new TreeDataset("slayer", Slayer.TREE),
			new TreeDataset("storage", Storage.TREE),
			new TreeDataset("unlocks", Unlocks.TREE)
		), writer, RuneLite.RUNELITE_DIR.toPath().resolve("character-exporter"));
		inSession = false;

		navButton = NavigationButton.builder()
			.tooltip("Character Export")
			.icon(ImageUtil.loadImageResource(CharacterStateExporterPlugin.class, "sidebar_icon.png"))
			.priority(10)
			.panel(new ExporterPanel(exporter))
			.build();
		clientToolbar.addNavigation(navButton);
	}

	@Override
	protected void shutDown() {
		clientToolbar.removeNavigation(navButton);
		exporter.saveChanges();
		writer.close();
	}

	@Subscribe
	public void onVarbitChanged(VarbitChanged event) {
		exporter.onVarbitChanged(event);
	}

	@Subscribe
	public void onGameTick(GameTick event) {
		if (client.getGameState() != GameState.LOGGED_IN) {
			return;
		}
		if (!inSession) {
			startSession();
			return; // Start reading on the next tick
		}
		exporter.onTick(client, config.exportFrequency().getInterval(), Instant.now());
	}

	private static String toFolderName(final String playerName) {
		return playerName.trim().replaceAll("[^A-Za-z0-9 _-]", "_");
	}

	private void startSession() {
		Player player = client.getLocalPlayer();
		boolean standardWorld = RuneScapeProfileType.getCurrent(client) == RuneScapeProfileType.STANDARD;
		if (player != null && player.getName() != null && standardWorld) {
			exporter.startSession(toFolderName(player.getName()), Instant.now());
			inSession = true;
		}
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event) {
		switch (event.getGameState()) {
			case LOGIN_SCREEN:
			case HOPPING:
			case CONNECTION_LOST:
				exporter.saveChanges();
				inSession = false;
				break;
			default:
				break;
		}
	}

	@Subscribe
	public void onClientShutdown(ClientShutdown event) {
		for (Future<?> write : exporter.saveChanges()) {
			event.waitFor(write);
		}
	}
}
