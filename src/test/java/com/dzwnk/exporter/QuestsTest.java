package com.dzwnk.exporter;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import net.runelite.api.Quest;
import net.runelite.api.WorldType;
import net.runelite.api.gameval.VarPlayerID;

/** FakeClient fails these if a quest is ever read inside an event, as the real client can't do that. */
public class QuestsTest extends PluginTestBase {
	private static final int QUESTS = Quest.values().length;

	private String savedState(String quest) {
		return at(saved("quests"), quest).getAsString();
	}

	@Test
	public void readsEveryQuestAtLogin() {
		game.questStates.put(Quest.COOKS_ASSISTANT, FakeClient.QUEST_FINISHED);
		game.questStates.put(Quest.DRAGON_SLAYER_II, FakeClient.QUEST_IN_PROGRESS);
		login();
		assertEquals("finished", savedState("cooks_assistant"));
		assertEquals("in_progress", savedState("dragon_slayer_ii"));
		assertEquals("not_started", savedState("biohazard"));
		assertEquals(QUESTS, saved("quests").size());
	}

	@Test
	public void checksOnceEveryHundredTicks() {
		login(); // Uses 2 ticks
		game.questStates.put(Quest.BIOHAZARD, FakeClient.QUEST_IN_PROGRESS);
		game.questScriptRuns = 0;
		ticks(97);
		assertEquals(0, game.questScriptRuns);
		tick();
		assertEquals(QUESTS, game.questScriptRuns);
		ticks(99);
		assertEquals(QUESTS, game.questScriptRuns);
		tick();
		assertEquals(2 * QUESTS, game.questScriptRuns);
		logout();
		assertEquals("in_progress", savedState("biohazard"));
	}

	@Test
	public void checksOnTheTickAfterQuestPointsChange() {
		login();
		ticks(30);
		game.questStates.put(Quest.BIOHAZARD, FakeClient.QUEST_FINISHED);
		game.questScriptRuns = 0;
		changeVarp(VarPlayerID.QP, 6);
		assertEquals(0, game.questScriptRuns);
		tick();
		assertEquals(QUESTS, game.questScriptRuns);
		ticks(99);
		assertEquals("The next check is a full minute later", QUESTS, game.questScriptRuns);
		logout();
		assertEquals("finished", savedState("biohazard"));
	}

	@Test
	public void readsAgainAfterHop() {
		login();
		startHop();
		game.questStates.put(Quest.BIOHAZARD, FakeClient.QUEST_FINISHED);
		finishHop();
		logout();
		assertEquals("finished", savedState("biohazard"));
	}

	@Test
	public void ignoresSpecialWorlds() {
		login();
		startHop();
		game.worldTypes.add(WorldType.SEASONAL);
		game.questStates.put(Quest.BIOHAZARD, FakeClient.QUEST_FINISHED);
		game.questScriptRuns = 0;
		finishHop();
		ticks(150);
		logout();
		assertEquals(0, game.questScriptRuns);
		assertEquals("not_started", savedState("biohazard"));
	}
}
