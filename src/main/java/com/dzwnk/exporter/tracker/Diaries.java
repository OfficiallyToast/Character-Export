package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tracker.diary.ArdougneDiary;
import com.dzwnk.exporter.tracker.diary.DesertDiary;
import com.dzwnk.exporter.tracker.diary.FaladorDiary;
import com.dzwnk.exporter.tracker.diary.FremennikDiary;
import com.dzwnk.exporter.tracker.diary.KandarinDiary;
import com.dzwnk.exporter.tracker.diary.KaramjaDiary;
import com.dzwnk.exporter.tracker.diary.KourendDiary;
import com.dzwnk.exporter.tracker.diary.LumbridgeDiary;
import com.dzwnk.exporter.tracker.diary.MorytaniaDiary;
import com.dzwnk.exporter.tracker.diary.VarrockDiary;
import com.dzwnk.exporter.tracker.diary.WesternDiary;
import com.dzwnk.exporter.tracker.diary.WildernessDiary;
import com.dzwnk.exporter.tree.TreeBranch;

public class Diaries {
	public static TreeBranch createTree() {
		return new TreeBranch(
			entry("ardougne", ArdougneDiary.createTree()),
			entry("desert", DesertDiary.createTree()),
			entry("falador", FaladorDiary.createTree()),
			entry("fremennik", FremennikDiary.createTree()),
			entry("kandarin", KandarinDiary.createTree()),
			entry("karamja", KaramjaDiary.createTree()),
			entry("kourend_and_kebos", KourendDiary.createTree()),
			entry("lumbridge_and_draynor", LumbridgeDiary.createTree()),
			entry("morytania", MorytaniaDiary.createTree()),
			entry("varrock", VarrockDiary.createTree()),
			entry("western_provinces", WesternDiary.createTree()),
			entry("wilderness", WildernessDiary.createTree())
		);
	}
}
