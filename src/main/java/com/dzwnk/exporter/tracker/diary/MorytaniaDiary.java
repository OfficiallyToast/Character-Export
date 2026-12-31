package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class MorytaniaDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.MORYTANIA_DIARY_EASY_COMPLETE, VarbitID.MORYTANIA_EASY_COUNT,
				varpBit("craft_snelm", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 1),
				varpBit("cook_thin_snail_in_port_phasmatys", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 2),
				varpBit("get_slayer_task_in_canifis", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 3),
				varpBit("kill_banshee_in_slayer_tower", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 4),
				varpBit("have_sbott_tan_hide", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 5),
				varpBit("enter_mort_myre_swamp", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 6),
				varpBit("kill_ghoul", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 7),
				varpBit("place_scarecrow_in_morytania", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 8),
				varpBit("offer_bonemeal_at_ectofuntus", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 9),
				varpBit("kill_human_form_werewolf_with_wolfbane", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 10),
				varpBit("restore_prayer_at_nature_altar", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 11)
			),
			tier("medium", VarbitID.MORYTANIA_DIARY_MEDIUM_COMPLETE, VarbitID.MORYTANIA_MED_COUNT,
				varpBit("catch_swamp_lizard", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 12),
				varpBit("complete_canifis_rooftop_lap", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 13),
				varpBit("get_bark_from_hollow_tree", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 14),
				varpBit("travel_to_dragontooth_island", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 15),
				varpBit("kill_terror_dog", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 16),
				varpBit("complete_trouble_brewing_game", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 17),
				varpBit("board_swamp_boat_at_the_hollows", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 18),
				varpBit("make_cannonballs_in_port_phasmatys", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 19),
				varpBit("kill_fever_spider", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 20),
				varpBit("teleport_with_ectophial", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 21),
				varpBit("mix_guthix_balance_in_morytania", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 22)
			),
			tier("hard", VarbitID.MORYTANIA_DIARY_HARD_COMPLETE, VarbitID.MORYTANIA_HARD_COUNT,
				varpBit("enter_kharyrll_portal_in_house", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 23),
				varpBit("climb_advanced_spike_chain", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 24),
				varpBit("harvest_watermelon_on_harmony_island", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 25),
				varpBit("chop_and_burn_mahogany_on_mos_leharmless", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 26),
				varpBit("complete_hard_temple_trek", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 27),
				varpBit("kill_cave_horror", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 28),
				varpBit("harvest_bittercap_mushrooms", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 29),
				varpBit("pray_at_nature_altar_with_piety", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY, 30),
				varpBit("use_shortcut_to_bridge_over_salve", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 1),
				varpBit("mine_mithril_in_abandoned_mine", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 2)
			),
			tier("elite", VarbitID.MORYTANIA_DIARY_ELITE_COMPLETE, VarbitID.MORYTANIA_ELITE_COUNT,
				varpBit("catch_shark_with_bare_hands", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 3),
				varpBit("cremate_shade_on_magic_or_redwood_pyre", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 4),
				varpBit("fertilize_herb_patch_with_lunar_magic", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 5),
				varpBit("craft_black_dragonhide_body_in_canifis_bank", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 6),
				varpBit("kill_abyssal_demon_in_slayer_tower", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 7),
				varpBit("loot_barrows_chest_in_barrows_set", VarPlayerID.MORYTANIA_ACHIEVEMENT_DIARY2, 8)
			)
		);
	}
}
