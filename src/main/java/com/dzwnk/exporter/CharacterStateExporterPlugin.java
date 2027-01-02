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

import com.dzwnk.exporter.tree.ChangeEvent.ContainerChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.QuestChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.ScriptPreFiredEvent;
import com.dzwnk.exporter.tree.ChangeEvent.SkillChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.VarbitChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.VarpChangeEvent;
import com.dzwnk.exporter.tree.ChangeEvent.WidgetChangeEvent;
import com.dzwnk.exporter.tree.script.ScriptPreFiredNode;
import com.google.gson.Gson;
import com.google.inject.Inject;
import com.google.inject.Provides;

import java.io.IOException;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.apache.commons.lang3.tuple.Pair;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Player;
import net.runelite.api.ScriptEvent;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.ItemContainerChanged;
import net.runelite.api.events.ScriptPreFired;
import net.runelite.api.events.StatChanged;
import net.runelite.api.events.VarbitChanged;
import net.runelite.api.events.WidgetLoaded;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.config.RuneScapeProfileType;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ClientShutdown;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.Filepath;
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

	// Injected fields
	@Getter
	@Inject
	private Client client;

	@Getter
	@Inject
	private CharacterStateExporterConfig config;

	@Getter
	@Inject
	private Gson gson;

	@Inject
	private ClientToolbar clientToolbar;

	// Dataset tracking
	Optional<Datasets> datasets = Optional.empty();
	long tickNumber = 0;

	// UI Classes

	private NavigationButton sidebarButton;
	private ExporterPanel panel;

	@Provides
	CharacterStateExporterConfig provideConfig(ConfigManager configManager) {
		return configManager.getConfig(CharacterStateExporterConfig.class);
	}

	@Subscribe
	public synchronized void onVarbitChanged(VarbitChanged event) {
		datasets.ifPresent(datasets -> {
			int varbit = event.getVarbitId();
			int varp = event.getVarpId();
			if (varbit != -1) {
				datasets.onChange(new VarbitChangeEvent(varbit));
			} else {
				if (varp == VarPlayerID.QP) {
					datasets.onChange(new QuestChangeEvent());
				}
				datasets.onChange(new VarpChangeEvent(varp));
			}
		});
	}
	
	@Subscribe
	public synchronized void onItemContainerChanged(ItemContainerChanged event) {
		datasets.ifPresent(datasets -> {
			datasets.onChange(new ContainerChangeEvent(event.getContainerId()));
		});
	}

	@Subscribe
	public synchronized void onStatChanged(StatChanged event) {
		datasets.ifPresent(datasets -> {
			datasets.onChange(new SkillChangeEvent(event.getSkill()));
		});
	}

	@Subscribe
	public synchronized void onWidgetLoaded(WidgetLoaded event) {
		datasets.ifPresent(datasets -> {
			datasets.onChange(new WidgetChangeEvent(event.getGroupId()));
		});
	}

	@Subscribe
	public synchronized void onScriptPreFired(ScriptPreFired event) {
		datasets.ifPresent(datasets -> {
			if (ScriptPreFiredNode.anySubscribedTo(event.getScriptId())) {
				ScriptEvent scriptEvent = event.getScriptEvent();
				if (scriptEvent != null) {
					datasets.onChange(new ScriptPreFiredEvent(event.getScriptId(), scriptEvent.getArguments()));
				}
			}
		});
	}

	private CompletableFuture<Void> clearDatasets() {
		CompletableFuture<Void> future = datasets.map(datasets -> datasets.forceSaveAllDatasets()).orElse(CompletableFuture.completedFuture(null));
		tickNumber = 0;
		datasets = Optional.empty();
		panel.onLogout();
		return future;
	}

	@Subscribe
	public synchronized void onGameStateChanged(GameStateChanged event) {
		switch (event.getGameState()) {
			case CONNECTION_LOST:
			case LOGIN_SCREEN:
				clearDatasets();
				break;
			case LOGGED_IN:
				getWorldType().ifPresentOrElse(s->{}, () -> clearDatasets());
				break;
			case HOPPING:
				// If we successfully hop to another world, onGameTick will handle changing datasets if needed
			default:
				break;
		}
	}

	private void resetDatasets(String playerName, String worldType) {
		clearDatasets();
		// Create new Datasets with current player name and world type
		datasets = Optional.of(new Datasets(this, playerName, worldType));
		panel.onLogin(playerName);
	}

	@Subscribe
	public synchronized void onGameTick(GameTick event) {
		// If logged in and on a valid world type
		getNameAndWorldType().ifPresent(pair -> {
			String name = pair.getLeft();
			String worldType = pair.getRight();
			boolean matchingDatasets = datasets.map(datasets->datasets.matches(name, worldType)).orElse(false);
			if (!matchingDatasets) {
				// World type or player name has changed since we last resetDatasets, reset again now
				resetDatasets(name, worldType);
			}
			datasets.ifPresent(datasets -> datasets.tick(getClient(), tickNumber++));
		});
	}

	private Optional<String> getPlayerName() {
		Player player = getClient().getLocalPlayer();
		// Make sure player exists
		if (player == null) {
			return Optional.empty();
		}
		GameState state = getClient().getGameState();
		// Make sure not hopping or logged out
		if (state != GameState.LOGGED_IN) {
			return Optional.empty();
		}
		String playerName = player.getName();
		if (playerName == null) {
			// Can happen during loading sometimes
			return Optional.empty();
		}
		return Optional.of(player.getName());
	}

	// Only returns a filled Optional if it is a world type we are exporting
	private Optional<String> getWorldType() {
		RuneScapeProfileType profileType = RuneScapeProfileType.getCurrent(getClient());
		switch (profileType) {
			case STANDARD:
				return Optional.of("standard");
			case DEADMAN:
				return Optional.of("deadman");
			case DEADMAN_REBORN:
				return Optional.of("deadman_reborn");
			case GRID_MASTER:
				return Optional.of("grid_master");
			case DEMONIC_PACTS_LEAGUE:
				return Optional.of("demonic_pacts_league");
			case RAGING_ECHOES_LEAGUE:
				return Optional.of("raging_echoes_league");
			case SHATTERED_RELICS_LEAGUE:
				return Optional.of("shattered_relics_league");
			case TRAILBLAZER_LEAGUE:
				return Optional.of("trailblazer_league");
			case TRAILBLAZER_RELOADED_LEAGUE:
				return Optional.of("trailblazer_reloaded_league");
			default: // Default is ignored, we have to implement that ourselves
			case BETA:
			case QUEST_SPEEDRUNNING:
			case PVP_ARENA:
				return Optional.empty();
		}
	}

	private Optional<Pair<String, String>> getNameAndWorldType() {
		return getPlayerName().flatMap(name -> getWorldType().map(key -> Pair.of(name, key)));
	}

	public Filepath getBaseDirectory() throws IOException {
		return getPluginDirectory();
	}

	@Override
	protected void startUp() {
		panel = new ExporterPanel();
		addSidebarButton();
	}

	void addSidebarButton() {
		sidebarButton = NavigationButton.builder()
			.tooltip("Character Export")
			.icon(ImageUtil.loadImageResource(CharacterStateExporterPlugin.class, "sidebar_icon.png"))
			.priority(10)
			.panel(panel)
			.build();
		clientToolbar.addNavigation(sidebarButton);
	}

	void removeSidebarButton() {
		clientToolbar.removeNavigation(sidebarButton);
	}

	// Shutdown runs on other threads, so this and the event handlers are synchronized
	@Override
	protected synchronized void shutDown() {
		clearDatasets();
		removeSidebarButton();
	}

	@Subscribe
	public synchronized void onClientShutdown(ClientShutdown event) {
		datasets.ifPresent(datasets -> event.waitFor(clearDatasets()));
	}
}
