package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class KourendDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.KOUREND_DIARY_EASY_COMPLETE, VarbitID.KOUREND_EASY_COUNT,
				varpBit("mine_iron_at_mount_karuulm", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 1),
				varpBit("kill_sand_crab", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 2),
				varpBit("hand_in_arceuus_library_book", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 3),
				varpBit("steal_from_hosidius_food_stall", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 4),
				varpBit("browse_warrens_general_store", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 5),
				varpBit("take_boat_to_lands_end", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 6),
				varpBit("pray_in_kourend_castle", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 7),
				varpBit("dig_up_saltpetre", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 8),
				varpBit("enter_house_from_hosidius", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 9),
				varpBit("complete_shayzien_agility_lap", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 10),
				varpBit("make_strength_potion_in_lovakengj_pub", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 11),
				varpBit("catch_trout_in_river_molch", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 12)
			),
			tier("medium", VarbitID.KOUREND_DIARY_MEDIUM_COMPLETE, VarbitID.KOUREND_MED_COUNT,
				varpBit("kill_lizardman", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 13),
				varpBit("teleport_to_all_cities_with_kharedsts_memoirs", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 14),
				varpBit("mine_volcanic_sulphur", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 15),
				varpBit("switch_to_arceuus_spellbook", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 16),
				varpBit("repair_piscarilius_crane", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 17),
				varpBit("deliver_intelligence_to_captain_ginea", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 18),
				varpBit("catch_bluegill", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 19),
				varpBit("subdue_wintertodt", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 20),
				varpBit("enter_farming_guild", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 21),
				varpBit("use_arceuus_boulder_shortcut", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 22),
				varpBit("catch_chinchompa_in_kourend_woodland", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 23),
				varpBit("chop_mahogany_north_of_farming_guild", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 24),
				varpBit("travel_to_mount_karuulm_by_fairy_ring", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 25)
			),
			tier("hard", VarbitID.KOUREND_DIARY_HARD_COMPLETE, VarbitID.KOUREND_HARD_COUNT,
				varpBit("enter_woodcutting_guild", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 26),
				varpBit("smelt_adamantite_bar_in_forsaken_tower", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 27),
				varpBit("kill_lizardman_shaman", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 28),
				varpBit("mine_lovakite", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 29),
				varpBit("kill_zombie_in_shayzien_crypts", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 30),
				varpBit("plant_logavano_seeds", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY, 31),
				varpBit("teleport_to_xerics_heart", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 0),
				varpBit("deliver_artefact_to_captain_khaled", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 1),
				varpBit("kill_wyrm", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 2),
				varpBit("cast_monster_examine_on_troll", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 3)
			),
			tier("elite", VarbitID.KOUREND_DIARY_ELITE_COMPLETE, VarbitID.KOUREND_ELITE_COUNT,
				varpBit("craft_blood_runes", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 4),
				varpBit("chop_redwood", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 5),
				varpBit("kill_skotizo", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 6),
				varpBit("catch_and_cook_anglerfish", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 7),
				varpBit("kill_hydra", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 8),
				varpBit("make_ape_atoll_teleport_tablet", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 9),
				varpBit("complete_chambers_of_xeric", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 10),
				varpBit("make_battlestaff_from_scratch", VarPlayerID.KOUREND_ACHIEVEMENT_DIARY2, 11)
			)
		);
	}
}
