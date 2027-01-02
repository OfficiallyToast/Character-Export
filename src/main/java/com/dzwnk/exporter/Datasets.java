package com.dzwnk.exporter;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.NoSuchFileException;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.dzwnk.exporter.datasets.Account;
import com.dzwnk.exporter.datasets.Bosses;
import com.dzwnk.exporter.datasets.CollectionLog;
import com.dzwnk.exporter.datasets.CombatAchievements;
import com.dzwnk.exporter.datasets.Dataset;
import com.dzwnk.exporter.datasets.Diaries;
import com.dzwnk.exporter.datasets.Farming;
import com.dzwnk.exporter.datasets.Items;
import com.dzwnk.exporter.datasets.PlayerOwnedHouse;
import com.dzwnk.exporter.datasets.Points;
import com.dzwnk.exporter.datasets.Quests;
import com.dzwnk.exporter.datasets.Skills;
import com.dzwnk.exporter.datasets.Slayer;
import com.dzwnk.exporter.datasets.Storage;
import com.dzwnk.exporter.datasets.Unlocks;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.client.util.Filepath;

@Slf4j
public class Datasets {
	private static final ExecutorService executor = Executors.newSingleThreadExecutor(
		new ThreadFactoryBuilder()
			.setNameFormat("character-export-files")
			.setDaemon(true)
			.build()
	);
	private static final int VERSION = 2;
	private static final Duration TIME_CHECK_LEEWAY = Duration.ofSeconds(30);
	private CharacterStateExporterPlugin plugin;
	private ArrayList<Dataset> datasets = new ArrayList<>();
	private String playerName;
	private String worldType;
	private Gson gson;
	private CompletableFuture<Void> loadedJsons;
	private volatile Instant lastSaved = Instant.now();
	
	public Datasets(CharacterStateExporterPlugin plugin, String playerName, String worldType) {
		this.plugin = plugin;
		this.playerName = playerName;
		this.worldType = worldType;
		this.gson = plugin.getGson()
			.newBuilder()
			.serializeNulls()
			.setPrettyPrinting()
			.create();
		datasets.add(new Account());
		datasets.add(new Bosses());
		datasets.add(new CollectionLog(plugin.getClient()));
		datasets.add(new CombatAchievements(plugin.getClient()));
		datasets.add(new Diaries());
		datasets.add(new Farming());
		datasets.add(new Items());
		datasets.add(new PlayerOwnedHouse());
		datasets.add(new Points());
		datasets.add(new Quests());
		datasets.add(new Skills());
		datasets.add(new Slayer());
		datasets.add(new Storage());
		datasets.add(new Unlocks());
		loadedJsons = loadAllDatasets();
	}

	public boolean matches(String playerName, String worldType) {
		return playerName.equals(this.playerName) && worldType.equals(this.worldType);
	}
	
	public void onChange(final ChangeEvent event) {
		datasets.forEach(dataset->dataset.onChange(event));
	}
	
	public void tick(Client client) {
		if (!loadedJsons.isDone()) {
			return; // Skip for now
		}
		if (client.getTickCount() % 100 == 0) {
			saveAllDatasets();
		}
		datasets.forEach(dataset->dataset.tick(client));
	}

	private Filepath getBasePath() throws IOException {	
		return plugin.getBaseDirectory().joinSegment(playerName).joinSegment(worldType);
	}

	private Filepath getJsonPath(String key) throws IOException {
		return getBasePath().joinSegment(key + ".json");
	}

	private Filepath getTempJsonPath(String key) throws IOException {
		return getBasePath().joinSegment("." + key + "-temp.json");
	}

	private final CompletableFuture<Void> loadAllDatasets() {
		return CompletableFuture.runAsync(()->{
			for (Dataset dataset : datasets) {
				Filepath loadFrom;
				try {
					loadFrom = getJsonPath(dataset.getKey());
				} catch (IOException e) {
					log.warn("IOException finding paths to load dataset for {}, {} and {}", dataset.getKey(), playerName, worldType, e);
					continue;
				}
				try (InputStream in = loadFrom.openInputStream()) {
					String contents = new String(in.readAllBytes(), StandardCharsets.UTF_8);
					JsonElement element = gson.fromJson(contents, JsonElement.class);
					if (!(element instanceof JsonObject)) {
						log.warn("Root element of {} was not an object, skipping.", loadFrom.toString());
						continue;
					}
					JsonObject obj = element.getAsJsonObject();
					JsonElement foundVersionElement = obj.get("version");
					if (foundVersionElement == null) {
						log.warn("Root element of {} has no version node, skipping.", loadFrom.toString());
						continue;
					}
					Integer foundVersion = foundVersionElement.getAsInt();
					if (foundVersion != VERSION) {
						log.warn("Root element of {} was of version {}, expected {}, skipping.", loadFrom.toString(), foundVersion, VERSION);
						continue;
					}
					JsonElement dataElement = obj.get("data");
					if (dataElement == null) {
						log.warn("Root element of {} has no data node, skipping.", loadFrom.toString());
						continue;
					}
					dataset.loadJson(dataElement);
				} catch (NoSuchFileException e) {
					log.debug("No such file for {}, skipping.", loadFrom.toString(), e);
				} catch (IOException e) {
					log.warn("IOException trying to load from {}", loadFrom.toString(), e);
					dataset.setSkipSaving(true); // Skip using this file to save/load from now on
				} catch (RuntimeException e) {
					log.warn("RuntimeException trying to load from {}", loadFrom.toString(), e);
				}
			}
		}, executor);
	}

	public CompletableFuture<Void> forceSaveAllDatasets() {
		// Save with no limiting interval, essentially force a save if possible
		return saveAllDatasets(Optional.empty());
	}

	public CompletableFuture<Void> saveAllDatasets() {
		// Save only if the interval has passed since the dataset was last saved
		return saveAllDatasets(Optional.of(plugin
			.getConfig()
			.exportFrequency()
			.getInterval()
		));
	}

	private CompletableFuture<Void> saveAllDatasets(Optional<Duration> interval) {
		boolean skipSaving = interval.map(i -> lastSaved.plus(i).minus(TIME_CHECK_LEEWAY).isAfter(Instant.now())).orElse(false);
		if (skipSaving) {
			return CompletableFuture.completedFuture(null);
		} else {
			return CompletableFuture.runAsync(()->{
				for (Dataset dataset : datasets) {
					if (dataset.isSkipSaving()) {
						continue;
					}
					Filepath tempJsonPath;
					Filepath jsonPath;
					try {
						tempJsonPath = getTempJsonPath(dataset.getKey());
						jsonPath = getJsonPath(dataset.getKey());
					} catch (IOException e) {
						log.warn("IOException finding paths to save dataset for {}, {} and {}", dataset.getKey(), playerName, worldType, e);
						continue;
					}
					try {
						JsonObject root = new JsonObject();
						root.addProperty("version", VERSION);
						root.addProperty("exported_at", Instant.now().toString());
						root.add("data", dataset.toJson());
						tempJsonPath.getParent().createDirectories();
						tempJsonPath.write(gson.toJson(root));
						tempJsonPath.moveTo(jsonPath, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
					} catch (IOException | RuntimeException e) {
						log.warn("IOException trying to save to {}", jsonPath.toString(), e);
					}
					try {
						tempJsonPath.deleteIfExists();
					} catch (IOException e) {
						log.warn("IOException trying delete {}", tempJsonPath.toString(), e);
						continue;
					}
				}
				lastSaved = Instant.now();
			}, executor);
		}
	}
}
