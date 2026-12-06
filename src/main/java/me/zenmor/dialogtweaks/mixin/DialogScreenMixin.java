package me.zenmor.dialogtweaks.mixin;

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import me.zenmor.dialogtweaks.DialogContext;
import me.zenmor.dialogtweaks.DialogTweaksConfig;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.dialog.Dialog;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DialogScreen.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public abstract class DialogScreenMixin extends Screen {

	@Shadow
	private Button warningButton;

	@Shadow
	@Final
	private Dialog dialog;

	protected DialogScreenMixin(Component title) {
		super(title);
	}

	@Inject(method = "createTitleWithWarningButton", at = @At("HEAD"), cancellable = true)
	private void titleOnly(CallbackInfoReturnable<LayoutElement> cir) {
		if (DialogTweaksConfig.get().hideWarningButton) {
			cir.setReturnValue(new StringWidget(this.title, this.font));
		}
	}

	@Inject(method = "init", at = @At("RETURN"))
	private void hideWarningButton(CallbackInfo ci) {
		if (DialogTweaksConfig.get().hideWarningButton) {
			this.removeWidget(this.warningButton);
		}
	}

	@Inject(method = "shouldCloseOnEsc", at = @At("HEAD"), cancellable = true)
	private void alwaysAllowEscape(CallbackInfoReturnable<Boolean> cir) {
		if (DialogTweaksConfig.get().alwaysAllowEscape) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "onClose", at = @At("HEAD"))
	private void rememberForcedClose(CallbackInfo ci) {
		if (DialogTweaksConfig.get().alwaysAllowEscape && !this.dialog.common().canCloseWithEscape()) {
			DialogContext.forceClosed(this.dialog);
		}
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		if (super.keyPressed(event)) {
			return true;
		}

		if (DialogTweaksConfig.get().closeWithInventoryKey && this.minecraft.options.keyInventory.matches(event)
				&& this.shouldCloseOnEsc() && !this.isTyping()) {
			this.onClose();
			return true;
		}

		return false;
	}

	private boolean isTyping() {
		GuiEventListener focused = this.getFocused();
		while (focused instanceof ContainerEventHandler container && container.getFocused() != null) {
			focused = container.getFocused();
		}
		return focused instanceof EditBox || focused instanceof MultiLineEditBox;
	}
}
