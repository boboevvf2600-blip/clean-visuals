package com.example;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class CleanVisualsClient implements ClientModInitializer {
    public static int presetIndex = 0;
    private static KeyBinding switchVisualsKey;

    @Override
    public void onInitializeClient() {
        switchVisualsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.cleanvisuals.switch",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_V,
            "category.cleanvisuals.main"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (switchVisualsKey.wasPressed()) {
                presetIndex = (presetIndex + 1) % 3;
                if (client.player != null) {
                    String modeName = switch (presetIndex) {
                        case 1 -> "§dКастомное небо + Скин #1";
                        case 2 -> "§bКомпактный меч + Скин #2";
                        default -> "§7Стандартный Minecraft";
                    };
                    client.player.sendMessage(
                        Text.literal("§6[Visuals 26.3] §fРежим: " + modeName),
                        true
                    );
                }
            }
        });
    }
}
