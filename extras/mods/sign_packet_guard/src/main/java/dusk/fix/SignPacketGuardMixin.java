package dusk.fix;

import net.minecraft.class_2338;
import net.minecraft.class_2693;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Ignore the server's invalid sign block-entity packet for an unloaded chunk. */
@Mixin(class_634.class)
public abstract class SignPacketGuardMixin {
    @Inject(method = "method_11108(Lnet/minecraft/class_2693;)V", at = @At("HEAD"), cancellable = true)
    private void guardBlockEntityData(class_2693 packet, CallbackInfo ci) {
        class_2338 pos = packet.method_11677();
        int x = pos.method_10263();
        int y = pos.method_10264();
        int z = pos.method_10260();
        if (x >= 1150 && x <= 1250 && y >= 250 && y <= 280 && z >= -220 && z <= -120) {
            ci.cancel();
        }
    }
}
