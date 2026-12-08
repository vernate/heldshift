package heldshift.mixin;

import heldshift.HeldShiftConfig;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class GuiMixin {

    @Inject(method = "extractSelectedItemName", at = @At("HEAD"))
    private void geserAwal(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        graphics.pose().pushMatrix();
        graphics.pose().translate((float) HeldShiftConfig.x, (float) HeldShiftConfig.y);
    }

    @Inject(method = "extractSelectedItemName", at = @At("RETURN"))
    private void geserAkhir(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        graphics.pose().popMatrix();
    }
}
