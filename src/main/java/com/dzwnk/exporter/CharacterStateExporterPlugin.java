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

import com.dzwnk.exporter.export.SnapshotStore;
import com.dzwnk.exporter.tracker.Account;
import com.dzwnk.exporter.tracker.Bosses;
import com.dzwnk.exporter.tracker.CollectionLog;
import com.dzwnk.exporter.tracker.CombatAchievements;
import com.dzwnk.exporter.tracker.Diaries;
import com.dzwnk.exporter.tracker.Farming;
import com.dzwnk.exporter.tracker.Items;
import com.dzwnk.exporter.tracker.PlayerOwnedHouse;
import com.dzwnk.exporter.tracker.Points;
import com.dzwnk.exporter.tracker.Quests;
import com.dzwnk.exporter.tracker.Skills;
import com.dzwnk.exporter.tracker.Slayer;
import com.dzwnk.exporter.tracker.Storage;
import com.dzwnk.exporter.tracker.Unlocks;
import com.google.gson.Gson;
import com.google.inject.Inject;
import com.google.inject.Provides;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.swing.SwingUtilities;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Player;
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
	private static final int TICKS_PER_MINUTE = 100;

	ArrayList<Dataset> datasets = new ArrayList<>();
	Optional<String> lastPlayer = Optional.empty();
	/** True from the start of a hop until the new world's first tick. Values are ignored, as it may be a special world. */
	private boolean hopping = false;
	private int ticksSinceMinute = 0;
	private SnapshotStore store;
	private CollectionLogReader collectionLogReader;
	/** Holds one folder per player. */
	@Getter
	private Filepath basePath;

	ExporterPanel panel;
	private NavigationButton sidebarButton;

	@Inject
	private Gson gson;

	@Inject
	private ClientToolbar clientToolbar;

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

	/** Builds new datasets each time, so nothing carries over from another account. */
	private void onLogin(final String playerName) {
		lastPlayer = Optional.of(playerName);
		ticksSinceMinute = 0;
		datasets.clear();
		datasets.add(new Dataset("account", playerName, this, store, Account.createTree()));
		datasets.add(new Dataset("bosses", playerName, this, store, Bosses.createTree()));
		datasets.add(new Dataset("collection_log", playerName, this, store, CollectionLog.createTree(client)));
		datasets.add(new Dataset("combat_achievements", playerName, this, store, CombatAchievements.createTree(client)));
		datasets.add(new Dataset("diaries", playerName, this, store, Diaries.createTree()));
		datasets.add(new Dataset("farming", playerName, this, store, Farming.createTree()));
		datasets.add(new Dataset("items", playerName, this, store, Items.createTree()));
		datasets.add(new Dataset("player_owned_house", playerName, this, store, PlayerOwnedHouse.createTree()));
		datasets.add(new Dataset("points", playerName, this, store, Points.createTree()));
		datasets.add(new Dataset("quests", playerName, this, store, Quests.createTree()));
		datasets.add(new Dataset("skills", playerName, this, store, Skills.createTree()));
		datasets.add(new Dataset("slayer", playerName, this, store, Slayer.createTree()));
		datasets.add(new Dataset("storage", playerName, this, store, Storage.createTree()));
		datasets.add(new Dataset("unlocks", playerName, this, store, Unlocks.createTree()));
		datasets.forEach(dataset -> dataset.load());
		SwingUtilities.invokeLater(() -> panel.onLogin(playerName));
	}

	private void onLogout() {
		saveDatasets();
		lastPlayer = Optional.empty();
		hopping = false;
		collectionLogReader.reset();
	}

	/** False for Leagues, Deadman, beta and other worlds with separate progress. */
	private boolean isStandardWorld() {
		return RuneScapeProfileType.getCurrent(client) == RuneScapeProfileType.STANDARD;
	}

	@Subscribe
	public synchronized void onVarbitChanged(VarbitChanged event) {
		if (lastPlayer.isEmpty() || hopping) {
			return;
		}
		int varbit = event.getVarbitId();
		if (varbit == -1) {
			int varp = event.getVarpId();
			if (varp == VarPlayerID.QP) {
				ticksSinceMinute = TICKS_PER_MINUTE; // A quest was finished, so run onMinute on the next tick
			}
			datasets.forEach(dataset -> dataset.onVarpChanged(varp));
		} else {
			datasets.forEach(dataset -> dataset.onVarbitChanged(varbit));
		}
	}

	@Subscribe
	public synchronized void onItemContainerChanged(ItemContainerChanged event) {
		if (lastPlayer.isEmpty() || hopping || event.getItemContainer() == null) {
			return;
		}
		datasets.forEach(dataset -> dataset.onContainerChanged(event.getContainerId(), event.getItemContainer()));
	}

	@Subscribe
	public synchronized void onStatChanged(StatChanged event) {
		if (lastPlayer.isEmpty() || hopping) {
			return;
		}
		datasets.forEach(dataset -> dataset.onStatChanged(event.getSkill()));
	}

	@Subscribe
	public synchronized void onWidgetLoaded(WidgetLoaded event) {
		if (lastPlayer.isEmpty() || hopping) {
			return;
		}
		collectionLogReader.onWidgetLoaded(event.getGroupId());
	}

	@Subscribe
	public synchronized void onScriptPreFired(ScriptPreFired event) {
		if (lastPlayer.isEmpty() || hopping) {
			return;
		}
		collectionLogReader.onScriptPreFired(event);
	}

	@Subscribe
	public synchronized void onGameTick(GameTick event) {
		if (client.getGameState() != GameState.LOGGED_IN) {
			return;
		}
		if (hopping) {
			finishHop();
		}
		if (lastPlayer.isEmpty()) {
			Player player = client.getLocalPlayer();
			if (player == null || player.getName() == null || !isStandardWorld()) {
				return; // Not ready yet or a special world, check again next tick
			}
			onLogin(player.getName());
		}
		datasets.forEach(dataset -> dataset.finishLoading());
		if (++ticksSinceMinute >= TICKS_PER_MINUTE) {
			ticksSinceMinute = 0;
			datasets.forEach(dataset -> dataset.onMinute());
		}
		collectionLogReader.onGameTick();
		if (collectionLogReader.hasItems()) {
			boolean complete = collectionLogReader.isComplete();
			Map<Integer, Integer> items = collectionLogReader.takeItems();
			datasets.forEach(dataset -> dataset.onCollectionItems(items, complete));
		}
		lazySaveDatasets();
	}

	private void finishHop() {
		if (isStandardWorld()) {
			hopping = false;
			datasets.forEach(dataset -> dataset.update()); // Catch up on events ignored during the hop
		} else {
			onLogout(); // Saves the values from before the hop
		}
	}

	@Subscribe
	public synchronized void onGameStateChanged(GameStateChanged event) {
		switch (event.getGameState()) {
			case HOPPING:
				hopping = lastPlayer.isPresent();
				collectionLogReader.reset();
				break;
			case CONNECTION_LOST:
			case LOGIN_SCREEN:
				onLogout();
				break;
			default:
				break;
		}
	}

	@Override
	protected void startUp() throws IOException {
		basePath = getPluginDirectory();
		store = new SnapshotStore(gson);
		collectionLogReader = new CollectionLogReader(client);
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
		removeSidebarButton();
		onLogout();
		store.close();
	}

	@Subscribe
	public synchronized void onClientShutdown(ClientShutdown event) {
		saveDatasets();
		datasets.forEach(dataset -> event.waitFor(dataset.getLastWrite()));
	}
}
