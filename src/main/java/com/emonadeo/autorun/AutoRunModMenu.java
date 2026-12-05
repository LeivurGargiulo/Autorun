package com.emonadeo.autorun;

import com.mojang.blaze3d.platform.InputConstants;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

import dev.leivur.ui.config.ConfigBuilder;
import dev.leivur.ui.config.ModMenuSupport;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AutoRunModMenu implements ModMenuApi {

	private static final String K = "config." + AutoRunMod.MODID + ".";

	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return ModMenuSupport.factory(AutoRunModMenu::screen);
	}

	public static Screen screen(Screen parent) {
		return ConfigBuilder.create(Component.translatable("title." + AutoRunMod.MODID + ".config"))
				.onSave(() -> AutoRunMod.saveConfig(AutoRunMod.CFG_FILE))
				.section(Component.translatable(K + "general").getString())
				.key(Component.translatable("key." + AutoRunMod.MODID + ".toggle"),
						AutoRunModMenu::currentKey,
						AutoRunModMenu::bindKey,
						AutoRunMod.toggleAutoRunKey.getDefaultKey(), null)
				.tooltip(Component.translatable(K + "key.description"))
				.toggle(Component.translatable(K + "doubleTap"), () -> AutoRunMod.configDoubleTap,
						v -> AutoRunMod.configDoubleTap = v, true)
				.tooltip(Component.translatable(K + "doubleTap.description"))
				.integer(Component.translatable(K + "doubleTapMs"), () -> AutoRunMod.configDoubleTapMs,
						v -> AutoRunMod.configDoubleTapMs = v, 300, 100, 600)
				.tooltip(Component.translatable(K + "doubleTapMs.description"))
				.toggle(Component.translatable(K + "alwaysSprint"), () -> AutoRunMod.configSprint,
						v -> AutoRunMod.configSprint = v, false)
				.tooltip(Component.translatable(K + "alwaysSprint.description"))
				.toggle(Component.translatable(K + "persistAutoRun"), () -> AutoRunMod.configPersistAutoRun,
						v -> AutoRunMod.configPersistAutoRun = v, false)
				.tooltip(Component.translatable(K + "persistAutoRun.description"))
				.toggle(Component.translatable(K + "showMessage"), () -> AutoRunMod.configShowMessage,
						v -> AutoRunMod.configShowMessage = v, true)
				.tooltip(Component.translatable(K + "showMessage.description"))
				.toggle(Component.translatable("options.autoJump"), () -> AutoRunMod.configAutoJump,
						v -> AutoRunMod.configAutoJump = v, true)
				.tooltip(Component.translatable(K + "autoJump.description"))
				.build(parent);
	}

	private static InputConstants.Key currentKey() {
		return InputConstants.getKey(AutoRunMod.toggleAutoRunKey.saveString());
	}

	/** Rebinds the same KeyMapping the Controls screen edits, so both always agree. */
	private static void bindKey(InputConstants.Key key) {
		KeyMapping mapping = AutoRunMod.toggleAutoRunKey;
		mapping.setKey(key);
		KeyMapping.resetMapping();
		Minecraft.getInstance().options.save();
	}
}
