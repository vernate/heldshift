package heldshift.mixin;

import heldshift.HeldShiftConfig;
import net.minecraft.client.Minecraft;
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
        Minecraft mc = Minecraft.getInstance();
        var jendela = mc.getWindow();
        float tengah = jendela.getGuiScaledWidth() / 2f;
        float py = jendela.getGuiScaledHeight() - 55f;
        float skala = HeldShiftConfig.size / 100f;

        // lebar teks nama item setelah di-skala
        float lebar = 0f;
        if (mc.player != null) {
            lebar = mc.font.width(mc.player.getMainHandItem().getHoverName()) * skala;
        }

        // titik tengah teks: kiri/kanan nempel ke ujung hotbar (lebar 182)
        float cx = tengah;
        if (HeldShiftConfig.align == 0) cx = tengah - 91f + lebar / 2f;
        else if (HeldShiftConfig.align == 2) cx = tengah + 91f - lebar / 2f;

        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(HeldShiftConfig.x + cx, HeldShiftConfig.y + py);
        pose.scale(skala, skala);
        pose.translate(-tengah, -py);
    }

    @Inject(method = "extractSelectedItemName", at = @At("RETURN"))
    private void geserAkhir(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        graphics.pose().popMatrix();
    }
}
