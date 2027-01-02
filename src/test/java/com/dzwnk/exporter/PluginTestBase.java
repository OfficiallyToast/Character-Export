package com.dzwnk.exporter;

import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.After;
import org.junit.Before;

import com.dzwnk.exporter.datasets.Dataset;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.inject.Guice;

import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Item;
import net.runelite.api.ItemContainer;
import net.runelite.api.Skill;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.ItemContainerChanged;
import net.runelite.api.events.StatChanged;
import net.runelite.api.events.VarbitChanged;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;

/** Runs the whole plugin against a fake client. Files go to build/test-home, never to the real RuneLite folder. */
public abstract class PluginTestBase {
	private static final Path HOME = Path.of("build", "test-home").toAbsolutePath();

	static {
		// RuneLite reads this once, so set it before any RuneLite class loads. Also covers running a test from an IDE
		System.setProperty("user.home", HOME.toString());
	}

	/** The real plugin, without adding its button to a RuneLite window. */
	@PluginDescriptor(name = "Character Export", internalName = "character-export")
	private static class TestPlugin extends CharacterStateExporterPlugin {
		@Override
		void addSidebarButton() {
		}

		@Override
		void removeSidebarButton() {
		}
	}

	private final Gson gson = new Gson();
	FakeClient game;
	CharacterStateExporterPlugin plugin;

	@Before
	public void startPlugin() throws IOException {
		game = new FakeClient();
		plugin = new TestPlugin();
		Guice.createInjector(binder -> {
			binder.bind(Gson.class).toInstance(gson);
			binder.bind(Client.class).toInstance(game.client);
			binder.bind(ClientToolbar.class).toInstance(createToolbar());
			binder.bind(CharacterStateExporterConfig.class).toInstance(new CharacterStateExporterConfig() {});
		}).injectMembers(plugin);
		plugin.startUp();
		assertTrue("Tests must not use the real RuneLite folder", folder().startsWith(HOME));
		deleteFolder(folder());
	}

	/** Never used, but the plugin can't be created without one. */
	private static ClientToolbar createToolbar() {
		try {
			Constructor<?> constructor = ClientToolbar.class.getDeclaredConstructors()[0];
			constructor.setAccessible(true);
			return (ClientToolbar) constructor.newInstance(null, null);
		} catch (ReflectiveOperationException e) {
			throw new AssertionError(e);
		}
	}

	@After
	public void stopPlugin() {
		logout();
		plugin.shutDown();
	}

	/** Nothing is read until the files have loaded, so this ticks once to start loading and once to read. */
	void login() {
		changeGameState(GameState.LOGGED_IN);
		tick();
		waitForFiles();
		tick();
	}

	/** Changes are read on the next tick, so this ticks once more first. */
	void logout() {
		if (game.gameState == GameState.LOGGED_IN) {
			tick();
		}
		changeGameState(GameState.LOGIN_SCREEN);
		game.containers.clear(); // The real client forgets them when logging in
		waitForFiles();
	}

	void relog() {
		logout();
		login();
	}

	void startHop() {
		changeGameState(GameState.HOPPING);
	}

	void finishHop() {
		login();
	}

	void tick() {
		game.tick++;
		plugin.onGameTick(new GameTick());
	}

	void ticks(int count) {
		for (int i = 0; i < count; i++) {
			tick();
		}
	}

	/** The plugin only checks whether to save every 100 ticks. */
	void tickUntilSaveCheck() {
		do {
			tick();
		} while (game.tick % 100 != 0);
		waitForFiles();
	}

	void changeGameState(GameState state) {
		game.gameState = state;
		GameStateChanged event = new GameStateChanged();
		event.setGameState(state);
		game.insideEvent = true;
		plugin.onGameStateChanged(event);
		game.insideEvent = false;
	}

	void changeVarp(int varp, int value) {
		game.varps.put(varp, value);
		sendVarbitChanged(varp, -1);
	}

	void changeVarbit(int varbit, int value) {
		game.varbits.put(varbit, value);
		sendVarbitChanged(-1, varbit);
	}

