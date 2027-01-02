package com.dzwnk.exporter.datasets.diary;

import static com.dzwnk.exporter.datasets.diary.DiaryTier.tier;
import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Optional;
import java.util.Set;

import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.composite.CompositeNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class DesertDiary extends TreeBranch {
	public DesertDiary() {
		super(
			tier("easy", VarbitID.DESERT_DIARY_EASY_COMPLETE, VarbitID.DESERT_EASY_COUNT,
				varpBit("catch_golden_warbler", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 1),
				varpBit("mine_5_clay", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 2),
				varpBit("enter_kalphite_hive", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 3),
				varpBit("enter_desert_in_desert_robes", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 4),
				varpBit("kill_vulture", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 5),
				varpBit("clean_herb_with_nardah_herbalist", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 6),
				varpBit("collect_5_potato_cactus", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 7),
				varpBit("sell_artefacts_to_simon_templeton", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 8),
				varpBit("open_pyramid_plunder_sarcophagus", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 9),
				varpBit("cut_cactus_to_fill_waterskin", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 10),
				varpBit("travel_to_pollnivneach_by_magic_carpet", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 11)
			),
			tier("medium", VarbitID.DESERT_DIARY_MEDIUM_COMPLETE, VarbitID.DESERT_MED_COUNT,
				varpBit("climb_agility_pyramid", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 12),
				varpBit("kill_desert_lizard", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 13),
				varpBit("catch_orange_salamander", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 14),
				varpBit("steal_desert_phoenix_feather", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 15),
				varpBit("travel_to_uzer_by_magic_carpet", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 16),
				varpBit("travel_to_desert_by_eagle", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 17),
				varpBit("pray_at_elidinis_statuette", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 18),
				varpBit("make_combat_potion_in_desert", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 19),
				varpBit("teleport_to_enakhras_temple", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 20),
				varpBit("visit_genie", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 21),
				entry("teleport_to_pollnivneach", new PollnivneachTeleportNode()),
				varpBit("chop_teak_near_uzer", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 23)
			),
			tier("hard", VarbitID.DESERT_DIARY_HARD_COMPLETE, VarbitID.DESERT_HARD_COUNT,
				varpBit("knock_out_and_pickpocket_menaphite_thug", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 24),
				varpBit("mine_granite", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 25),
				varpBit("refill_waterskins_with_lunar_magic", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 26),
				varpBit("kill_kalphite_queen", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 27),
				varpBit("complete_pollnivneach_rooftop_lap", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 28),
				varpBit("kill_dust_devil_with_slayer_helmet", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 29),
				varpBit("activate_ancient_magicks", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 30),
				varpBit("kill_locust_rider_with_keris", VarPlayerID.DESERT_ACHIEVEMENT_DIARY, 31),
				varpBit("burn_yew_on_nardah_mayors_balcony", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 0),
				varpBit("smith_mithril_platebody_in_nardah", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 1)
			),
			tier("elite", VarbitID.DESERT_DIARY_ELITE_COMPLETE, VarbitID.DESERT_ELITE_COUNT,
				varpBit("bake_wild_pie_in_nardah", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 2),
				varpBit("cast_ice_barrage_in_desert", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 4),
				varpBit("fletch_dragon_darts_at_bedabin_camp", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 5),
				varpBit("talk_to_kalphite_queen_head", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 6),
				varpBit("steal_from_grand_gold_chest", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 7),
				varpBit("restore_85_prayer_in_sophanem", VarPlayerID.DESERT_ACHIEVEMENT_DIARY2, 8)
			)
		);
	}

	/** Ironmen do this task with the house portal instead of a tablet, which the game stores separately. */
	private static class PollnivneachTeleportNode extends CompositeNode {
		private static final int TABLET_VARP = VarPlayerID.DESERT_ACHIEVEMENT_DIARY;
		private static final int TABLET_BIT = 22;
		private static final int PORTAL_VARP = VarPlayerID.DESERT_ACHIEVEMENT_DIARY2;
		private static final int PORTAL_BIT = 9;

		public PollnivneachTeleportNode() {
			super(Set.of(), Set.of(TABLET_VARP, PORTAL_VARP));
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			boolean usedTablet = (client.getVarpValue(TABLET_VARP) >> TABLET_BIT & 1) == 1;
			boolean usedPortal = (client.getVarpValue(PORTAL_VARP) >> PORTAL_BIT & 1) == 1;
			return Optional.of(new JsonPrimitive(usedTablet || usedPortal));
		}
	}
}
