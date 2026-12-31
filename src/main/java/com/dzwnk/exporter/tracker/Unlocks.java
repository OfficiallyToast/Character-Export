package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;
import com.dzwnk.exporter.tree.TreeBranch;

import net.runelite.api.gameval.VarbitID;

public class Unlocks {
	public static TreeBranch createTree() {
		return new TreeBranch(
			branch("travel",
				varbitFlag("cis_fairyring", VarbitID.ZEAH_FAIRYRING_CIS_UNLOCKED),
				varbitFlag("zeah", VarbitID.ZEAH_TELEPORT_UNLOCKED),
				varbitFlag("slepe", VarbitID.SLEPE_TELEPORT_UNLOCKED)
			),
			branch("respawn",
				varbitFlag("edgeville", VarbitID.EDGEVILLE_SPAWN_UNLOCKED),
				varbitFlag("wilderness", VarbitID.WILDERNESS_SPAWN_UNLOCKED)
			),
			branch("skills",
				branch("magic", 
					varbitFlag("arceuus", VarbitID.ARCEUUS_SPELLBOOK_UNLOCKED),
					varbitFlag("fertile_soil", VarbitID.FOSSIL_MINE_UNLOCKED_ULTRAFERTILESOIL),
					varbitFlag("air_mote", VarbitID.TFA_MOTE_AIR_UNLOCKED),
					varbitFlag("water_mote", VarbitID.TFA_MOTE_WATER_UNLOCKED),
					varbitFlag("earth_mote", VarbitID.TFA_MOTE_EARTH_UNLOCKED),
					varbitFlag("fire_mote", VarbitID.TFA_MOTE_FIRE_UNLOCKED)
				),
				branch("prayer",
					varbitFlag("rigour", VarbitID.PRAYER_RIGOUR_UNLOCKED),
					varbitFlag("augury", VarbitID.PRAYER_AUGURY_UNLOCKED),
					varbitFlag("preserve", VarbitID.PRAYER_PRESERVE_UNLOCKED),
					varbitFlag("deadeye", VarbitID.PRAYER_DEADEYE_UNLOCKED),
					varbitFlag("mystic_vigour", VarbitID.PRAYER_MYSTIC_VIGOUR_UNLOCKED),
					varbitFlag("zeal", VarbitID.PRAYER_ZEAL_UNLOCKED)
				),
				branch("herblore",
					varbitFlag("super_antifire", VarbitID.SUPER_ANTIFIRE_UNLOCKED)
				),
				branch("slayer",
					branch("unlock",
						varbitFlag("gargoyle_smasher", VarbitID.SLAYER_AUTOKILL_GARGOYLES),
						varbitFlag("slug_salter", VarbitID.SLAYER_AUTOKILL_ROCKSLUGS),
						varbitFlag("reptile_freezer", VarbitID.SLAYER_AUTOKILL_DESERTLIZARDS),
						varbitFlag("shroom_sprayer", VarbitID.SLAYER_AUTOKILL_ZYGOMITES),
						varbitFlag("malevolent_masquerade", VarbitID.SLAYER_HELM_UNLOCKED),
						varbitFlag("ring_bling", VarbitID.SLAYER_RING_UNLOCKED),
						varbitFlag("broader_fletching", VarbitID.SLAYER_AMMO_UNLOCKED),
						varbitFlag("seeing_red", VarbitID.SLAYER_UNLOCK_REDDRAGONS),
						varbitFlag("watch_the_birdie", VarbitID.SLAYER_UNLOCK_AVIANSIES),
						varbitFlag("hot_stuff", VarbitID.SLAYER_UNLOCK_TZHAAR),
						varbitFlag("like_a_boss", VarbitID.SLAYER_UNLOCK_BOSSES),
						varbitFlag("reptile_got_ripped", VarbitID.SLAYER_UNLOCK_LIZARDMEN),
						varbitFlag("bigger_and_badder", VarbitID.SLAYER_UNLOCK_SUPERIORMOBS),
						varbitFlag("duly_noted", VarbitID.SLAYER_UNLOCK_NOTEDMITHRILBARS),
						varbitFlag("stop_the_wyvern", VarbitID.SLAYER_UNLOCK_FOSSILWYVERNBLOCK),
						varbitFlag("double_trouble", VarbitID.SLAYER_UNLOCK_GROTESQUEKILLS),
						varbitFlag("basilocked", VarbitID.SLAYER_UNLOCK_BASILISK),
						varbitFlag("actual_vampyre_slayer", VarbitID.SLAYER_UNLOCK_VAMPYRES),
						varbitFlag("task_storage", VarbitID.SLAYER_UNLOCK_STORAGE),
						varbitFlag("i_wildy_more_slayer", VarbitID.SLAYER_UNLOCK_WILDY_EXTRATASKS),
						varbitFlag("warped_reality", VarbitID.SLAYER_UNLOCK_WARPED_CREATURES),
						varbitFlag("lured_in", VarbitID.SLAYER_UNLOCK_AQUANITES),
						varbitFlag("wings_spread", VarbitID.SLAYER_UNLOCK_GRYPHONS),
						varbitFlag("chance_of_heavy_frost", VarbitID.SLAYER_WEIGHTED_LONGER_FROST_DRAGONS)
					),
					branch("extend",
						varbitFlag("need_more_darkness", VarbitID.SLAYER_LONGER_DARKBEASTS),
						varbitFlag("ankou_very_much", VarbitID.SLAYER_LONGER_ANKOU),
						varbitFlag("suq_a_nother_one", VarbitID.SLAYER_LONGER_SUQAH),
						varbitFlag("fire_and_darkness", VarbitID.SLAYER_LONGER_BLACKDRAGONS),
						varbitFlag("pedal_to_the_metals", VarbitID.SLAYER_LONGER_METALDRAGONS),
						varbitFlag("spiritual_fervour", VarbitID.SLAYER_LONGER_SPIRITUALGWD),
						varbitFlag("birds_of_a_feather", VarbitID.SLAYER_LONGER_AVIANSIES),
						varbitFlag("greater_challenge", VarbitID.SLAYER_LONGER_GREATERDEMONS),
						varbitFlag("its_dark_in_here", VarbitID.SLAYER_LONGER_BLACKDEMONS),
						varbitFlag("bleed_me_dry", VarbitID.SLAYER_LONGER_BLOODVELD),
						varbitFlag("smell_ya_later", VarbitID.SLAYER_LONGER_ABERRANTSPECTRES),
						varbitFlag("horrorific", VarbitID.SLAYER_LONGER_CAVEHORRORS),
						varbitFlag("to_dust_you_shall_return", VarbitID.SLAYER_LONGER_DUSTDEVILS),
						varbitFlag("wyver_nother_one", VarbitID.SLAYER_LONGER_SKELETALWYVERNS),
						varbitFlag("get_smashed", VarbitID.SLAYER_LONGER_GARGOYLES),
						varbitFlag("nechs_please", VarbitID.SLAYER_LONGER_NECHRYAEL),
						varbitFlag("augment_my_abbies", VarbitID.SLAYER_LONGER_ABYSSALDEMONS),
						varbitFlag("krack_on", VarbitID.SLAYER_LONGER_CAVEKRAKEN),
						varbitFlag("get_scabaright_on_it", VarbitID.SLAYER_LONGER_SCABARITES),
						varbitFlag("wyver_nother_two", VarbitID.SLAYER_LONGER_FOSSILWYVERNS),
						varbitFlag("basilonger", VarbitID.SLAYER_LONGER_BASILISK),
						varbitFlag("more_at_stake", VarbitID.SLAYER_LONGER_VAMPYRES),
						varbitFlag("revenenenenenants", VarbitID.SLAYER_LONGER_REVENANTS),
						varbitFlag("more_eyes_than_sense", VarbitID.SLAYER_LONGER_ARAXYTES),
						varbitFlag("un_restraining_order", VarbitID.SLAYER_LONGER_CUSTODIANS),
						varbitFlag("can_of_wyrms", VarbitID.SLAYER_LONGER_WYRMS),
						varbitFlag("lets_stay_all_aquanite", VarbitID.SLAYER_LONGER_AQUANITES),
						varbitFlag("gryphon_and_on", VarbitID.SLAYER_UNLOCK_LONGER_GRYPHON),
						varbitFlag("i_see_dragons", VarbitID.SLAYER_UNLOCK_LONGER_FROST_DRAGONS)
					),
					branch("cosmetics",
						varbitFlag("twisted_vision", VarbitID.SLAYER_UNLOCK_HELM_TWISTED),
						varbitFlag("king_black_bonnet", VarbitID.SLAYER_UNLOCK_HELM_BLACK),
						varbitFlag("kalphite_khat", VarbitID.SLAYER_UNLOCK_HELM_GREEN),
						varbitFlag("unholy_helmet", VarbitID.SLAYER_UNLOCK_HELM_RED),
						varbitFlag("dark_mantle", VarbitID.SLAYER_UNLOCK_HELM_PURPLE),
						varbitFlag("undead_head", VarbitID.SLAYER_UNLOCK_HELM_TURQUOISE),
						varbitFlag("use_more_head", VarbitID.SLAYER_UNLOCK_HELM_HYDRA),
						varbitFlag("eye_see_you", VarbitID.SLAYER_UNLOCK_HELM_ARAXYTE),
						varbitFlag("absolutely_slayin", VarbitID.SLAYER_UNLOCK_HELM_HOODED),
						varbitFlag("oath_breaker", VarbitID.SLAYER_UNLOCK_HELM_LEAGUE_6)
					)
				),
				branch("sailing",
					varbitFlag("salvaging_station_schematic", VarbitID.LOST_SCHEMATIC_CHINCHOMPA_UNLOCKED),
					varbitFlag("gale_catcher_schematic", VarbitID.LOST_SCHEMATIC_ANGLERS_UNLOCKED),
					varbitFlag("rosewood_hull_schematic", VarbitID.LOST_SCHEMATIC_SHIMMERING_UNLOCKED),
					varbitFlag("rosewood_cargo_hold_schematic", VarbitID.LOST_SCHEMATIC_CROWNJEWEL_UNLOCKED),
					varbitFlag("dragon_helm_hold_schematic", VarbitID.LOST_SCHEMATIC_SUNBLEAK_UNLOCKED),
					varbitFlag("dragon_salvaging_hook_schematic", VarbitID.LOST_SCHEMATIC_LLEDRITH_UNLOCKED),
					varbitFlag("eternal_brazier_schematic", VarbitID.LOST_SCHEMATIC_BUCCANEERS_UNLOCKED),
					varbitFlag("dragon_cannon_schematic", VarbitID.LOST_SCHEMATIC_DEEPFIN_UNLOCKED),
					varbitFlag("rosewood_and_cotton_sails_schematic", VarbitID.LOST_SCHEMATIC_BRITTLE_UNLOCKED),
					varbitFlag("dragon_keel_schematic", VarbitID.LOST_SCHEMATIC_GRIMSTONE_UNLOCKED)
				)
			),
			branch("minigames",
				branch("mastering_mixology",
					varbitFlag("potion_storage", VarbitID.MM_POTION_STORAGE_UNLOCKED)
				),
				branch("volcanic_mine",
					varbitFlag("more_water", VarbitID.FOSSIL_MINE_UNLOCKED_MOREWATER)
				),
				branch("tithe_farm",
					varbitFlag("auto_weed", VarbitID.FARMING_BLOCKWEEDS)
				),
				branch("guardians_of_the_rift",
					varbitFlag("needle", VarbitID.GOTR_UNLOCKED_NEEDLE)
				),
				branch("giants_foundry",
					varbitFlag("stiletto_forte", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_RICASSO_7),
					varbitFlag("defender_base", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_RICASSO_8),
					varbitFlag("juggernaut_forte", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_RICASSO_9),
					varbitFlag("chopper_forte", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_RICASSO_10),
					varbitFlag("spiker", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_RICASSO_11),
					varbitFlag("flamberge_blade", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_BLADE_7),
					varbitFlag("serpent_blade", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_BLADE_8),
					varbitFlag("claymore_blade", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_BLADE_9),
					varbitFlag("fleur_de_blade", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_BLADE_10),
					varbitFlag("choppa", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_BLADE_11),
					varbitFlag("corrupted_point", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_TIP_7),
					varbitFlag("defenders_tip", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_TIP_8),
					varbitFlag("serrated_tip", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_TIP_9),
					varbitFlag("needle_point", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_TIP_10),
					varbitFlag("the_point", VarbitID.GIANTS_FOUNDRY_UNLOCKED_MOULD_TIP_11)
				),
				branch("motherlode_mine",
					varbitFlag("bigger_sack", VarbitID.MOTHERLODE_BIGGERSACK)
				)
			)
		);
	}
}
