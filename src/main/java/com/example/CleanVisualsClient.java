package com.example.cleanvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class CleanVisualsClient implements ClientModInitializer {
    public static int presetIndex = 0;
    private static KeyMapping switchVisualsKey;

    @Override
    public void onInitializeClient() {
        switchVisualsKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.cleanvisuals.switch",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_V,
            "category.cleanvisuals.main"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (switchVisualsKey.consumeClick()) {
                presetIndex = (presetIndex + 1) % 3;
                if (client.player != null) {
                    String modeName = switch (presetIndex) {
                        case 1 -> "§dКастомное небо + Скин #1";
                        case 2 -> "§bКомпактный меч + Скин #2";
                        default -> "§7Стандартный Minecraft";
                    };
                    client.player.displayClientMessage(
                        Component.literal("§6[Visuals 26.3] §fРежим: " + modeName),
                        true
                    );
                }
            }
        });
    }
}