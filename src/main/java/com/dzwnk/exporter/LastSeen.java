package com.dzwnk.exporter;

import lombok.Getter;

public enum LastSeen {
	BANK("Bank"),
	LOG("Collection Log"),
	SEED_VAULT("Seed Vault"),
	LOOTING_BAG("Looting Bag"),
	GROUP_STORAGE("Group Storage");

	@Getter
	String name;

	LastSeen(String name) {
		this.name = name;
	}
}
