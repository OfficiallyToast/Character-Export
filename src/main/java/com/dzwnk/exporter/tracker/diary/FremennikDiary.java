package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class FremennikDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.FREMENNIK_DIARY_EASY_COMPLETE, VarbitID.FREMENNIK_EASY_COUNT,
				varpBit("catch_cerulean_twitch", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 1),
				varpBit("change_boots_at_yrsas_shoe_store", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 2),
				varpBit("kill_5_rock_crabs", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 3),
				varpBit("craft_tiara_in_rellekka", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 4),
				varpBit("browse_stonemasons_shop", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 5),
				varpBit("collect_5_snape_grass_on_waterbirth_island", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 6),
				varpBit("steal_from_keldagrim_stall", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 7),
				varpBit("fill_bucket_at_rellekka_well", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 8),
				varpBit("enter_troll_stronghold", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 9),
				varpBit("chop_and_burn_oak", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 10)
			),
			tier("medium", VarbitID.FREMENNIK_DIARY_MEDIUM_COMPLETE, VarbitID.FREMENNIK_MED_COUNT,
				varpBit("kill_brine_rat", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 11),
				varpBit("travel_to_snowy_hunter_area_by_eagle", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 12),
				varpBit("mine_coal_in_rellekka", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 13),
				varpBit("steal_from_rellekka_fish_stall", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 14),
				varpBit("travel_to_miscellania_by_fairy_ring", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 15),
				varpBit("catch_snowy_knight", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 17),
				varpBit("pick_up_pet_rock_from_menagerie", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 18),
				varpBit("visit_lighthouse_from_waterbirth_island", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 19),
				varpBit("mine_gold_at_arzinian_mine", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 20)
			),
			tier("hard", VarbitID.FREMENNIK_DIARY_HARD_COMPLETE, VarbitID.FREMENNIK_HARD_COUNT,
				varpBit("teleport_to_trollheim", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 21),
				varpBit("catch_sabre_toothed_kyatt", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 23),
				varpBit("mix_super_defence", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 24),
				varpBit("steal_from_keldagrim_gem_stall", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 25),
				varpBit("craft_neitiznot_shield", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 26),
				varpBit("mine_5_adamantite_on_jatizso", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 27),
				varpBit("reach_full_kingdom_support", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 28),
				varpBit("teleport_to_waterbirth_island", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 29),
				varpBit("get_free_blast_furnace_use", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 30)
			),
			tier("elite", VarbitID.FREMENNIK_DIARY_ELITE_COMPLETE, VarbitID.FREMENNIK_ELITE_COUNT,
				varpBit("kill_dagannoth_kings", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY, 31),
				varpBit("craft_56_astral_runes", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY2, 0),
				varpBit("make_dragonstone_amulet_on_neitiznot", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY2, 1),
				varpBit("complete_rellekka_rooftop_lap", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY2, 2),
				varpBit("kill_god_wars_generals", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY2, 3),
				varpBit("kill_spiritual_mage", VarPlayerID.FREMENNIK_ACHIEVEMENT_DIARY2, 4)
			)
		);
	}
}
