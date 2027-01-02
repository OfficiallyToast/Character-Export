package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.datasets.diary.ArdougneDiary;
import com.dzwnk.exporter.datasets.diary.DesertDiary;
import com.dzwnk.exporter.datasets.diary.FaladorDiary;
import com.dzwnk.exporter.datasets.diary.FremennikDiary;
import com.dzwnk.exporter.datasets.diary.KandarinDiary;
import com.dzwnk.exporter.datasets.diary.KaramjaDiary;
import com.dzwnk.exporter.datasets.diary.KourendDiary;
import com.dzwnk.exporter.datasets.diary.LumbridgeDiary;
import com.dzwnk.exporter.datasets.diary.MorytaniaDiary;
import com.dzwnk.exporter.datasets.diary.VarrockDiary;
import com.dzwnk.exporter.datasets.diary.WesternDiary;
import com.dzwnk.exporter.datasets.diary.WildernessDiary;

public class Diaries extends Dataset {
	public Diaries() {
		super("diaries",
			entry("ardougne", new ArdougneDiary()),
			entry("desert", new DesertDiary()),
			entry("falador", new FaladorDiary()),
			entry("fremennik", new FremennikDiary()),
			entry("kandarin", new KandarinDiary()),
			entry("karamja", new KaramjaDiary()),
			entry("kourend_and_kebos", new KourendDiary()),
			entry("lumbridge_and_draynor", new LumbridgeDiary()),
			entry("morytania", new MorytaniaDiary()),
			entry("varrock", new VarrockDiary()),
			entry("western_provinces", new WesternDiary()),
			entry("wilderness", new WildernessDiary())
		);
	}
}
