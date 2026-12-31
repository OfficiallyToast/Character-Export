package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class WildernessDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.WILDERNESS_DIARY_EASY_COMPLETE, VarbitID.WILDERNESS_EASY_COUNT,
				varpBit("cast_low_alchemy_at_fountain_of_rune", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 1),
				varpBit("enter_wilderness_by_lever", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 2),
				varpBit("pray_at_chaos_altar", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 3),
				varpBit("enter_chaos_runecrafting_temple", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 4),
				varpBit("kill_mammoth", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 5),
				varpBit("kill_earth_warrior", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 6),
				varpBit("restore_prayer_at_demonic_ruins", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 7),
				varpBit("enter_king_black_dragon_lair", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 8),
				varpBit("collect_5_red_spiders_eggs", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 9),
				varpBit("mine_iron_in_wilderness", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 10),
				varpBit("teleport_to_abyss", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 11),
				varpBit("equip_team_cape_in_wilderness", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 12)
			),
			tier("medium", VarbitID.WILDERNESS_DIARY_MEDIUM_COMPLETE, VarbitID.WILDERNESS_MED_COUNT,
				varpBit("mine_mithril_in_wilderness", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 13),
				varpBit("chop_yew_from_fallen_ent", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 14),
				varpBit("enter_wilderness_god_wars_dungeon", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 15),
				varpBit("complete_wilderness_agility_lap", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 16),
				varpBit("kill_green_dragon", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 18),
				varpBit("kill_ankou_in_wilderness", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 19),
				varpBit("charge_earth_orb", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 20),
				varpBit("kill_bloodveld_in_wilderness_god_wars_dungeon", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 21),
				varpBit("talk_to_emblem_trader", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 22),
				varpBit("smith_gold_helmet_in_resource_area", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 23),
				varpBit("open_muddy_chest", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 24)
			),
			tier("hard", VarbitID.WILDERNESS_DIARY_HARD_COMPLETE, VarbitID.WILDERNESS_HARD_COUNT,
				varpBit("cast_god_spell_on_player", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 25),
				varpBit("charge_air_orb", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 26),
				varpBit("catch_black_salamander", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 27),
				varpBit("smith_adamant_scimitar_in_resource_area", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 28),
				varpBit("kill_lava_dragon", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 29),
				varpBit("kill_chaos_elemental", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 30),
				varpBit("kill_crazy_archaeologist_chaos_fanatic_and_scorpia", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY, 31),
				varpBit("take_shortcut_from_trollheim_to_wilderness", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 0),
				varpBit("kill_spiritual_warrior_in_wilderness_god_wars_dungeon", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 1),
				varpBit("catch_raw_lava_eel", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 2)
			),
			tier("elite", VarbitID.WILDERNESS_DIARY_ELITE_COMPLETE, VarbitID.WILDERNESS_ELITE_COUNT,
				varpBit("kill_callisto_venenatis_and_vetion", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 3),
				varpBit("teleport_to_ghorrock", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 5),
				varpBit("catch_and_cook_dark_crab_in_resource_area", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 7),
				varpBit("smith_rune_scimitar_in_resource_area", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 8),
				varpBit("steal_from_rogues_chest", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 9),
				varpBit("kill_spiritual_mage_in_wilderness_god_wars_dungeon", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 10),
				varpBit("chop_and_burn_magic_in_resource_area", VarPlayerID.WILDERNESS_ACHIEVEMENT_DIARY2, 11)
			)
		);
	}
}
