package com.dzwnk.exporter.datasets;

import java.util.Locale;

class JsonKey {
	/** "Kree'arra" becomes "kreearra", and "Theatre of Blood: Hard Mode" becomes "theatre_of_blood_hard_mode". */
	static String fromName(String name) {
		return name.toLowerCase(Locale.ROOT)
			.replace("'", "")
			.replaceAll("[^a-z0-9]+", "_")
			.replaceAll("^_|_$", "");
	}
}
