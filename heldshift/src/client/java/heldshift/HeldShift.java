package heldshift;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class HeldShift implements ClientModInitializer {
    private static KeyMapping bukaMenu;

    @Override
    public void onInitializeClient() {
        HeldShiftConfig.load();

        KeyMapping.Category kategori = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("heldshift", "main"));

        bukaMenu = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.heldshift.open",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_H,
                kategori));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (bukaMenu.consumeClick()) {
                client.gui.setScreen(new HeldShiftScreen(null));
            }
        });
    }
}
