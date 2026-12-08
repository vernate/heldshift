package heldshift;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class HeldShiftScreen extends Screen {
    private final Screen parent;

    public HeldShiftScreen(Screen parent) {
        super(Component.literal("Held Shift"));
        this.parent = parent;
    }

    private static Component labelAlign() {
        String[] nama = {"Left", "Center", "Right"};
        return Component.literal("Align: " + nama[HeldShiftConfig.align]);
    }

    @Override
    protected void init() {
        int tengah = this.width / 2;

        addRenderableWidget(new AturSlider(tengah - 100, 50, "X", -200, 200, "",
                () -> HeldShiftConfig.x, v -> HeldShiftConfig.x = v));
        addRenderableWidget(new AturSlider(tengah - 100, 76, "Y", -200, 200, "",
                () -> HeldShiftConfig.y, v -> HeldShiftConfig.y = v));
        addRenderableWidget(new AturSlider(tengah - 100, 102, "Size", 50, 300, "%",
                () -> HeldShiftConfig.size, v -> HeldShiftConfig.size = v));

        addRenderableWidget(Button.builder(labelAlign(), b -> {
            HeldShiftConfig.align = (HeldShiftConfig.align + 1) % 3;
            b.setMessage(labelAlign());
        }).bounds(tengah - 100, 128, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> {
            HeldShiftConfig.x = 0;
            HeldShiftConfig.y = -20;
            HeldShiftConfig.size = 100;
            HeldShiftConfig.align = 1;
            rebuildWidgets();
        }).bounds(tengah - 100, 162, 98, 20).build());

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose())
                .bounds(tengah + 2, 162, 98, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        String judul = "Held Shift";
        graphics.text(this.font, judul, this.width / 2 - this.font.width(judul) / 2, 20, 0xFFFFFFFF, true);
    }

    @Override
    public void onClose() {
        HeldShiftConfig.save();
        this.minecraft.gui.setScreen(parent);
    }

    private static class AturSlider extends AbstractSliderButton {
        private final String nama;
        private final int min;
        private final int max;
        private final String satuan;
        private final IntConsumer simpan;

        AturSlider(int px, int py, String nama, int min, int max, String satuan,
                   IntSupplier ambil, IntConsumer simpan) {
            super(px, py, 200, 20, Component.empty(), (ambil.getAsInt() - min) / (double) (max - min));
            this.nama = nama;
            this.min = min;
            this.max = max;
            this.satuan = satuan;
            this.simpan = simpan;
            updateMessage();
        }

        private int nilai() {
            return (int) Math.round(min + this.value * (max - min));
        }

        @Override
        protected void updateMessage() {
            if (nama == null) return;
            setMessage(Component.literal(nama + ": " + nilai() + satuan));
        }

        @Override
        protected void applyValue() {
            simpan.accept(nilai());
        }
    }
}
