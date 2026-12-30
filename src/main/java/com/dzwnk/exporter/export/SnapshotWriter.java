package com.dzwnk.exporter.export;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import lombok.extern.slf4j.Slf4j;

/** Writes files on one background thread, so saves never overlap or stall the game. */
@Slf4j
public class SnapshotWriter {
	private final ExecutorService executor = Executors.newSingleThreadExecutor(
		new ThreadFactoryBuilder().setNameFormat("character-export-writer").setDaemon(true).build());
	private final Gson gson;

	public SnapshotWriter(final Gson gson) {
		this.gson = gson.newBuilder().serializeNulls().setPrettyPrinting().create();
	}

	public Future<?> write(final Path file, final JsonElement data) {
		JsonObject root = new JsonObject();
		root.addProperty("exported_at", Instant.now().toString());
		root.add("data", data);
		return executor.submit(() -> {
			try {
				SnapshotFiles.replace(file, gson.toJson(root));
			} catch (IOException e) {
				log.warn("Could not write {}", file.getFileName(), e);
			}
		});
	}

	/** Finishes queued writes in the background, then stops. */
	public void close() {
		executor.shutdown();
	}
}
