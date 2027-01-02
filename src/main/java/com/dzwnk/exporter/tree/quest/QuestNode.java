package com.dzwnk.exporter.tree.quest;

import java.util.Locale;
import java.util.Optional;

import com.dzwnk.exporter.CastOptional;
import com.dzwnk.exporter.tree.ChangeEvent;
import com.dzwnk.exporter.tree.TreeValue;
import com.dzwnk.exporter.tree.ChangeEvent.QuestChangeEvent;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import net.runelite.api.Client;
import net.runelite.api.Quest;

/** "not_started", "in_progress" or "finished". Checked every minute, as quests have no event of their own. */
public class QuestNode extends TreeValue {
	private static final int UPDATE_PERIOD_TICKS = 100; // 60 seconds
	private final Quest quest;

	public QuestNode(final Quest quest) {
		this.quest = quest;
	}

	@Override
	public void onChange(ChangeEvent event) {
		CastOptional.cast(event, QuestChangeEvent.class).ifPresent(cEvent->{
			if (cEvent.getQuest().orElse(quest) == quest) {
				needsUpdate();
			}
		});
	}

	@Override
	public Optional<JsonElement> updateJson(Client client) {
		return Optional.of(new JsonPrimitive(quest.getState(client).name().toLowerCase(Locale.ROOT)));
	}

	@Override
	public void tick(Client client) {
		if (client.getTickCount() % UPDATE_PERIOD_TICKS == 50) {
			// Pick 50 so we update in between regular saves, which are on the minute
			needsUpdate();
		}
		super.tick(client);
	}
}
