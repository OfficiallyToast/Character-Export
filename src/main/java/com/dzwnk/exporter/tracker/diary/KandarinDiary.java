package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class KandarinDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.KANDARIN_DIARY_EASY_COMPLETE, VarbitID.KANDARIN_EASY_COUNT,
				varpBit("catch_mackerel_at_catherby", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 1),
				varpBit("buy_candle", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 2),
				varpBit("collect_5_flax", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 3),
				varpBit("play_church_organ", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 4),
				varpBit("plant_jute", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 5),
				varpBit("have_tea_with_galahad", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 6),
				varpBit("defeat_each_workshop_elemental", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 7),
				varpBit("get_pet_fish", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 8),
				varpBit("buy_stew", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 9),
				varpBit("talk_to_sherlock", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 10),
				varpBit("cross_coal_truck_log_shortcut", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 11)
			),
			tier("medium", VarbitID.KANDARIN_DIARY_MEDIUM_COMPLETE, VarbitID.KANDARIN_MED_COUNT,
				varpBit("complete_barbarian_agility_lap", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 12),
				varpBit("make_superantipoison_from_scratch", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 13),
				varpBit("enter_ranging_guild", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 14),
				varpBit("grapple_from_water_obelisk", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 15),
				varpBit("catch_and_cook_bass_in_catherby", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 16),
				varpBit("teleport_to_camelot", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 17),
				varpBit("string_maple_shortbow_in_seers_bank", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 18),
				varpBit("pick_limpwurt_in_catherby", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 19),
				varpBit("make_mind_helmet", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 20),
				varpBit("kill_fire_giant_in_baxtorian_waterfall", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 21),
				varpBit("complete_barbarian_assault_wave", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 22),
				varpBit("steal_from_hemenster_chest", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 23),
				varpBit("travel_to_mcgrubors_wood_by_fairy_ring", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 24),
				varpBit("mine_coal_near_coal_trucks", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 25)
			),
			tier("hard", VarbitID.KANDARIN_DIARY_HARD_COMPLETE, VarbitID.KANDARIN_HARD_COUNT,
				varpBit("catch_leaping_sturgeon", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 26),
				varpBit("complete_seers_village_rooftop_lap", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 27),
				varpBit("make_yew_longbow_from_scratch", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 28),
				varpBit("enter_seers_courthouse_with_piety", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 29),
				varpBit("charge_water_orb", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 30),
				varpBit("burn_maple_with_bow_in_seers_village", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY, 31),
				varpBit("kill_shadow_hound", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 0),
				varpBit("kill_mithril_dragon", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 1),
				varpBit("buy_and_equip_granite_body", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 2),
				varpBit("decorate_house_with_fancy_stone", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 3),
				varpBit("smith_adamant_spear", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 4)
			),
			tier("elite", VarbitID.KANDARIN_DIARY_ELITE_COMPLETE, VarbitID.KANDARIN_ELITE_COUNT,
				varpBit("reach_level_5_in_all_barbarian_assault_roles", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 5),
				varpBit("pick_dwarf_weed_in_catherby", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 6),
				varpBit("catch_and_cook_5_sharks_in_catherby", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 7),
				varpBit("make_stamina_mix_on_seers_bank", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 8),
				varpBit("smith_rune_hasta", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 9),
				varpBit("make_pyre_ship_from_magic_logs", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 10),
				varpBit("teleport_to_catherby", VarPlayerID.KANDARIN_ACHIEVEMENT_DIARY2, 11)
			)
		);
	}
}
