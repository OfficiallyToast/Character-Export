package com.dzwnk.exporter.export;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.NoSuchFileException;
import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;

import lombok.extern.slf4j.Slf4j;
import net.runelite.client.util.Filepath;

/** Reads and writes files on one background thread, so a read always sees the writes queued before it. */
@Slf4j
public class SnapshotStore {
	/** Increase when old files can no longer be loaded. */
	private static final int VERSION = 2;

	private final ExecutorService executor = Executors.newSingleThreadExecutor(
		new ThreadFactoryBuilder().setNameFormat("character-export-files").setDaemon(true).build());
	private final Gson gson;

	public SnapshotStore(final Gson gson) {
		this.gson = gson.newBuilder().serializeNulls().setPrettyPrinting().create();
	}

	/** Gives JsonNull if there is no usable file. Fails if a file exists but couldn't be read. */
	public CompletableFuture<JsonElement> read(final Filepath file) {
		return CompletableFuture.supplyAsync(() -> readNow(file), executor);
	}

	/** Gives false if the write failed. The data must not be modified afterwards. */
	public CompletableFuture<Boolean> write(final Filepath file, final JsonElement data) {
		JsonObject root = new JsonObject();
		root.addProperty("version", VERSION);
		root.addProperty("exported_at", Instant.now().toString());
		root.add("data", data);
		return CompletableFuture.supplyAsync(() -> writeNow(file, root), executor);
	}

	/** Finishes queued work in the background, then stops. */
	public void close() {
		executor.shutdown();
	}

	private JsonElement readNow(final Filepath file) {
		try {
			JsonElement root = gson.fromJson(readText(file), JsonElement.class);
			if (root instanceof JsonObject) {
				JsonObject obj = (JsonObject) root;
				if (new JsonPrimitive(VERSION).equals(obj.get("version")) && obj.has("data")) {
					return obj.get("data");
				}
			}
			log.warn("Ignoring {}, it has a different format", file.getFileName());
		} catch (NoSuchFileException e) {
			log.debug("No saved {}", file.getFileName());
		} catch (JsonParseException e) {
			log.warn("Ignoring {}, it isn't valid JSON", file.getFileName(), e);
		} catch (IOException e) {
			log.warn("Could not read {}, it won't be saved this session", file.getFileName(), e);
			throw new UncheckedIOException(e);
		}
		return JsonNull.INSTANCE;
	}

	// Reads everything before parsing, because Gson reports read errors as invalid JSON
	private static String readText(final Filepath file) throws IOException {
		try (var in = file.openInputStream()) {
			return new String(in.readAllBytes(), StandardCharsets.UTF_8);
		}
	}

	private boolean writeNow(final Filepath file, final JsonElement root) {
		try {
			SnapshotFiles.replace(file, gson.toJson(root));
			return true;
		} catch (IOException | RuntimeException e) {
			log.warn("Could not write {}", file.getFileName(), e);
			return false;
		}
	}
}
