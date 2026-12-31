package com.dzwnk.exporter.tracker.diary;

import static com.dzwnk.exporter.tracker.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class FaladorDiary {
	public static TreeBranch createTree() {
		return new TreeBranch(
			tier("easy", VarbitID.FALADOR_DIARY_EASY_COMPLETE, VarbitID.FALADOR_EASY_COUNT,
				varpBit("find_out_family_crest", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 0),
				varpBit("climb_west_falador_wall", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 1),
				varpBit("browse_sarahs_farm_shop", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 2),
				varpBit("get_haircut_or_shave", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 3),
				varpBit("fill_bucket_at_falador_pump", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 4),
				varpBit("kill_duck_in_falador_park", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 5),
				varpBit("make_mind_tiara", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 6),
				varpBit("travel_to_entrana", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 7),
				varpBit("repair_motherlode_mine_strut", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 8),
				varpBit("claim_security_book", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 9),
				varpBit("smith_blurite_limbs", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 10)
			),
			tier("medium", VarbitID.FALADOR_DIARY_MEDIUM_COMPLETE, VarbitID.FALADOR_MED_COUNT,
				varpBit("light_bullseye_lantern_in_rimmington", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 11),
				varpBit("telegrab_wine_of_zamorak", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 12),
				varpBit("unlock_crystal_chest", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 13),
				varpBit("place_scarecrow_at_falador_farm", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 14),
				varpBit("kill_mogre", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 15),
				varpBit("visit_port_sarim_rat_pits", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 16),
				varpBit("grapple_north_falador_wall", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 17),
				varpBit("pickpocket_falador_guard", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 18),
				varpBit("pray_at_guthix_altar_in_initiate_armour", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 20),
				varpBit("mine_gold_at_crafting_guild", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 21),
				varpBit("squeeze_through_dwarven_mine_crevice", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 22),
				varpBit("chop_and_burn_willow_in_taverley", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 23),
				varpBit("weave_basket_at_falador_farm", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 24),
				varpBit("teleport_to_falador", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 25)
			),
			tier("hard", VarbitID.FALADOR_DIARY_HARD_COMPLETE, VarbitID.FALADOR_HARD_COUNT,
				varpBit("craft_140_mind_runes", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 26),
				varpBit("change_family_crest_to_saradomin", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 27),
				varpBit("kill_giant_mole", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 28),
				varpBit("kill_skeletal_wyvern", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 29),
				varpBit("complete_falador_rooftop_lap", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 30),
				varpBit("enter_mining_guild_with_prospector_helmet", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY, 31),
				varpBit("kill_blue_dragon_under_heroes_guild", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 0),
				varpBit("crack_rogues_den_wall_safe", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 1),
				varpBit("recharge_prayer_in_port_sarim_in_proselyte_armour", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 2),
				varpBit("enter_warriors_guild", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 3),
				varpBit("equip_dwarven_helmet_in_dwarven_mines", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 4)
			),
			tier("elite", VarbitID.FALADOR_DIARY_ELITE_COMPLETE, VarbitID.FALADOR_ELITE_COUNT,
				varpBit("craft_252_air_runes", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 5),
				varpBit("buy_white_2h_sword", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 6),
				varpBit("dig_up_3_magic_roots", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 7),
				varpBit("perform_cape_emote_on_falador_castle", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 8),
				varpBit("jump_over_strange_floor", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 9),
				varpBit("mix_saradomin_brew_in_falador_east_bank", VarPlayerID.FALADOR_ACHIEVEMENT_DIARY2, 10)
			)
		);
	}
}
