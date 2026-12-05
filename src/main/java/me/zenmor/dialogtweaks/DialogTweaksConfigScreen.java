package me.zenmor.dialogtweaks;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class DialogTweaksConfigScreen {

	private DialogTweaksConfigScreen() {
	}

	public static Screen create(Screen parent) {
		DialogTweaksConfig config = DialogTweaksConfig.get();

		ConfigBuilder builder = ConfigBuilder.create()
				.setParentScreen(parent)
				.setTitle(Component.translatable("dialogtweaks.config.title"))
				.setSavingRunnable(DialogTweaksConfig::save);
		ConfigEntryBuilder entries = builder.entryBuilder();
		ConfigCategory general = builder.getOrCreateCategory(Component.translatable("dialogtweaks.config.general"));

		general.addEntry(entries.startBooleanToggle(Component.translatable("dialogtweaks.config.hideFocusHighlight"), config.hideFocusHighlight)
				.setDefaultValue(true)
				.setTooltip(Component.translatable("dialogtweaks.config.hideFocusHighlight.desc"))
				.setSaveConsumer(value -> config.hideFocusHighlight = value)
				.build());
		general.addEntry(entries.startBooleanToggle(Component.translatable("dialogtweaks.config.hideWarningButton"), config.hideWarningButton)
				.setDefaultValue(true)
				.setTooltip(Component.translatable("dialogtweaks.config.hideWarningButton.desc"))
				.setSaveConsumer(value -> config.hideWarningButton = value)
				.build());
		general.addEntry(entries.startBooleanToggle(Component.translatable("dialogtweaks.config.closeWithInventoryKey"), config.closeWithInventoryKey)
				.setDefaultValue(true)
				.setTooltip(Component.translatable("dialogtweaks.config.closeWithInventoryKey.desc"))
				.setSaveConsumer(value -> config.closeWithInventoryKey = value)
				.build());
		general.addEntry(entries.startBooleanToggle(Component.translatable("dialogtweaks.config.alwaysAllowEscape"), config.alwaysAllowEscape)
				.setDefaultValue(false)
				.setTooltip(Component.translatable("dialogtweaks.config.alwaysAllowEscape.desc"))
				.setSaveConsumer(value -> config.alwaysAllowEscape = value)
				.build());

		return builder.build();
	}
}
