package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class VarrockDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.VARROCK_DIARY_EASY_COMPLETE, VarbitID.VARROCK_EASY_COUNT,
				varpBit("browse_thessalias_store", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 1),
				varpBit("teleport_to_essence_mine_with_aubury", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 2),
				varpBit("mine_iron_south_east_of_varrock", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 3),
				varpBit("make_plank_at_sawmill", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 4),
				varpBit("enter_second_level_of_stronghold_of_security", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 5),
				varpBit("jump_fence_south_of_varrock", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 6),
				varpBit("chop_dying_tree", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 7),
				varpBit("buy_newspaper", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 8),
				varpBit("give_dog_a_bone", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 9),
				varpBit("make_bowl_in_barbarian_village", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 10),
				varpBit("talk_to_haig_halen_with_50_kudos", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 11),
				varpBit("craft_earth_runes", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 12),
				varpBit("catch_trout_at_barbarian_village", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 13),
				varpBit("steal_from_varrock_tea_stall", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 14)
			),
			tier("medium", VarbitID.VARROCK_DIARY_MEDIUM_COMPLETE, VarbitID.VARROCK_MED_COUNT,
				varpBit("get_strength_potion_from_apothecary", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 15),
				varpBit("enter_champions_guild", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 16),
				varpBit("choose_kitten_colour", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 18),
				varpBit("use_spirit_tree_north_of_varrock", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 19),
				varpBit("perform_4_stronghold_emotes", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 20),
				varpBit("enter_tolna_dungeon", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 21),
				varpBit("teleport_to_digsite_with_pendant", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 22),
				varpBit("teleport_to_varrock", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 23),
				varpBit("get_slayer_task_from_vannaka", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 24),
				varpBit("make_20_mahogany_planks", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 25),
				varpBit("pick_white_tree_fruit", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 26),
				varpBit("travel_from_varrock_by_balloon", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 27),
				varpBit("complete_varrock_rooftop_lap", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 28)
			),
			tier("hard", VarbitID.VARROCK_DIARY_HARD_COMPLETE, VarbitID.VARROCK_HARD_COUNT,
				varpBit("trade_for_and_equip_spottier_cape", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 29),
				varpBit("talk_to_orlando_smith_with_153_kudos", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 30),
				varpBit("make_waka_canoe_near_edgeville", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY, 31),
				varpBit("teleport_to_paddewwa", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 0),
				varpBit("teleport_with_skull_sceptre", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 1),
				varpBit("burn_yew_on_varrock_church", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 2),
				varpBit("decorate_house_with_fancy_stone", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 3),
				varpBit("collect_2_yew_roots_in_varrock_palace", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 4),
				varpBit("pray_in_varrock_palace_with_smite", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 5),
				varpBit("squeeze_through_edgeville_dungeon_pipe", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 6)
			),
			tier("elite", VarbitID.VARROCK_DIARY_ELITE_COMPLETE, VarbitID.VARROCK_ELITE_COUNT,
				varpBit("make_super_combat_in_varrock_west_bank", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 7),
				varpBit("make_20_mahogany_planks_with_lunar_magic", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 8),
				varpBit("bake_summer_pie_in_cooking_guild", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 9),
				varpBit("smith_and_fletch_10_rune_darts", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 10),
				varpBit("craft_100_earth_runes", VarPlayerID.VARROCK_ACHIEVEMENT_DIARY2, 11)
			)
		);
	}
}
