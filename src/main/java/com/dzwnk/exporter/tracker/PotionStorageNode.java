package com.dzwnk.exporter.tracker;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import com.dzwnk.exporter.tree.composite.CompositeNode;
import com.google.gson.JsonObject;

import net.runelite.api.Client;
import net.runelite.api.gameval.VarPlayerID;

/** Everything in the bank's potion storage. Null until it has been seen. */
class PotionStorageNode extends CompositeNode {
	/** Counted in doses. */
	private static final Map<String, Integer> POTIONS = new LinkedHashMap<>();
	/** Counted in items. */
	private static final Map<String, Integer> UNFINISHED = new LinkedHashMap<>();

	static {
		POTIONS.put("agility_potion", VarPlayerID.POTIONSTORE_AGILITY_POTION);
		POTIONS.put("ancient_brew", VarPlayerID.POTIONSTORE_ANCIENT_BREW);
		POTIONS.put("anti_venom", VarPlayerID.POTIONSTORE_ANTI_VENOM);
		POTIONS.put("anti_venom_plus", VarPlayerID.POTIONSTORE_ANTI_VENOM_P);
		POTIONS.put("antidote_plus", VarPlayerID.POTIONSTORE_ANTIDOTE_P);
		POTIONS.put("antidote_plus_plus", VarPlayerID.POTIONSTORE_ANTIDOTE_PP);
		POTIONS.put("antifire_potion", VarPlayerID.POTIONSTORE_ANTIFIRE_POTION);
		POTIONS.put("antipoison", VarPlayerID.POTIONSTORE_ANTIPOISON);
		POTIONS.put("armadyl_brew", VarPlayerID.POTIONSTORE_ARMADYLBREW_POTION);
		POTIONS.put("attack_potion", VarPlayerID.POTIONSTORE_ATTACK_POTION);
		POTIONS.put("bastion_potion", VarPlayerID.POTIONSTORE_BASTION_POTION);
		POTIONS.put("battlemage_potion", VarPlayerID.POTIONSTORE_BATTLEMAGE_POTION);
		POTIONS.put("blighted_super_restore", VarPlayerID.POTIONSTORE_BLIGHTED_2RESTORE_POTION);
		POTIONS.put("combat_potion", VarPlayerID.POTIONSTORE_COMBAT_POTION);
		POTIONS.put("compost_potion", VarPlayerID.POTIONSTORE_COMPOST_POTION);
		POTIONS.put("defence_potion", VarPlayerID.POTIONSTORE_DEFENCE_POTION);
		POTIONS.put("divine_bastion_potion", VarPlayerID.POTIONSTORE_DIVINE_BASTION_POTION);
		POTIONS.put("divine_battlemage_potion", VarPlayerID.POTIONSTORE_DIVINE_BATTLEMAGE_POTION);
		POTIONS.put("divine_magic_potion", VarPlayerID.POTIONSTORE_DIVINE_MAGIC_POTION);
		POTIONS.put("divine_ranging_potion", VarPlayerID.POTIONSTORE_DIVINE_RANGING_POTION);
		POTIONS.put("divine_super_attack_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_ATTACK_POTION);
		POTIONS.put("divine_super_combat_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_COMBAT_POTION);
		POTIONS.put("divine_super_defence_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_DEFENCE_POTION);
		POTIONS.put("divine_super_strength_potion", VarPlayerID.POTIONSTORE_DIVINE_SUPER_STRENGTH_POTION);
		POTIONS.put("energy_potion", VarPlayerID.POTIONSTORE_ENERGY_POTION);
		POTIONS.put("extended_anti_venom_plus", VarPlayerID.POTIONSTORE_EXTENDED_ANTIVENOMPLUS_POTION);
		POTIONS.put("extended_antifire", VarPlayerID.POTIONSTORE_EXTENDED_ANTIFIRE_POTION);
		POTIONS.put("extended_stamina_potion", VarPlayerID.POTIONSTORE_EXTENDED_STAMINA_POTION);
		POTIONS.put("extended_super_antifire", VarPlayerID.POTIONSTORE_EXTENDED_SUPER_ANTIFIRE_POTION);
		POTIONS.put("extreme_energy_potion", VarPlayerID.POTIONSTORE_EXTREME_ENERGY_POTION);
		POTIONS.put("fishing_potion", VarPlayerID.POTIONSTORE_FISHING_POTION);
		POTIONS.put("forgotten_brew", VarPlayerID.POTIONSTORE_FORGOTTENBREW_POTION);
		POTIONS.put("goading_potion", VarPlayerID.POTIONSTORE_GOADING_POTION);
		POTIONS.put("guthix_balance", VarPlayerID.POTIONSTORE_GUTHIX_BALANCE_POTION);
		POTIONS.put("hunter_potion", VarPlayerID.POTIONSTORE_HUNTER_POTION);
		POTIONS.put("magic_essence", VarPlayerID.POTIONSTORE_MAGICESSENCE_POTION);
		POTIONS.put("magic_potion", VarPlayerID.POTIONSTORE_MAGIC_POTION);
		POTIONS.put("menaphite_remedy", VarPlayerID.POTIONSTORE_MENAPHITEREMEDY_POTION);
		POTIONS.put("prayer_potion", VarPlayerID.POTIONSTORE_PRAYER_POTION);
		POTIONS.put("prayer_regeneration_potion", VarPlayerID.POTIONSTORE_PRAYER_REGENERATION_POTION);
		POTIONS.put("ranging_potion", VarPlayerID.POTIONSTORE_RANGING_POTION);
		POTIONS.put("relicyms_balm", VarPlayerID.POTIONSTORE_RELICYMSBALM_POTION);
		POTIONS.put("restore_potion", VarPlayerID.POTIONSTORE_RESTORE_POTION);
		POTIONS.put("sanfew_serum", VarPlayerID.POTIONSTORE_SANFEWSERUM_POTION);
		POTIONS.put("saradomin_brew", VarPlayerID.POTIONSTORE_SARADOMINBREW_POTION);
		POTIONS.put("serum_207", VarPlayerID.POTIONSTORE_SERUM207_POTION);
		POTIONS.put("stamina_potion", VarPlayerID.POTIONSTORE_STAMINA_POTION);
		POTIONS.put("strength_potion", VarPlayerID.POTIONSTORE_STRENGTH_POTION);
		POTIONS.put("super_antifire_potion", VarPlayerID.POTIONSTORE_SUPER_ANTIFIRE_POTION);
		POTIONS.put("super_attack", VarPlayerID.POTIONSTORE_SUPER_ATTACK_POTION);
		POTIONS.put("super_combat_potion", VarPlayerID.POTIONSTORE_SUPER_COMBAT_POTION);
		POTIONS.put("super_defence", VarPlayerID.POTIONSTORE_SUPER_DEFENCE_POTION);
		POTIONS.put("super_energy", VarPlayerID.POTIONSTORE_SUPER_ENERGY_POTION);
		POTIONS.put("super_fishing_potion", VarPlayerID.POTIONSTORE_SUPER_FISHING_POTION);
		POTIONS.put("super_hunter_potion", VarPlayerID.POTIONSTORE_SUPER_HUNTER_POTION);
		POTIONS.put("super_restore", VarPlayerID.POTIONSTORE_SUPER_RESTORE_POTION);
		POTIONS.put("super_strength", VarPlayerID.POTIONSTORE_SUPER_STRENGTH_POTION);
		POTIONS.put("superantipoison", VarPlayerID.POTIONSTORE_SUPER_ANTIPOISON_POTION);
		POTIONS.put("surge_potion", VarPlayerID.POTIONSTORE_SURGE_POTION);
		POTIONS.put("weapon_poison", VarPlayerID.POTIONSTORE_WEAPON_POISON_POTION);
		POTIONS.put("weapon_poison_plus", VarPlayerID.POTIONSTORE_WEAPON_POISON_P_POTION);
		POTIONS.put("weapon_poison_plus_plus", VarPlayerID.POTIONSTORE_WEAPON_POISON_PP_POTION);
		POTIONS.put("zamorak_brew", VarPlayerID.POTIONSTORE_ZAMORAK_BREW_POTION);

		// Barbarian mixes
		POTIONS.put("agility_mix", VarPlayerID.POTIONSTORE_AGILITY_MIX);
		POTIONS.put("ancient_mix", VarPlayerID.POTIONSTORE_ANCIENT_MIX);
		POTIONS.put("anti_poison_supermix", VarPlayerID.POTIONSTORE_ANTIPOISON_SUPER_MIX);
		POTIONS.put("antidote_plus_mix", VarPlayerID.POTIONSTORE_ANTIDOTE_P_MIX);
		POTIONS.put("antifire_mix", VarPlayerID.POTIONSTORE_ANTIFIRE_MIX);
		POTIONS.put("antipoison_mix", VarPlayerID.POTIONSTORE_ANTIPOISON_MIX);
		POTIONS.put("attack_mix", VarPlayerID.POTIONSTORE_ATTACK_MIX);
		POTIONS.put("combat_mix", VarPlayerID.POTIONSTORE_COMBAT_MIX);
		POTIONS.put("defence_mix", VarPlayerID.POTIONSTORE_DEFENCE_MIX);
		POTIONS.put("energy_mix", VarPlayerID.POTIONSTORE_ENERGY_MIX);
		POTIONS.put("extended_antifire_mix", VarPlayerID.POTIONSTORE_EXTENDED_ANTIFIRE_MIX);
		POTIONS.put("extended_super_antifire_mix", VarPlayerID.POTIONSTORE_EXTENDED_SUPER_ANTIFIRE_MIX);
		POTIONS.put("fishing_mix", VarPlayerID.POTIONSTORE_FISHING_MIX);
		POTIONS.put("hunting_mix", VarPlayerID.POTIONSTORE_HUNTING_MIX);
		POTIONS.put("magic_essence_mix", VarPlayerID.POTIONSTORE_MAGIC_ESSENCE_MIX);
		POTIONS.put("magic_mix", VarPlayerID.POTIONSTORE_MAGIC_MIX);
		POTIONS.put("prayer_mix", VarPlayerID.POTIONSTORE_PRAYER_MIX);
		POTIONS.put("ranging_mix", VarPlayerID.POTIONSTORE_RANGING_MIX);
		POTIONS.put("relicyms_mix", VarPlayerID.POTIONSTORE_RELICYMS_MIX);
		POTIONS.put("restore_mix", VarPlayerID.POTIONSTORE_RESTORE_MIX);
		POTIONS.put("stamina_mix", VarPlayerID.POTIONSTORE_STAMINA_MIX);
		POTIONS.put("strength_mix", VarPlayerID.POTIONSTORE_STRENGTH_MIX);
		POTIONS.put("super_antifire_mix", VarPlayerID.POTIONSTORE_SUPER_ANTIFIRE_MIX);
		POTIONS.put("super_defence_mix", VarPlayerID.POTIONSTORE_SUPER_DEFENCE_MIX);
		POTIONS.put("super_energy_mix", VarPlayerID.POTIONSTORE_SUPER_ENERGY_MIX);
		POTIONS.put("super_restore_mix", VarPlayerID.POTIONSTORE_SUPER_RESTORE_MIX);
		POTIONS.put("super_strength_mix", VarPlayerID.POTIONSTORE_SUPER_STRENGTH_MIX);
		POTIONS.put("superattack_mix", VarPlayerID.POTIONSTORE_SUPERATTACK_MIX);
		POTIONS.put("zamorak_mix", VarPlayerID.POTIONSTORE_ZAMORAK_MIX);

		UNFINISHED.put("avantoe_potion", VarPlayerID.POTIONSTORE_AVANTOEVIAL);
		UNFINISHED.put("cadantine_blood_potion", VarPlayerID.POTIONSTORE_CADANTINE_BLOODVIAL);
		UNFINISHED.put("cadantine_potion", VarPlayerID.POTIONSTORE_CADANTINEVIAL);
		UNFINISHED.put("dwarf_weed_potion", VarPlayerID.POTIONSTORE_DWARFWEEDVIAL);
		UNFINISHED.put("elkhorn_potion", VarPlayerID.POTIONSTORE_ELKHORNVIAL);
		UNFINISHED.put("guam_potion", VarPlayerID.POTIONSTORE_GUAMVIAL);
		UNFINISHED.put("haemostatic_poultice", VarPlayerID.POTIONSTORE_HAEMOSTATIC_POULTICE);
		UNFINISHED.put("harralander_potion", VarPlayerID.POTIONSTORE_HARRALANDERVIAL);
		UNFINISHED.put("huasca_potion", VarPlayerID.POTIONSTORE_HUASCAVIAL);
		UNFINISHED.put("irit_potion", VarPlayerID.POTIONSTORE_IRITVIAL);
		UNFINISHED.put("kwuarm_potion", VarPlayerID.POTIONSTORE_KWUARMVIAL);
		UNFINISHED.put("lantadyme_potion", VarPlayerID.POTIONSTORE_LANTADYMEVIAL);
		UNFINISHED.put("marrentill_potion", VarPlayerID.POTIONSTORE_MARRENTILLVIAL);
		UNFINISHED.put("pillar_potion", VarPlayerID.POTIONSTORE_PILLARVIAL);
		UNFINISHED.put("ranarr_potion", VarPlayerID.POTIONSTORE_RANARRVIAL);
		UNFINISHED.put("snapdragon_potion", VarPlayerID.POTIONSTORE_SNAPDRAGONVIAL);
		UNFINISHED.put("tarromin_potion", VarPlayerID.POTIONSTORE_TARROMINVIAL);
		UNFINISHED.put("toadflax_potion", VarPlayerID.POTIONSTORE_TOADFLAXVIAL);
		UNFINISHED.put("torstol_potion", VarPlayerID.POTIONSTORE_TORSTOLVIAL);
		UNFINISHED.put("umbral_potion", VarPlayerID.POTIONSTORE_UMBRALVIAL);
	}

	public PotionStorageNode() {
		super(Set.of(), getVarps());
	}

	private static Set<Integer> getVarps() {
		Set<Integer> varps = new HashSet<>(POTIONS.values());
		varps.addAll(UNFINISHED.values());
		varps.add(VarPlayerID.POTIONSTORE_VIALS);
		return varps;
	}

	/** Keeps the saved values while everything is 0, as the game may not send the real ones until the bank is opened. */
	@Override
	public void update(Client client) {
		if (getVarps().stream().anyMatch(varp -> client.getVarpValue(varp) != 0)) {
			readStorage(client);
		}
	}

	/** A change means the real values have arrived, so 0 can be trusted here. */
	@Override
	public void onVarpChange(Client client, int varp) {
		if (varps.contains(varp))
			readStorage(client);
	}

	private void readStorage(Client client) {
		JsonObject storage = new JsonObject();
		storage.addProperty("vials", client.getVarpValue(VarPlayerID.POTIONSTORE_VIALS));
		storage.add("potion_doses", readAll(client, POTIONS));
		storage.add("unfinished_potions", readAll(client, UNFINISHED));
		updateCache(storage);
	}

	private static JsonObject readAll(Client client, Map<String, Integer> varps) {
		JsonObject values = new JsonObject();
		varps.forEach((name, varp) -> values.addProperty(name, client.getVarpValue(varp)));
		return values;
	}
}
