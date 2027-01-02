package com.dzwnk.exporter.datasets.diary;

import static com.dzwnk.exporter.datasets.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Optional;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.TreeEntry;
import com.dzwnk.exporter.tree.varbit.VarbitNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/** Easy, medium and hard use one varbit per task. The other diaries use one varp bit per task. */
public class KaramjaDiary extends TreeBranch {
	public KaramjaDiary() {
		super(
			karamjaTier("easy", VarbitID.ATJUN_EASY_DONE, VarbitID.KARAMJA_EASY_COUNT,
				varbitAtLeast("pick_5_bananas", VarbitID.ATJUN_EASY_BANANA, 5),
				varbitFlag("swing_to_moss_giant_island", VarbitID.ATJUN_EASY_SWING),
				varbitFlag("mine_gold", VarbitID.ATJUN_EASY_GOLD),
				varbitFlag("travel_to_port_sarim", VarbitID.ATJUN_EASY_BOAT_SARIM),
				varbitFlag("travel_to_ardougne", VarbitID.ATJUN_EASY_BOAT_ARDY),
				varbitFlag("explore_cairn_isle", VarbitID.ATJUN_EASY_CAIRN),
				varbitFlag("fish_north_of_banana_plantation", VarbitID.ATJUN_EASY_FISHING),
				varbitAtLeast("collect_5_seaweed", VarbitID.ATJUN_EASY_SEAWEED, 5),
				varbitFlag("attempt_fight_pits_or_fight_cave", VarbitID.ATJUN_EASY_TZHAAR),
				varbitFlag("kill_jogre_in_pothole_dungeon", VarbitID.ATJUN_EASY_JOGRE)
			),
			karamjaTier("medium", VarbitID.ATJUN_MED_DONE, VarbitID.KARAMJA_MED_COUNT,
				varbitFlag("claim_agility_arena_ticket", VarbitID.ATJUN_MED_AGILITY),
				varbitFlag("find_hidden_wall_under_volcano", VarbitID.ATJUN_MED_VOLCANO),
				varbitFlag("visit_crandor", VarbitID.ATJUN_MED_CRANDOR),
				varbitFlag("use_cart_service", VarbitID.ATJUN_MED_CART),
				varbitFlag("earn_full_tai_bwo_wannai_favour", VarbitID.ATJUN_MED_CLEANUP),
				varbitFlag("cook_spider_on_stick", VarbitID.ATJUN_MED_SPIDER),
				varbitFlag("mine_red_topaz", VarbitID.ATJUN_MED_TOPAZ),
				varbitFlag("chop_teak", VarbitID.ATJUN_MED_TEAK),
				varbitFlag("chop_mahogany", VarbitID.ATJUN_MED_MAHOGANY),
				varbitFlag("catch_karambwan", VarbitID.ATJUN_MED_KARAMBWAN),
				varbitFlag("exchange_gems_for_machete", VarbitID.ATJUN_MED_MACHETTE),
				varbitFlag("travel_to_karamja_by_glider", VarbitID.ATJUN_MED_GLIDER),
				varbitFlag("grow_fruit_tree_near_brimhaven", VarbitID.ATJUN_MED_FARMING),
				varbitFlag("catch_horned_graahk", VarbitID.ATJUN_MED_GRAAHK),
				varbitFlag("chop_brimhaven_dungeon_vines", VarbitID.ATJUN_MED_SHILO_VINES),
				varbitFlag("cross_brimhaven_dungeon_lava", VarbitID.ATJUN_MED_SHILO_LAVA),
				varbitFlag("climb_brimhaven_dungeon_stairs", VarbitID.ATJUN_MED_SHILO_STAIRS),
				varbitFlag("travel_to_port_khazard", VarbitID.ATJUN_MED_KHAZARD),
				varbitFlag("charter_ship_from_shipyard", VarbitID.ATJUN_MED_CHARTER)
			),
			karamjaTier("hard", VarbitID.ATJUN_HARD_DONE, VarbitID.KARAMJA_HARD_COUNT,
				varbitFlag("become_fight_pits_champion", VarbitID.ATJUN_HARD_FIGHTPITS),
				varbitFlag("kill_ket_zek", VarbitID.ATJUN_HARD_FIGHTCAVE),
				varbitFlag("eat_oomlie_wrap", VarbitID.ATJUN_HARD_OOMLIE),
				varbitFlag("craft_nature_runes", VarbitID.ATJUN_HARD_NATURE),
				varbitFlag("cook_karambwan_thoroughly", VarbitID.ATJUN_HARD_KARAMBWAN),
				varbitFlag("kill_deathwing", VarbitID.ATJUN_HARD_DEATHWING),
				varbitFlag("use_crossbow_shortcut", VarbitID.ATJUN_HARD_XBOW),
				varbitAtLeast("collect_5_palm_leaves", VarbitID.ATJUN_HARD_PALM, 5),
				varbitFlag("get_slayer_task_from_duradel", VarbitID.ATJUN_HARD_DURADEL),
				varbitFlag("kill_metal_dragon", VarbitID.ATJUN_HARD_DRAGON)
			),
			tier("elite", VarbitID.KARAMJA_DIARY_ELITE_COMPLETE, VarbitID.KARAMJA_ELITE_COUNT,
				varpBit("craft_56_nature_runes", VarPlayerID.ATJUN_TASKS_4, 1),
				varpBit("equip_fire_or_infernal_cape", VarPlayerID.ATJUN_TASKS_4, 2),
				varpBit("check_palm_tree_in_brimhaven", VarPlayerID.ATJUN_TASKS_4, 3),
				varpBit("make_antivenom_in_horse_shoe_mine", VarPlayerID.ATJUN_TASKS_4, 4),
				varpBit("check_calquat_tree", VarPlayerID.ATJUN_TASKS_4, 5)
			)
		);
	}

	private static TreeEntry karamjaTier(final String tag, final @Varbit int complete, final @Varbit int count, final TreeEntry... tasks) {
		return tier(tag, new KaramjaCompleteNode(complete), count, tasks);
	}

	/** Karamja's easy, medium and hard varbits are 1 once the diary is started and 2 when every task is done. */
	private static class KaramjaCompleteNode extends VarbitNode {
		private static final int ALL_TASKS_DONE = 2;

		public KaramjaCompleteNode(final @Varbit int varbit) {
			super(varbit);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return Optional.of(new JsonPrimitive(client.getVarbitValue(varbit) == ALL_TASKS_DONE));
		}
	}
}
