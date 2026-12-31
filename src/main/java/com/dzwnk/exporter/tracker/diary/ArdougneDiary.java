package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class ArdougneDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.ARDOUGNE_DIARY_EASY_COMPLETE, VarbitID.ARDOUGNE_EASY_COUNT,
				varpBit("teleport_to_essence_mine_with_cromperty", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 0),
				varpBit("steal_cake", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 1),
				varpBit("sell_silk", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 2),
				varpBit("use_east_ardougne_altar", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 4),
				varpBit("go_on_fishing_trawler", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 5),
				varpBit("enter_combat_training_camp", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 6),
				varpBit("identify_rusty_sword", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 7),
				varpBit("use_wilderness_lever", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 9),
				varpBit("view_alecks_hunter_emporium", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 11),
				varpBit("check_insured_pets", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 12)
			),
			tier("medium", VarbitID.ARDOUGNE_DIARY_MEDIUM_COMPLETE, VarbitID.ARDOUGNE_MED_COUNT,
				varpBit("enter_unicorn_pen_by_fairy_ring", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 13),
				varpBit("grapple_yanille_wall", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 14),
				varpBit("harvest_strawberries", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 15),
				varpBit("teleport_to_ardougne", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 16),
				varpBit("travel_to_castle_wars_by_balloon", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 17),
				varpBit("claim_sand_from_bert", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 18),
				varpBit("fish_on_fishing_platform", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 19),
				varpBit("pickpocket_master_farmer", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 20),
				varpBit("collect_nightshade_from_skavid_caves", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 21),
				varpBit("kill_swordchick", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 23),
				varpBit("equip_or_upgrade_ibans_staff", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 24),
				varpBit("visit_island_east_of_necromancer_tower", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 25)
			),
			tier("hard", VarbitID.ARDOUGNE_DIARY_HARD_COMPLETE, VarbitID.ARDOUGNE_HARD_COUNT,
				varpBit("recharge_jewellery_at_legends_guild", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 26),
				varpBit("enter_magic_guild", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 27),
				varpBit("steal_from_ardougne_castle_chest", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 28),
				varpBit("enter_zoo_monkey_cage", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 29),
				varpBit("teleport_to_watchtower", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 30),
				varpBit("catch_red_salamander", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY, 31),
				varpBit("check_palm_tree_near_tree_gnome_village", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 0),
				varpBit("pick_poison_ivy_berries", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 1),
				varpBit("smith_mithril_platebody_near_ardougne", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 2),
				varpBit("enter_house_from_yanille", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 3),
				varpBit("smith_dragon_sq_shield_in_west_ardougne", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 4),
				varpBit("craft_death_runes", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 5)
			),
			tier("elite", VarbitID.ARDOUGNE_DIARY_ELITE_COMPLETE, VarbitID.ARDOUGNE_ELITE_COUNT,
				varpBit("catch_and_cook_manta_ray", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 6),
				varpBit("picklock_yanille_dungeon_door", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 7),
				varpBit("make_rune_crossbow_from_scratch", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 8),
				varpBit("pickpocket_hero", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 9),
				varpBit("imbue_salve_amulet", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 10),
				varpBit("pick_torstol_north_of_ardougne", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 11),
				varpBit("complete_ardougne_rooftop_lap", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 12),
				varpBit("cast_ice_barrage_in_castle_wars", VarPlayerID.ARDOUNGE_ACHIEVEMENT_DIARY2, 13)
			)
		);
	}
}
