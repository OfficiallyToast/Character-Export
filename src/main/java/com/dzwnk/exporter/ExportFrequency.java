package com.dzwnk.exporter;

import java.time.Duration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ExportFrequency {
	FIVE_MINUTES("Every 5 minutes", Duration.ofMinutes(5)),
	HOURLY("Every hour", Duration.ofHours(1)),
	TWO_HOURS("Every 2 hours", Duration.ofHours(2)),
	THREE_HOURS("Every 3 hours", Duration.ofHours(3));

	private final String label;
	@Getter
	private final Duration interval;

	@Override
	public String toString() {
		return label;
	}
}
