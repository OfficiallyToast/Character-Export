package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class WesternDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.WESTERN_DIARY_EASY_COMPLETE, VarbitID.WESTERN_EASY_COUNT,
				varpBit("catch_copper_longtail", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 1),
				varpBit("complete_novice_pest_control", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 2),
				varpBit("mine_iron_near_piscatoris", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 3),
				varpBit("complete_gnome_agility_lap", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 4),
				varpBit("score_gnomeball_goal", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 5),
				varpBit("claim_any_chompy_bird_hat", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 6),
				varpBit("teleport_to_pest_control", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 7),
				varpBit("collect_swamp_toad", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 8),
				varpBit("teleport_to_essence_mine_with_brimstail", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 9),
				varpBit("fletch_oak_shortbow_in_gnome_stronghold", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 10),
				varpBit("kill_terrorbird", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 11)
			),
			tier("medium", VarbitID.WESTERN_DIARY_MEDIUM_COMPLETE, VarbitID.WESTERN_MED_COUNT,
				varpBit("take_shortcut_to_ottos_grotto", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 12),
				varpBit("travel_to_gnome_stronghold_by_spirit_tree", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 13),
				varpBit("catch_spined_larupia", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 14),
				varpBit("fish_bass_on_ape_atoll", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 15),
				varpBit("chop_and_burn_teak_on_ape_atoll", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 16),
				varpBit("complete_intermediate_pest_control", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 17),
				varpBit("travel_to_feldip_hills_by_glider", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 18),
				varpBit("claim_125_kill_chompy_bird_hat", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 19),
				varpBit("travel_to_feldip_hills_by_eagle", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 20),
				varpBit("make_chocolate_bomb_at_grand_tree", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 21),
				varpBit("complete_gnome_restaurant_delivery", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 22),
				varpBit("make_crystal_saw", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 23),
				varpBit("mine_gold_under_grand_tree", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 24)
			),
			tier("hard", VarbitID.WESTERN_DIARY_HARD_COMPLETE, VarbitID.WESTERN_HARD_COUNT,
				varpBit("kill_elf_with_crystal_bow", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 25),
				varpBit("catch_and_cook_monkfish", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 26),
				varpBit("complete_veteran_pest_control", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 27),
				varpBit("catch_dashing_kebbit", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 28),
				varpBit("complete_ape_atoll_agility_lap", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 29),
				varpBit("chop_and_burn_mahogany_on_ape_atoll", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 30),
				varpBit("mine_adamantite_in_tirannwn", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY, 31),
				varpBit("check_palm_tree_in_lletya", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 0),
				varpBit("claim_300_kill_chompy_bird_hat", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 1),
				varpBit("build_isafdar_painting", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 2),
				varpBit("kill_zulrah", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 3),
				varpBit("teleport_to_ape_atoll", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 4),
				varpBit("pickpocket_gnome", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 5)
			),
			tier("elite", VarbitID.WESTERN_DIARY_ELITE_COMPLETE, VarbitID.WESTERN_ELITE_COUNT,
				varpBit("fletch_magic_longbow_in_tirannwn", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 6),
				varpBit("kill_thermonuclear_smoke_devil", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 7),
				varpBit("have_prissy_scilla_protect_magic_tree", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 8),
				varpBit("use_advanced_elven_overpass_shortcut", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 9),
				varpBit("equip_full_void", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 12),
				varpBit("claim_1000_kill_chompy_bird_hat", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 13),
				varpBit("pickpocket_elf", VarPlayerID.WESTERN_ACHIEVEMENT_DIARY2, 14)
			)
		);
	}
}
