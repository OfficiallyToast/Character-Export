package com.dzwnk.exporter.datasets;

import java.time.Instant;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;

import lombok.Getter;
import lombok.Setter;

public class Dataset extends TreeBranch {
	@Getter
	final String key;
	
	@Setter
	@Getter
	Instant lastSaved = Instant.now();

	@Setter
	@Getter
	boolean skipSaving = false;

	Dataset(String key, TreeEntry... entries) {
		super(entries);
		this.key = key;
	}
}
