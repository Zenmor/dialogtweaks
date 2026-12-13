package me.zenmor.dialogtweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import me.zenmor.dialogtweaks.DialogContext;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EditBox.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public class EditBoxMixin {

	@WrapOperation(
		method = {"renderWidget", "extractWidgetRenderState"},
		//? if >= 26.4 {
		/*at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;isInEditMode()Z", ordinal = 0)
		*///?} else {
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;isFocused()Z", ordinal = 0)
		//?}
	)
	private boolean hide(EditBox instance, Operation<Boolean> original) {
		return !DialogContext.shouldHideFocus() && original.call(instance);
	}
	//? if >= 26.4 {

	/*@WrapOperation(
		method = "extractWidgetRenderState",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;isHighlighted()Z")
	)
	private boolean hideHighlight(EditBox instance, Operation<Boolean> original) {
		return !DialogContext.shouldHideFocus() && original.call(instance);
	}
	*///?}
}
