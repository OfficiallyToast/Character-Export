package com.dzwnk.exporter.export;

import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.events.VarbitChanged;

/** Decides when to read and when to save. Synchronized because client shutdown is on another thread. */
@Slf4j
public class Exporter {
	private final List<Dataset> datasets;
	private final SnapshotWriter writer;
	private final Path baseFolder;

	private String account;
	private Instant lastExport;

	public Exporter(final List<Dataset> datasets, final SnapshotWriter writer, final Path baseFolder) {
		this.datasets = datasets;
		this.writer = writer;
		this.baseFolder = baseFolder;
	}

	/** Call on login and after a hop. */
	public synchronized void startSession(final String account, final Instant now) {
		if (!account.equals(this.account)) {
			datasets.forEach(Dataset::reset);
			this.account = account;
		}
		datasets.forEach(Dataset::markStale);
		lastExport = now;
	}

	public synchronized void onVarbitChanged(final VarbitChanged event) {
		for (Dataset dataset : datasets) {
			dataset.onVarbitChanged(event);
		}
	}

	/** Reads whatever changed, then saves it if the interval has passed. */
	public synchronized void onTick(final Client client, final Duration interval, final Instant now) {
		for (Dataset dataset : datasets) {
			try {
				dataset.refresh(client);
			} catch (RuntimeException e) {
				log.warn("Could not read {}", dataset.getName(), e);
			}
		}
		if (!now.isBefore(lastExport.plus(interval))) {
			if (!saveChanges().isEmpty()) {
				lastExport = now;
			}
		}
	}

	/** Saves the stored snapshots. Never reads the client, so it is safe after logout. */
	public synchronized List<Future<?>> saveChanges() {
		List<Future<?>> writes = new ArrayList<>();
		for (Dataset dataset : datasets) {
			if (dataset.hasUnsavedChanges()) {
				Path file = baseFolder.resolve(account).resolve(dataset.getName() + ".json");
				writes.add(writer.write(file, dataset.getSnapshot()));
				dataset.markSaved();
			}
		}
		return writes;
	}
}
