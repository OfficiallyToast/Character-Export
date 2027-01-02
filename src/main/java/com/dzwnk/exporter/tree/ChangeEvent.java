package com.dzwnk.exporter.tree;

import java.util.Optional;

import lombok.Getter;
import net.runelite.api.Quest;
import net.runelite.api.Skill;

public abstract class ChangeEvent {

	public static class VarpChangeEvent extends ChangeEvent {
		@Getter
		private final int varp;

		public VarpChangeEvent(final int varp) {
			this.varp = varp;
		}
	}

	public static class VarbitChangeEvent extends ChangeEvent {
		@Getter
		private final int varbit;

		public VarbitChangeEvent(final int varbit) {
			this.varbit = varbit;
		}
	}


	public static class SkillChangeEvent extends ChangeEvent {
		@Getter
		private final Skill skill;

		public SkillChangeEvent(final Skill skill) {
			this.skill = skill;
		}
	}

	public static class QuestChangeEvent extends ChangeEvent {
		@Getter
		private final Optional<Quest> quest;

		// Match any quest (for when QP changes)
		public QuestChangeEvent() {
			this.quest = Optional.empty();
		}

		public QuestChangeEvent(final Quest quest) {
			this.quest = Optional.of(quest);
		}
	}

	public static class ContainerChangeEvent extends ChangeEvent {
		@Getter
		private final int containerId;

		public ContainerChangeEvent(final int containerId) {
			this.containerId = containerId;
		}
	}

	public static class ScriptPreFiredEvent extends ChangeEvent {
		@Getter
		private final int scriptId;
		@Getter
		private final Object[] arguments;

		public ScriptPreFiredEvent(final int scriptId, Object[] arguments) {
			this.scriptId = scriptId;
			this.arguments = arguments;
		}
	}
	
	public static class WidgetChangeEvent extends ChangeEvent {
		@Getter
		private final int groupId;

		public WidgetChangeEvent(final int groupId) {
			this.groupId = groupId;
		}
	}
}
