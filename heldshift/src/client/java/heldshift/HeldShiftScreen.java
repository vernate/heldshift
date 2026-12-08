package heldshift;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class HeldShiftScreen extends Screen {
    private final Screen parent;

    public HeldShiftScreen(Screen parent) {
        super(Component.literal("Held Shift"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int tengah = this.width / 2;

        addRenderableWidget(new GeserSlider(tengah - 100, 50, true));
        addRenderableWidget(new GeserSlider(tengah - 100, 76, false));

        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> {
            HeldShiftConfig.x = 0;
            HeldShiftConfig.y = -20;
            rebuildWidgets();
        }).bounds(tengah - 100, 110, 98, 20).build());

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose())
                .bounds(tengah + 2, 110, 98, 20).build());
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

    private static class GeserSlider extends AbstractSliderButton {
        private static final int MAKS = 200; // jangkauan -200 sampai 200
        private final boolean sumbuX;

        GeserSlider(int px, int py, boolean sumbuX) {
            super(px, py, 200, 20, Component.empty(),
                    ((sumbuX ? HeldShiftConfig.x : HeldShiftConfig.y) + MAKS) / (2.0 * MAKS));
            this.sumbuX = sumbuX;
            updateMessage();
        }

        private int nilai() {
            return (int) Math.round(this.value * 2 * MAKS - MAKS);
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.literal((sumbuX ? "X: " : "Y: ") + nilai()));
        }

        @Override
        protected void applyValue() {
            if (sumbuX) HeldShiftConfig.x = nilai();
            else HeldShiftConfig.y = nilai();
        }
    }
}
