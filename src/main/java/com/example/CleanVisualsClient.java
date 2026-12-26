package com.example;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;

public class CleanVisualsClient implements ClientModInitializer {
    public static int presetIndex = 0;
    private static KeyMapping switchVisualsKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("clean-visuals", "main")
        );

        switchVisualsKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.cleanvisuals.switch",
            InputConstants.KEY_V,
            category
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
                    client.player.sendOverlayMessage(
                        Component.literal("§6[Visuals 26.3] §fРежим: " + modeName)
                    );
                }
            }

            if (client.player != null) {
                ItemStack held = client.player.getMainHandItem();
                if (held.is(ItemTags.SWORDS)) {
                    if (presetIndex == 1) {
                        held.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("clean-visuals", "neon_sword"));
                    } else if (presetIndex == 2) {
                        held.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("clean-visuals", "katana_sword"));
                    } else {
                        Identifier defaultModel = held.getItem().components().get(DataComponents.ITEM_MODEL);
                        if (defaultModel != null) {
                            held.set(DataComponents.ITEM_MODEL, defaultModel);
                        }
                    }
                }
            }
        });
    }
}
