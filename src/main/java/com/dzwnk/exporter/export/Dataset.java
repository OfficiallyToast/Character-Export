package com.dzwnk.exporter.export;

import com.google.gson.JsonElement;

import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.events.VarbitChanged;

/** One exported file. */
public abstract class Dataset {
	@Getter
	private final String name;
	private boolean stale = true;
	@Getter
	private JsonElement snapshot;
	private JsonElement saved;

	protected Dataset(final String name) {
		this.name = name;
	}

	protected abstract boolean isAffectedBy(VarbitChanged event);

	/** Reads the current value, or returns null to keep the previous snapshot. */
	protected abstract JsonElement capture(Client client);

	void onVarbitChanged(VarbitChanged event) {
		if (!stale && isAffectedBy(event)) {
			stale = true;
		}
	}

	void refresh(Client client) {
		if (!stale) {
			return;
		}
		stale = false;
		JsonElement current = capture(client);
		if (current != null) {
			snapshot = current;
		}
	}

	boolean hasUnsavedChanges() {
		return snapshot != null && !snapshot.equals(saved);
	}

	void markSaved() {
		saved = snapshot;
	}

	void markStale() {
		stale = true;
	}

	/** Forgets everything, for when a different account logs in. */
	void reset() {
		stale = true;
		snapshot = null;
		saved = null;
	}
}