	private void sendVarbitChanged(int varp, int varbit) {
		VarbitChanged event = new VarbitChanged();
		event.setVarpId(varp);
		event.setVarbitId(varbit);
		game.insideEvent = true;
		plugin.onVarbitChanged(event);
		game.insideEvent = false;
	}

	void changeSkill(Skill skill, int xp, int level) {
		game.xp.put(skill, xp);
		game.levels.put(skill, level);
		int boostedLevel = level + 5;
		game.insideEvent = true;
		plugin.onStatChanged(new StatChanged(skill, xp, level, boostedLevel));
		game.insideEvent = false;
	}

	void changeContainer(int containerId, Item... items) {
		game.containers.put(containerId, container(items));
		game.insideEvent = true;
		plugin.onItemContainerChanged(new ItemContainerChanged(containerId, game.containers.get(containerId)));
		game.insideEvent = false;
	}

	static ItemContainer container(Item... items) {
		return FakeObject.create(ItemContainer.class, Map.of("getItems", items));
	}

	static Item item(int id, int quantity) {
		return new Item(id, quantity);
	}

	/** Pretends the file was last saved this long ago. */
	void setMinutesSinceSave(String file, int minutes) {
		dataset(file).setLastSaved(Instant.now().minus(Duration.ofMinutes(minutes)));
	}

	@SuppressWarnings("unchecked")
	private Dataset dataset(String file) {
		List<Dataset> datasets = (List<Dataset>) getField(Datasets.class, plugin.datasets.orElseThrow(), "datasets");
		return datasets.stream().filter(dataset -> dataset.getKey().equals(file)).findFirst().orElseThrow();
	}

	/** Reads a new dataset once, without the rest of the plugin. */
	JsonObject readOnce(Dataset dataset) {
		dataset.tick(game.client);
		return dataset.toJson().getAsJsonObject();
	}

	Path folder() {
		try {
			return Path.of(plugin.getBaseDirectory().toString());
		} catch (IOException e) {
			throw new AssertionError(e);
		}
	}

	/** The current player's file for normal worlds. */
	Path path(String file) {
		return path("standard", file);
	}

	Path path(String worldType, String file) {
		return folder().resolve(game.playerName).resolve(worldType).resolve(file + ".json");
	}

	/** What is saved in the current player's file. */
	JsonObject saved(String file) {
		return saved("standard", file);
	}

	JsonObject saved(String worldType, String file) {
		return parse(read(path(worldType, file))).getAsJsonObject("data");
	}

	/** Follows the keys down into nested objects. */
	static JsonElement at(JsonElement element, String... keys) {
		for (String key : keys) {
			element = element.getAsJsonObject().get(key);
			assertTrue("There is no " + key, element != null);
		}
		return element;
	}

	JsonObject parse(String json) {
		return gson.fromJson(json, JsonObject.class);
	}

	static String read(Path path) {
		try {
			return Files.readString(path);
		} catch (IOException e) {
			throw new AssertionError("Could not read " + path, e);
		}
	}

	/** Files are read and written in order on one thread, so once this empty task has run they are all done. */
	void waitForFiles() {
		try {
			((ExecutorService) getField(Datasets.class, null, "executor")).submit(() -> {}).get();
		} catch (InterruptedException | ExecutionException e) {
			throw new AssertionError(e);
		}
	}

	/** For private fields. The object is null for static ones. */
	static Object getField(Class<?> type, Object object, String name) {
		try {
			Field field = type.getDeclaredField(name);
			field.setAccessible(true);
			return field.get(object);
		} catch (ReflectiveOperationException e) {
			throw new AssertionError(e);
		}
	}

	private static void deleteFolder(Path folder) throws IOException {
		if (!Files.exists(folder)) {
			return;
		}
		List<Path> deepestFirst;
		try (Stream<Path> paths = Files.walk(folder)) {
			deepestFirst = paths.sorted((a, b) -> b.compareTo(a)).collect(Collectors.toList());
		}
		for (Path path : deepestFirst) {
			Files.delete(path);
		}
	}
}
