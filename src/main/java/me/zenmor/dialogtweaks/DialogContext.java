package me.zenmor.dialogtweaks;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.dialog.Dialog;

public final class DialogContext {

	private static final long RESEND_GAP_MS = 2000L;

	private static Component closedTitle;
	private static long lastResend;

	private DialogContext() {
	}

	public static boolean shouldHideFocus() {
		return DialogTweaksConfig.get().hideFocusHighlight && isDialogScreenOpen();
	}

	public static boolean isDialogScreenOpen() {
		//? if >= 26.2 {
		return Minecraft.getInstance().gui.screen() instanceof DialogScreen<?>;
		//?} else {
		/*return Minecraft.getInstance().screen instanceof DialogScreen<?>;
		*///?}
	}

	public static void forceClosed(Dialog dialog) {
		closedTitle = dialog.common().title();
		lastResend = System.currentTimeMillis();
	}

	public static boolean shouldBlock(Dialog dialog) {
		if (closedTitle == null) {
			return false;
		}

		long now = System.currentTimeMillis();
		if (now - lastResend > RESEND_GAP_MS) {
			closedTitle = null;
			return false;
		}

		if (!closedTitle.equals(dialog.common().title())) {
			return false;
		}

		lastResend = now;
		return true;
	}

	public static void playerActed() {
		closedTitle = null;
	}
}
