package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Optional;
import java.util.Set;

import com.dzwnk.exporter.runelite.GameDataWrapper;
import com.dzwnk.exporter.tree.composite.CompositeNode;
import com.dzwnk.exporter.tree.varbit.VarbitNumberNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.EnumID;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

public class Storage extends Dataset {
	public Storage() {
		super("storage",
				varbitNumber("blast_furnace_coffer", VarbitID.BLAST_FURNACE_COFFER),
				branch("potion_storage", 
					varpNumber("vials", VarPlayerID.POTIONSTORE_VIALS),
					branch("potions",
						varpNumber("agility_potion", VarPlayerID.POTIONSTORE_AGILITY_POTION),
						varpNumber("ancient_brew", VarPlayerID.POTIONSTORE_ANCIENT_BREW),
						varpNumber("anti_venom", VarPlayerID.POTIONSTORE_ANTI_VENOM),
						varpNumber("anti_venom_plus", VarPlayerID.POTIONSTORE_ANTI_VENOM_P),
						varpNumber("antidote_plus", VarPlayerID.POTIONSTORE_ANTIDOTE_P),
						varpNumber("antidote_plus_plus", VarPlayerID.POTIONSTORE_ANTIDOTE_PP),
						varpNumber("antifire_potion", VarPlayerID.POTIONSTORE_ANTIFIRE_POTION),
						varpNumber("antipoison", VarPlayerID.POTIONSTORE_ANTIPOISON),
						varpNumber("armadyl_brew", VarPlayerID.POTIONSTORE_ARMADYLBREW_POTION),
						varpNumber("attack_potion", VarPlayerID.POTIONSTORE_ATTACK_POTION),
						varpNumber("bastion_potion", VarPlayerID.POTIONSTORE_BASTION_POTION),
						varpNumber("battlemage_potion", VarPlayerID.POTIONSTORE_BATTLEMAGE_POTION),
						varpNumber("blighted_super_restore", VarPlayerID.POTIONSTORE_BLIGHTED_2RESTORE_POTION),
						varpNumber("combat_potion", VarPlayerID.POTIONSTORE_COMBAT_POTION),
						varpNumber("compost_potion", VarPlayerID.POTIONSTORE_COMPOST_POTION),
						varpNumber("defence_potion", VarPlayerID.POTIONSTORE_DEFENCE_POTION),
						varpNumber("divine_bastion_potion", VarPlayerID.POTIONSTORE_DIVINE_BASTION_POTION),
						varpNumber("divine_battlemage_potion", VarPlayerID.POTIONSTORE_DIVINE_BATTLEMAGE_POTION),
						varpNumber("divine_magic_potion", VarPlayerID.POTIONSTORE_DIVINE_MAGIC_POTION),
						varpNumber("divine_ranging_potion", VarPlayerID.POTIONSTORE_DIVINE_RANGING_POTION),
						varpNumber("divine_super_attack_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_ATTACK_POTION),
						varpNumber("divine_super_combat_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_COMBAT_POTION),
						varpNumber("divine_super_defence_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_DEFENCE_POTION),
						varpNumber("divine_super_strength_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_STRENGTH_POTION),
						varpNumber("energy_potion", VarPlayerID.POTIONSTORE_ENERGY_POTION),
						varpNumber("extended_anti_venom_plus", VarPlayerID.POTIONSTORE_EXTENDED_ANTIVENOMPLUS_POTION),
						varpNumber("extended_antifire", VarPlayerID.POTIONSTORE_EXTENDED_ANTIFIRE_POTION),
						varpNumber("extended_stamina_potion", VarPlayerID.POTIONSTORE_EXTENDED_STAMINA_POTION),
						varpNumber("extended_super_antifire", VarPlayerID.POTIONSTORE_EXTENDED_SUPER_ANTIFIRE_POTION),
						varpNumber("extreme_energy_potion", VarPlayerID.POTIONSTORE_EXTREME_ENERGY_POTION),
						varpNumber("fishing_potion", VarPlayerID.POTIONSTORE_FISHING_POTION),
						varpNumber("forgotten_brew", VarPlayerID.POTIONSTORE_FORGOTTENBREW_POTION),
						varpNumber("goading_potion", VarPlayerID.POTIONSTORE_GOADING_POTION),
						varpNumber("guthix_balance", VarPlayerID.POTIONSTORE_GUTHIX_BALANCE_POTION),
						varpNumber("hunter_potion", VarPlayerID.POTIONSTORE_HUNTER_POTION),
						varpNumber("magic_essence", VarPlayerID.POTIONSTORE_MAGICESSENCE_POTION),
						varpNumber("magic_potion", VarPlayerID.POTIONSTORE_MAGIC_POTION),
						varpNumber("menaphite_remedy", VarPlayerID.POTIONSTORE_MENAPHITEREMEDY_POTION),
						varpNumber("prayer_potion", VarPlayerID.POTIONSTORE_PRAYER_POTION),
						varpNumber("prayer_regeneration_potion", VarPlayerID.POTIONSTORE_PRAYER_REGENERATION_POTION),
						varpNumber("ranging_potion", VarPlayerID.POTIONSTORE_RANGING_POTION),
						varpNumber("relicyms_balm", VarPlayerID.POTIONSTORE_RELICYMSBALM_POTION),
						varpNumber("restore_potion", VarPlayerID.POTIONSTORE_RESTORE_POTION),
						varpNumber("sanfew_serum", VarPlayerID.POTIONSTORE_SANFEWSERUM_POTION),
						varpNumber("saradomin_brew", VarPlayerID.POTIONSTORE_SARADOMINBREW_POTION),
						varpNumber("serum_207", VarPlayerID.POTIONSTORE_SERUM207_POTION),
						varpNumber("stamina_potion", VarPlayerID.POTIONSTORE_STAMINA_POTION),
						varpNumber("strength_potion", VarPlayerID.POTIONSTORE_STRENGTH_POTION),
						varpNumber("super_antifire_potion", VarPlayerID.POTIONSTORE_SUPER_ANTIFIRE_POTION),
						varpNumber("super_attack", VarPlayerID.POTIONSTORE_SUPER_ATTACK_POTION),
						varpNumber("super_combat_potion", VarPlayerID.POTIONSTORE_SUPER_COMBAT_POTION),
						varpNumber("super_defence", VarPlayerID.POTIONSTORE_SUPER_DEFENCE_POTION),
						varpNumber("super_energy", VarPlayerID.POTIONSTORE_SUPER_ENERGY_POTION),
						varpNumber("super_fishing_potion", VarPlayerID.POTIONSTORE_SUPER_FISHING_POTION),
						varpNumber("super_hunter_potion", VarPlayerID.POTIONSTORE_SUPER_HUNTER_POTION),
						varpNumber("super_restore", VarPlayerID.POTIONSTORE_SUPER_RESTORE_POTION),
						varpNumber("super_strength", VarPlayerID.POTIONSTORE_SUPER_STRENGTH_POTION),
						varpNumber("superantipoison", VarPlayerID.POTIONSTORE_SUPER_ANTIPOISON_POTION),
						varpNumber("surge_potion", VarPlayerID.POTIONSTORE_SURGE_POTION),
						varpNumber("weapon_poison", VarPlayerID.POTIONSTORE_WEAPON_POISON_POTION),
						varpNumber("weapon_poison_plus", VarPlayerID.POTIONSTORE_WEAPON_POISON_P_POTION),
						varpNumber("weapon_poison_plus_plus", VarPlayerID.POTIONSTORE_WEAPON_POISON_PP_POTION),
						varpNumber("zamorak_brew", VarPlayerID.POTIONSTORE_ZAMORAK_BREW_POTION)
					),
					branch("mixes",
						varpNumber("agility_mix", VarPlayerID.POTIONSTORE_AGILITY_MIX),
						varpNumber("ancient_mix", VarPlayerID.POTIONSTORE_ANCIENT_MIX),
						varpNumber("anti_poison_supermix", VarPlayerID.POTIONSTORE_ANTIPOISON_SUPER_MIX),
						varpNumber("antidote_plus_mix", VarPlayerID.POTIONSTORE_ANTIDOTE_P_MIX),
						varpNumber("antifire_mix", VarPlayerID.POTIONSTORE_ANTIFIRE_MIX),
						varpNumber("antipoison_mix", VarPlayerID.POTIONSTORE_ANTIPOISON_MIX),
						varpNumber("attack_mix", VarPlayerID.POTIONSTORE_ATTACK_MIX),
						varpNumber("combat_mix", VarPlayerID.POTIONSTORE_COMBAT_MIX),
						varpNumber("defence_mix", VarPlayerID.POTIONSTORE_DEFENCE_MIX),
						varpNumber("energy_mix", VarPlayerID.POTIONSTORE_ENERGY_MIX),
						varpNumber("extended_antifire_mix", VarPlayerID.POTIONSTORE_EXTENDED_ANTIFIRE_MIX),
						varpNumber("extended_super_antifire_mix", VarPlayerID.POTIONSTORE_EXTENDED_SUPER_ANTIFIRE_MIX),
						varpNumber("fishing_mix", VarPlayerID.POTIONSTORE_FISHING_MIX),
						varpNumber("hunting_mix", VarPlayerID.POTIONSTORE_HUNTING_MIX),
						varpNumber("magic_essence_mix", VarPlayerID.POTIONSTORE_MAGIC_ESSENCE_MIX),
						varpNumber("magic_mix", VarPlayerID.POTIONSTORE_MAGIC_MIX),
						varpNumber("prayer_mix", VarPlayerID.POTIONSTORE_PRAYER_MIX),
						varpNumber("ranging_mix", VarPlayerID.POTIONSTORE_RANGING_MIX),
						varpNumber("relicyms_mix", VarPlayerID.POTIONSTORE_RELICYMS_MIX),
						varpNumber("restore_mix", VarPlayerID.POTIONSTORE_RESTORE_MIX),
						varpNumber("stamina_mix", VarPlayerID.POTIONSTORE_STAMINA_MIX),
						varpNumber("strength_mix", VarPlayerID.POTIONSTORE_STRENGTH_MIX),
						varpNumber("super_antifire_mix", VarPlayerID.POTIONSTORE_SUPER_ANTIFIRE_MIX),
						varpNumber("super_defence_mix", VarPlayerID.POTIONSTORE_SUPER_DEFENCE_MIX),
						varpNumber("super_energy_mix", VarPlayerID.POTIONSTORE_SUPER_ENERGY_MIX),
						varpNumber("super_restore_mix", VarPlayerID.POTIONSTORE_SUPER_RESTORE_MIX),
						varpNumber("super_strength_mix", VarPlayerID.POTIONSTORE_SUPER_STRENGTH_MIX),
						varpNumber("superattack_mix", VarPlayerID.POTIONSTORE_SUPERATTACK_MIX),
						varpNumber("zamorak_mix", VarPlayerID.POTIONSTORE_ZAMORAK_MIX)
					),
					branch("unf_potions",
						varpNumber("avantoe_potion_unf", VarPlayerID.POTIONSTORE_AVANTOEVIAL),
						varpNumber("cadantine_blood_potion_unf", VarPlayerID.POTIONSTORE_CADANTINE_BLOODVIAL),
						varpNumber("cadantine_potion_unf", VarPlayerID.POTIONSTORE_CADANTINEVIAL),
						varpNumber("dwarf_weed_potion_unf", VarPlayerID.POTIONSTORE_DWARFWEEDVIAL),
						varpNumber("elkhorn_potion_unf", VarPlayerID.POTIONSTORE_ELKHORNVIAL),
						varpNumber("guam_potion_unf", VarPlayerID.POTIONSTORE_GUAMVIAL),
						varpNumber("haemostatic_poultice_unf", VarPlayerID.POTIONSTORE_HAEMOSTATIC_POULTICE),
						varpNumber("harralander_potion_unf", VarPlayerID.POTIONSTORE_HARRALANDERVIAL),
						varpNumber("huasca_potion_unf", VarPlayerID.POTIONSTORE_HUASCAVIAL),
						varpNumber("irit_potion_unf", VarPlayerID.POTIONSTORE_IRITVIAL),
						varpNumber("kwuarm_potion_unf", VarPlayerID.POTIONSTORE_KWUARMVIAL),
						varpNumber("lantadyme_potion_unf", VarPlayerID.POTIONSTORE_LANTADYMEVIAL),
						varpNumber("marrentill_potion_unf", VarPlayerID.POTIONSTORE_MARRENTILLVIAL),
						varpNumber("pillar_potion_unf", VarPlayerID.POTIONSTORE_PILLARVIAL),
						varpNumber("ranarr_potion_unf", VarPlayerID.POTIONSTORE_RANARRVIAL),
						varpNumber("snapdragon_potion_unf", VarPlayerID.POTIONSTORE_SNAPDRAGONVIAL),
						varpNumber("tarromin_potion_unf", VarPlayerID.POTIONSTORE_TARROMINVIAL),
						varpNumber("toadflax_potion_unf", VarPlayerID.POTIONSTORE_TOADFLAXVIAL),
						varpNumber("torstol_potion_unf", VarPlayerID.POTIONSTORE_TORSTOLVIAL),
						varpNumber("umbral_potion_unf", VarPlayerID.POTIONSTORE_UMBRALVIAL)
					)
				),
				branch("tool_leprechaun",
						entry("rake", new SplitCountNode(VarbitID.FARMING_TOOLS_RAKE, VarbitID.FARMING_TOOLS_EXTRARAKES, 2)),
						entry("seed_dibber", new SplitCountNode(VarbitID.FARMING_TOOLS_DIBBER, VarbitID.FARMING_TOOLS_EXTRADIBBERS, 2)),
						entry("spade", new SplitCountNode(VarbitID.FARMING_TOOLS_SPADE, VarbitID.FARMING_TOOLS_EXTRASPADES, 2)),
						entry("secateurs", new SplitCountNode(VarbitID.FARMING_TOOLS_SECATEURS, VarbitID.FARMING_TOOLS_EXTRASECATEURS, 2)),
						varbitFlag("secateurs_are_magic", VarbitID.FARMING_TOOLS_FAIRYSECATEURS),
						entry("gardening_trowel", new SplitCountNode(VarbitID.FARMING_TOOLS_TROWEL, VarbitID.FARMING_TOOLS_EXTRATROWELS, 2)),
						entry("watering_can", new WateringCanNode()),
						entry("bucket", new BucketCountNode()),
						entry("compost", new SplitCountNode(VarbitID.FARMING_TOOLS_COMPOST, VarbitID.FARMING_TOOLS_EXTRACOMPOST, 256)),
						entry("supercompost", new SplitCountNode(VarbitID.FARMING_TOOLS_SUPERCOMPOST,VarbitID.FARMING_TOOLS_EXTRASUPERCOMPOST, 256)),
						varbitNumber("ultracompost", VarbitID.FARMING_TOOLS_ULTRACOMPOST),
						varbitNumber("plant_cure", VarbitID.FARMING_TOOLS_PLANTCURE),
						entry("bottomless_bucket_type", new BottomlessBucketNode()),
						varbitNumber("bottomless_bucket_quantity", VarbitID.FARMING_TOOLS_BOTTOMLESS_BUCKET_QUANTITY)),
				array("rune_pouch",
						new RunePouchSlotNode(VarbitID.RUNE_POUCH_TYPE_1, VarbitID.RUNE_POUCH_QUANTITY_1),
						new RunePouchSlotNode(VarbitID.RUNE_POUCH_TYPE_2, VarbitID.RUNE_POUCH_QUANTITY_2),
						new RunePouchSlotNode(VarbitID.RUNE_POUCH_TYPE_3, VarbitID.RUNE_POUCH_QUANTITY_3),
						new RunePouchSlotNode(VarbitID.RUNE_POUCH_TYPE_4, VarbitID.RUNE_POUCH_QUANTITY_4),
						new RunePouchSlotNode(VarbitID.RUNE_POUCH_TYPE_5, VarbitID.RUNE_POUCH_QUANTITY_5),
						new RunePouchSlotNode(VarbitID.RUNE_POUCH_TYPE_6, VarbitID.RUNE_POUCH_QUANTITY_6)),
				branch("essence_pouches",
						varbitNumber("small", VarbitID.SMALL_ESSENCE_POUCH),
						varbitNumber("medium", VarbitID.MEDIUM_ESSENCE_POUCH),
						varbitNumber("large", VarbitID.LARGE_ESSENCE_POUCH),
						varbitNumber("giant", VarbitID.GIANT_ESSENCE_POUCH),
						varbitNumber("colossal", VarbitID.COLOSSAL_ESSENCE_POUCH)),
				branch("charges",
						varbitNumber("trident_of_the_seas", VarbitID.CHARGES_TRIDENT_OF_THE_SEAS_QUANTITY),
						varbitNumber("dizanas_quiver", VarbitID.CHARGES_DIZANAS_QUIVER_QUANTITY),
						varbitNumber("serpentine_helm", VarbitID.CHARGES_SERPENTINE_HELM_QUANTITY),
						varbitNumber("toxic_staff_of_the_dead", VarbitID.CHARGES_TOXIC_STAFF_OF_THE_DEAD_QUANTITY),
						varbitNumber("bow_of_faerdhinen", VarbitID.CHARGES_BOW_OF_FAERDHINEN_QUANTITY),
						varbitNumber("blade_of_saeldor", VarbitID.CHARGES_BLADE_OF_SAELDOR_QUANTITY),
						varbitNumber("arclight", VarbitID.CHARGES_ARCLIGHT_QUANTITY),
						varbitNumber("wilderness_weapon", VarbitID.CHARGES_WILDERNESS_WEAPON_QUANTITY),
						varbitNumber("bonecrusher", VarbitID.CHARGES_BONECRUSHER_QUANTITY),
						varbitNumber("ash_sanctifier", VarbitID.CHARGES_ASH_SANCTIFIER_QUANTITY),
						varbitNumber("circlet_of_water", VarbitID.CHARGES_CIRCLET_OF_WATER_QUANTITY),
						varbitNumber("bryophytas_staff", VarbitID.CHARGES_BRYOPHYTAS_STAFF_QUANTITY),
						varbitNumber("crystal_armour", VarbitID.CHARGES_CRYSTAL_ARMOUR_QUANTITY),
						varbitNumber("sanguinesti_staff", VarbitID.CHARGES_SANGUINESTI_STAFF_QUANTITY),
						varbitNumber("ring_of_suffering", VarbitID.CHARGES_RING_OF_SUFFERING_QUANTITY),
						varbitNumber("xerics_talisman", VarbitID.CHARGES_XERICS_TALISMAN_QUANTITY),
						varbitNumber("venator_bow", VarbitID.CHARGES_VENATOR_BOW_QUANTITY),
						varbitNumber("toxic_blowpipe", VarbitID.CHARGES_TOXIC_BLOWPIPE_QUANTITY),
						varbitNumber("crystal_tools", VarbitID.CHARGES_CRYSTAL_TOOLS_QUANTITY),
						varbitNumber("blood_fury", VarbitID.CHARGES_BLOOD_FURY_QUANTITY),
						varbitNumber("tome_of_water", VarbitID.CHARGES_TOME_OF_WATER_QUANTITY),
						varbitNumber("tome_of_fire", VarbitID.CHARGES_TOME_OF_FIRE_QUANTITY),
						varbitNumber("ring_of_shadows", VarbitID.CHARGES_RING_OF_SHADOWS_QUANTITY),
						varbitNumber("warped_sceptre", VarbitID.CHARGES_WARPED_SCEPTRE_QUANTITY),
						varbitNumber("tumekens_shadow", VarbitID.CHARGES_TUMEKENS_SHADOW_QUANTITY),
						varbitNumber("echo_boots", VarbitID.CHARGES_ECHO_BOOTS_QUANTITY),
						varbitNumber("soul_bearer", VarbitID.CHARGES_SOUL_BEARER_QUANTITY),
						varbitNumber("tonalztics_of_ralos", VarbitID.CHARGES_TONALZTICS_OF_RALOS_QUANTITY),
						varbitNumber("bracelet_of_ethereum", VarbitID.CHARGES_BRACELET_OF_ETHEREUM_QUANTITY),
						varbitNumber("celestial_ring", VarbitID.CHARGES_CELESTIAL_RING_QUANTITY),
						varbitNumber("trident_of_the_seas_e", VarbitID.CHARGES_TRIDENT_OF_THE_SEAS_E_QUANTITY),
						varbitNumber("tome_of_earth", VarbitID.CHARGES_TOME_OF_EARTH_QUANTITY),
						varbitNumber("crystal_weak", VarbitID.CHARGES_CRYSTAL_WEAK_QUANTITY),
						varbitNumber("alchemists_amulet", VarbitID.CHARGES_ALCHEMISTS_AMULET_QUANTITY),
						varbitNumber("giantsoul_amulet", VarbitID.CHARGES_GIANTSOUL_AMULET_QUANTITY),
						varbitNumber("pendant_of_ates", VarbitID.CHARGES_PENDANT_OF_ATES_QUANTITY),
						varbitNumber("archivists_folio", VarbitID.CHARGES_ARCHIVISTS_FOLIO_QUANTITY),
						varbitNumber("obligator", VarbitID.CHARGES_OBLIGATOR_QUANTITY),
						varbitNumber("zoryas_tome", VarbitID.CHARGES_ZORYAS_TOME_QUANTITY),
						varbitNumber("eye_of_ayak", VarbitID.CHARGES_EYE_OF_AYAK_QUANTITY),
						varbitNumber("sailors_amulet", VarbitID.CHARGES_SAILORS_AMULET_QUANTITY),
						varbitNumber("horn_of_plenty", VarbitID.CHARGES_HORN_OF_PLENTY_QUANTITY),
						varbitNumber("cowbell_amulet", VarbitID.CHARGES_COWBELL_AMULET_QUANTITY)));
	}

	/** A count the game stores in two varbits: base + extra * multiplier. */
	private static class SplitCountNode extends CompositeNode {
		private final int base;
		private final int extra;
		private final int multiplier;

		public SplitCountNode(final @Varbit int base, final @Varbit int extra, final int multiplier) {
			super(Set.of(base, extra), Set.of());
			this.base = base;
			this.extra = extra;
			this.multiplier = multiplier;
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return Optional.of(new JsonPrimitive(client.getVarbitValue(base) + client.getVarbitValue(extra) * multiplier));
		}
	}

	/** Empty buckets are the only count split over three varbits. */
	private static class BucketCountNode extends CompositeNode {
		private static final int VARB_BASE = VarbitID.FARMING_TOOLS_BUCKETS;
		private static final int VARB_EXTRA = VarbitID.FARMING_TOOLS_EXTRABUCKETS;
		private static final int VARB_EXTRA_2 = VarbitID.FARMING_TOOLS_EXTRA2BUCKETS;

		public BucketCountNode() {
			super(Set.of(VARB_BASE, VARB_EXTRA, VARB_EXTRA_2), Set.of());
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			return Optional.of(new JsonPrimitive(client.getVarbitValue(VARB_BASE)
					+ client.getVarbitValue(VARB_EXTRA) * 32
					+ client.getVarbitValue(VARB_EXTRA_2) * 256));
		}
	}

	private static class WateringCanNode extends VarbitNumberNode {
		public WateringCanNode() {
			super(VarbitID.FARMING_TOOLS_WATERINGCAN);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			final int val = client.getVarbitValue(varbit);
			switch(val) {
				case 0:
					return Optional.of(JsonNull.INSTANCE);
				case 1:
				case 2:
				case 3:
				case 4:
				case 5:
				case 6:
				case 7:
				case 8:
				case 9:
					return Optional.of(new JsonPrimitive("Watering can(" + (val - 1) + ")"));
				case 10:
					return Optional.of(new JsonPrimitive("Gricoller's can"));
			}
			return Optional.empty();
		}
	}

	private static class BottomlessBucketNode extends VarbitNumberNode {
		public BottomlessBucketNode() {
			super(VarbitID.FARMING_TOOLS_BOTTOMLESS_BUCKET_TYPE);
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			switch (client.getVarbitValue(varbit)) {
				case 0: // No bucket
					return Optional.of(JsonNull.INSTANCE);
				case 1:
					return Optional.of(new JsonPrimitive("Empty"));
				case 2:
					return Optional.of(new JsonPrimitive("Compost"));
				case 3:
					return Optional.of(new JsonPrimitive("Supercompost"));
				case 4:
					return Optional.of(new JsonPrimitive("Ultracompost"));
				default:
					return Optional.empty();
			}
		}
	}

	private static class RunePouchSlotNode extends CompositeNode {
		private final int type;
		private final int quantity;

		public RunePouchSlotNode(final @Varbit int type, final @Varbit int quantity) {
			super(Set.of(type, quantity), Set.of());
			this.type = type;
			this.quantity = quantity;
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			if (client.getVarbitValue(type) == 0) { // Empty slot
				return Optional.of(JsonNull.INSTANCE);
			}
			JsonObject slot = new JsonObject();
			slot.add("rune", GameDataWrapper.getVarbitValue(client, type)
					.getIntegerFromEnum(EnumID.RUNEPOUCH_RUNE)
					.getItemNameFromItemID()
					.toJson());
			slot.addProperty("quantity", client.getVarbitValue(quantity));
			return Optional.of(slot);
		}
	}
}