package com.dzwnk.exporter;

import java.lang.reflect.Method;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

import net.runelite.api.Client;
import net.runelite.api.EnumComposition;
import net.runelite.api.GameState;
import net.runelite.api.ItemComposition;
import net.runelite.api.ItemContainer;
import net.runelite.api.Player;
import net.runelite.api.Quest;
import net.runelite.api.Skill;
import net.runelite.api.StructComposition;
import net.runelite.api.WorldType;
import net.runelite.api.widgets.Widget;

/** A game client the tests control. Change its fields to change what the plugin sees. */
class FakeClient extends FakeObject {
	private static final int QUEST_SCRIPT = 4029;
	private static final int DRAW_COLLECTION_LOG_SCRIPT = 2240;
	private static final int FIRST_NOTE = 1000;
	private static final int FIRST_PLACEHOLDER = 2000;
	private static final int AFTER_PLACEHOLDERS = 3000;
	/** What the quest script gives for a quest that isn't in questStates. */
	static final int QUEST_NOT_STARTED = 1;
	static final int QUEST_IN_PROGRESS = 0;
	static final int QUEST_FINISHED = 2;

	final Client client = as(Client.class);
	final Map<Integer, Integer> varps = new HashMap<>();
	final Map<Integer, Integer> varbits = new HashMap<>();
	final Map<Skill, Integer> xp = new HashMap<>();
	final Map<Skill, Integer> levels = new HashMap<>();
	final Map<Integer, ItemContainer> containers = new HashMap<>();
	final Map<Integer, FakeGameData> enums = new HashMap<>();
	final Map<Integer, FakeGameData> structs = new HashMap<>();
	final Map<Quest, Integer> questStates = new HashMap<>();
	final EnumSet<WorldType> worldTypes = EnumSet.noneOf(WorldType.class);
	GameState gameState = GameState.LOGIN_SCREEN;
	String playerName = "Alice";
	int tick;

	/** The real client crashes if a script is started inside an event, so this fails the test instead. */
	boolean insideEvent;
	int questScriptRuns;
	private int lastQuestId;

	boolean collectionLogOpen;
	boolean collectionSearchOpen;
	int menuActions;
	Object[] lastMenuAction;
	int collectionLogRedraws;

	FakeClient() {
		super(Map.of());
	}

	/** Items 1000 to 1999 are notes: 1005 is item 5 noted. */
	static int noteOf(int itemId) {
		return FIRST_NOTE + itemId;
	}

	/** Items 2000 to 2999 are bank placeholders: 2005 is the placeholder of item 5. */
	static int placeholderOf(int itemId) {
		return FIRST_PLACEHOLDER + itemId;
	}

	@Override
	protected Object answer(Method method, Object[] args) {
		switch (method.getName()) {
			case "getGameState":
				return gameState;
			case "getTickCount":
				return tick;
			case "getWorldType":
				return worldTypes;
			case "getLocalPlayer":
				return create(Player.class, Map.of("getName", playerName));
			case "getVarpValue":
				return varps.getOrDefault(args[0], 0);
			case "getVarbitValue":
				return varbits.getOrDefault(args[0], 0);
			case "getSkillExperience":
				return xp.getOrDefault(args[0], 0);
			case "getRealSkillLevel":
				return levels.getOrDefault(args[0], 1);
			case "getItemContainer":
				return containers.get(args[0]);
			case "getItemDefinition":
				return createItem((Integer) args[0]);
			case "getEnum":
				return enums.getOrDefault(args[0], new FakeGameData()).as(EnumComposition.class);
			case "getStructComposition":
				return structs.getOrDefault(args[0], new FakeGameData()).as(StructComposition.class);
			case "getWidget":
				return collectionLogOpen ? create(Widget.class, Map.of("isSelfHidden", !collectionSearchOpen)) : null;
			case "menuAction":
				menuActions++;
				lastMenuAction = args;
				return null;
			case "runScript":
				runScript((Object[]) args[0]);
				return null;
			case "getIntStack":
				return new int[]{getQuestState()};
			default:
				return super.answer(method, args);
		}
	}

	private void runScript(Object[] args) {
		if (insideEvent) {
			throw new AssertionError("Script " + args[0] + " was started inside an event");
		}
		switch ((Integer) args[0]) {
			case QUEST_SCRIPT:
				questScriptRuns++;
				lastQuestId = (Integer) args[1];
				break;
			case DRAW_COLLECTION_LOG_SCRIPT:
				collectionLogRedraws++;
				break;
			default:
				throw new AssertionError("Unexpected script " + args[0]);
		}
	}

	private int getQuestState() {
		for (Map.Entry<Quest, Integer> entry : questStates.entrySet()) {
			if (entry.getKey().getId() == lastQuestId) {
				return entry.getValue();
			}
		}
		return QUEST_NOT_STARTED;
	}

	private static ItemComposition createItem(int id) {
		boolean isNote = id >= FIRST_NOTE && id < FIRST_PLACEHOLDER;
		boolean isPlaceholder = id >= FIRST_PLACEHOLDER && id < AFTER_PLACEHOLDERS;
		return create(ItemComposition.class, Map.of(
			"getMembersName", "item" + id,
			"getNote", isNote ? 799 : -1,
			"getLinkedNoteId", isNote ? id - FIRST_NOTE : noteOf(id),
			"getPlaceholderTemplateId", isPlaceholder ? 14401 : -1,
			"getPlaceholderId", isPlaceholder ? id - FIRST_PLACEHOLDER : placeholderOf(id)
		));
	}
}
