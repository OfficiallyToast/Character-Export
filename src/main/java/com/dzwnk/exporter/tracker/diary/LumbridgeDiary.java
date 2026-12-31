package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class LumbridgeDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.LUMBRIDGE_DIARY_EASY_COMPLETE, VarbitID.LUMBRIDGE_EASY_COUNT,
				varpBit("complete_draynor_rooftop_lap", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 1),
				varpBit("kill_cave_bug", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 2),
				varpBit("teleport_to_essence_mine_with_sedridor", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 3),
				varpBit("craft_water_runes", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 4),
				varpBit("learn_age_from_hans", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 5),
				varpBit("pickpocket_man_or_woman", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 6),
				varpBit("chop_and_burn_oak_in_lumbridge", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 7),
				varpBit("kill_zombie_in_draynor_sewers", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 8),
				varpBit("catch_anchovies_in_al_kharid", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 9),
				varpBit("bake_bread_in_lumbridge_kitchen", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 10),
				varpBit("mine_iron_at_al_kharid", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 11),
				varpBit("enter_ham_hideout", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 12)
			),
			tier("medium", VarbitID.LUMBRIDGE_DIARY_MEDIUM_COMPLETE, VarbitID.LUMBRIDGE_MED_COUNT,
				varpBit("complete_al_kharid_rooftop_lap", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 13),
				varpBit("grapple_river_lum", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 14),
				varpBit("buy_upgraded_device_from_ava", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 15),
				varpBit("travel_to_wizards_tower_by_fairy_ring", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 16),
				varpBit("teleport_to_lumbridge", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 17),
				varpBit("catch_salmon_in_lumbridge", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 18),
				varpBit("craft_coif_in_cow_pen", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 19),
				varpBit("chop_willow_in_draynor", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 20),
				varpBit("pickpocket_martin_the_master_gardener", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 21),
				varpBit("get_slayer_task_from_chaeldar", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 22),
				varpBit("catch_essence_or_eclectic_impling", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 23),
				varpBit("craft_lava_runes", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 24)
			),
			tier("hard", VarbitID.LUMBRIDGE_DIARY_HARD_COMPLETE, VarbitID.LUMBRIDGE_HARD_COUNT,
				varpBit("cast_bones_to_peaches_in_al_kharid_palace", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 25),
				varpBit("squeeze_past_jutting_wall", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 26),
				varpBit("craft_56_cosmic_runes", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 27),
				varpBit("travel_to_edgeville_by_waka_canoe", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 28),
				varpBit("collect_100_tears_of_guthix", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 29),
				varpBit("take_train_to_keldagrim", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 30),
				varpBit("buy_barrows_gloves", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY, 31),
				varpBit("pick_belladonna_at_draynor_manor", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 0),
				varpBit("light_mining_helmet_in_lumbridge_basement", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 1),
				varpBit("recharge_prayer_at_emirs_arena_with_smite", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 2),
				varpBit("make_amulet_of_power_in_lumbridge", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 3)
			),
			tier("elite", VarbitID.LUMBRIDGE_DIARY_ELITE_COMPLETE, VarbitID.LUMBRIDGE_ELITE_COUNT,
				varpBit("steal_from_dorgesh_kaan_rich_chest", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 4),
				varpBit("grapple_dorgesh_kaan_pylon", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 5),
				varpBit("chop_magic_at_mage_training_arena", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 6),
				varpBit("smith_adamant_platebody_in_draynor_sewers", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 7),
				varpBit("craft_140_water_runes", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 8),
				varpBit("perform_quest_cape_emote_in_wise_old_mans_house", VarPlayerID.LUMB_DRAY_ACHIEVEMENT_DIARY2, 9)
			)
		);
	}
}
