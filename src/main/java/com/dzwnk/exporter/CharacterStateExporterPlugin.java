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

import com.dzwnk.exporter.tracker.Account;
import com.dzwnk.exporter.tracker.Bosses;
import com.dzwnk.exporter.tracker.Farming;
import com.dzwnk.exporter.tracker.PlayerOwnedHouse;
import com.dzwnk.exporter.tracker.Points;
import com.dzwnk.exporter.tracker.Slayer;
import com.dzwnk.exporter.tracker.Storage;
import com.dzwnk.exporter.tracker.Unlocks;
import com.google.inject.Inject;
import com.google.inject.Provides;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Optional;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.Player;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.VarbitChanged;
import net.runelite.client.RuneLite;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ClientShutdown;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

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

	ArrayList<Dataset> datasets = new ArrayList<>();
	Optional<String> lastPlayer = Optional.empty();

	@Getter
	@Inject
	Client client;

	@Getter
	@Inject
	private CharacterStateExporterConfig config;

	@Provides
	CharacterStateExporterConfig provideConfig(ConfigManager configManager) {
		return configManager.getConfig(CharacterStateExporterConfig.class);
	}

	public Path getBasePath() {
		return RuneLite.RUNELITE_DIR.toPath().resolve("character-exporter");
	}

	private void saveDatasets() {
		lastPlayer.ifPresent(player -> {
			datasets.forEach(dataset -> {
				dataset.save();
			});
		});
	}

	private void lazySaveDatasets() {
		lastPlayer.ifPresent(player -> {
			datasets.forEach(dataset -> {
				dataset.lazySave();
			});
		});
	}

	private void loadDatasets() {
		lastPlayer.ifPresent(player -> {
			datasets.forEach(dataset -> {
				dataset.load();
			});
		});
	}

	/** Builds new datasets each time, so nothing carries over from another account. */
	private void onLogin(final String playerName) {
		lastPlayer = Optional.of(playerName);
		datasets.clear();
		datasets.add(new Dataset("account", this, Account.createTree()));
		datasets.add(new Dataset("bosses", this, Bosses.createTree()));
		datasets.add(new Dataset("farming", this, Farming.createTree()));
		datasets.add(new Dataset("player_owned_house", this, PlayerOwnedHouse.createTree()));
		datasets.add(new Dataset("points", this, Points.createTree()));
		datasets.add(new Dataset("slayer", this, Slayer.createTree()));
		datasets.add(new Dataset("storage", this, Storage.createTree()));
		datasets.add(new Dataset("unlocks", this, Unlocks.createTree()));
		loadDatasets();
		datasets.forEach(dataset -> dataset.update()); // Live values replace the loaded ones
	}

	private void onLogout() {
		saveDatasets();
		lastPlayer = Optional.empty();
	}

	@Subscribe
	public void onVarbitChanged(VarbitChanged event) {
		int varbit = event.getVarbitId();
		if (varbit == -1) {
			int varp = event.getVarpId();
			datasets.forEach(dataset -> dataset.onVarpChanged(varp));
		} else {
			datasets.forEach(dataset -> dataset.onVarbitChanged(varbit));
		}
	}

	@Subscribe
	public void onGameTick(GameTick event) {
		if (lastPlayer.isEmpty()) {
			Player player = client.getLocalPlayer();
			if (player == null || player.getName() == null) {
				return; // Not ready yet, try again next tick
			}
			onLogin(player.getName());
		}
		lazySaveDatasets();
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event) {
		switch (event.getGameState()) {
			case CONNECTION_LOST:
			case LOGIN_SCREEN:
				onLogout();
				break;
			default:
				break;
		}
	}

	@Override
	protected void shutDown() {
		onLogout();
	}

	@Subscribe
	public void onClientShutdown(ClientShutdown event) {
		saveDatasets();
	}
}
