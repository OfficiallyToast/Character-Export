package com.dzwnk.exporter.datasets;

import static com.dzwnk.exporter.tree.Tree.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.dzwnk.exporter.tree.composite.CompositeNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.gameval.VarbitID;

public class Farming extends Dataset {
	public Farming() {
		super("farming",
			branch("contract",
				entry("crop", new ContractCropNode()),
				varbitFlag("discussed", VarbitID.FARMGUILD_CONTRACT_DISCUSSED),
				varbitFlag("complete", VarbitID.FARMGUILD_CONTRACT_COMPLETE),
				varbitNumber("level", VarbitID.FARMGUILD_CONTRACT_LEVEL),
				varbitNumber("count", VarbitID.FARMGUILD_CONTRACT_COUNT)
			)
		);
	}

	/** The crop for the active contract, or null if there isn't one. */
	private static class ContractCropNode extends CompositeNode {
		private static final int VARB_TYPE = VarbitID.FARMGUILD_CONTRACT_TYPE;
		private static final int VARB_COMPLETE = VarbitID.FARMGUILD_CONTRACT_COMPLETE;

		// The contract type is this list's index + 1. Seeds hold the same number in
		// item param 895.
		private static final List<String> CROPS = List.of(
			// Bushes (1-6)
			"redberries", "cadavaberries", "dwellberries", "jangerberries", "whiteberries", "poison_ivy",
			// Trees (7-11)
			"oak", "willow", "maple", "yew", "magic",
			// Fruit trees (12-19)
			"apple", "banana", "orange", "curry", "pineapple", "papaya", "palm", "dragonfruit",
			// Herbs (20-33)
			"guam", "marrentill", "tarromin", "harralander", "ranarr", "toadflax", "irit", "avantoe",
			"kwuarm", "snapdragon", "cadantine", "lantadyme", "dwarf_weed", "torstol",
			// Flowers (34-39)
			"marigold", "rosemary", "nasturtium", "woad", "limpwurt", "white_lily",
			// Allotments (40-47)
			"potato", "onion", "cabbage", "tomato", "sweetcorn", "strawberry", "watermelon", "snape_grass",
			// Special patches (48-51)
			"cactus", "potato_cactus", "redwood", "celastrus");

		public ContractCropNode() {
			super(Set.of(VARB_TYPE, VARB_COMPLETE), Set.of());
		}

		@Override
		public Optional<JsonElement> updateJson(Client client) {
			int type = client.getVarbitValue(VARB_TYPE);
			boolean complete = client.getVarbitValue(VARB_COMPLETE) > 0;
			if (complete || type < 1 || type > CROPS.size()) {
				return Optional.of(JsonNull.INSTANCE);
			} else {
				return Optional.of(new JsonPrimitive(CROPS.get(type - 1)));
			}
		}
	}
}