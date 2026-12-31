package com.dzwnk.exporter.tracker;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.Set;

import com.dzwnk.exporter.runelite.GameDataWrapper;
import com.dzwnk.exporter.tree.TreeBranch;
import com.dzwnk.exporter.tree.composite.CompositeNode;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.EnumID;
import net.runelite.api.annotations.Varbit;
import net.runelite.api.gameval.VarbitID;

public class Storage {
	public static TreeBranch createTree() {
		return new TreeBranch(
				varbitNumber("blast_furnace_coffer", VarbitID.BLAST_FURNACE_COFFER),
				entry("potion_storage", new PotionStorageNode()),
				branch("tool_leprechaun",
						entry("rake", new SplitCountNode(VarbitID.FARMING_TOOLS_RAKE, VarbitID.FARMING_TOOLS_EXTRARAKES, 2)),
						entry("seed_dibber", new SplitCountNode(VarbitID.FARMING_TOOLS_DIBBER, VarbitID.FARMING_TOOLS_EXTRADIBBERS, 2)),
						entry("spade", new SplitCountNode(VarbitID.FARMING_TOOLS_SPADE, VarbitID.FARMING_TOOLS_EXTRASPADES, 2)),
						entry("secateurs", new SplitCountNode(VarbitID.FARMING_TOOLS_SECATEURS, VarbitID.FARMING_TOOLS_EXTRASECATEURS, 2)),
						varbitFlag("secateurs_are_magic", VarbitID.FARMING_TOOLS_FAIRYSECATEURS),
						entry("gardening_trowel", new SplitCountNode(VarbitID.FARMING_TOOLS_TROWEL, VarbitID.FARMING_TOOLS_EXTRATROWELS, 2)),
						varbitNumber("watering_can", VarbitID.FARMING_TOOLS_WATERINGCAN),
						entry("bucket", new BucketCountNode()),
						entry("compost", new SplitCountNode(VarbitID.FARMING_TOOLS_COMPOST, VarbitID.FARMING_TOOLS_EXTRACOMPOST, 256)),
						entry("supercompost", new SplitCountNode(VarbitID.FARMING_TOOLS_SUPERCOMPOST,VarbitID.FARMING_TOOLS_EXTRASUPERCOMPOST, 256)),
						varbitNumber("ultracompost", VarbitID.FARMING_TOOLS_ULTRACOMPOST),
						varbitNumber("plant_cure", VarbitID.FARMING_TOOLS_PLANTCURE),
						varbitNumber("bottomless_bucket_type", VarbitID.FARMING_TOOLS_BOTTOMLESS_BUCKET_TYPE),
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
		public void update(Client client) {
			updateCache(new JsonPrimitive(client.getVarbitValue(base) + client.getVarbitValue(extra) * multiplier));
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
		public void update(Client client) {
			updateCache(new JsonPrimitive(client.getVarbitValue(VARB_BASE)
					+ client.getVarbitValue(VARB_EXTRA) * 32
					+ client.getVarbitValue(VARB_EXTRA_2) * 256));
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
		public void update(Client client) {
			if (client.getVarbitValue(type) == 0) { // Empty slot
				updateCache(JsonNull.INSTANCE);
				return;
			}
			JsonObject slot = new JsonObject();
			slot.add("rune", GameDataWrapper.getVarbitValue(client, type)
					.getIntegerFromEnum(EnumID.RUNEPOUCH_RUNE)
					.getItemNameFromItemID()
					.toJson());
			slot.addProperty("quantity", client.getVarbitValue(quantity));
			updateCache(slot);
		}
	}
}