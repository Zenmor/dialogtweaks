package me.zenmor.dialogtweaks.mixin;

import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import me.zenmor.dialogtweaks.DialogContext;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundShowDialogPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonPacketListenerImpl.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public class ClientCommonPacketListenerImplMixin {

	@Inject(
		method = "handleShowDialog",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread", shift = At.Shift.AFTER),
		cancellable = true
	)
	private void blockReopen(ClientboundShowDialogPacket packet, CallbackInfo ci) {
		if (DialogContext.shouldBlock(packet.dialog().value())) {
			ci.cancel();
		}
	}

	@Inject(method = "send", at = @At("HEAD"))
	private void allowReopen(Packet<?> packet, CallbackInfo ci) {
		if (packet instanceof ServerboundChatCommandPacket || packet instanceof ServerboundChatCommandSignedPacket
				|| packet instanceof ServerboundChatPacket || packet instanceof ServerboundUseItemPacket
				|| packet instanceof ServerboundUseItemOnPacket || packet instanceof ServerboundInteractPacket) {
			DialogContext.playerActed();
		}
	}
}
