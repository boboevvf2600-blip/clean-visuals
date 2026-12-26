package com.example.mixin;

import com.example.CleanVisualsClient;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelResolver.class)
public class SwordModelMixin {

    @ModifyVariable(method = "updateForTopItem", at = @At("HEAD"), argsOnly = true, require = 0)
    private ItemStack swapSwordTexture(ItemStack original) {
        if (CleanVisualsClient.presetIndex > 0 && original != null && original.is(ItemTags.SWORDS)) {
            ItemStack visualCopy = original.copy();
            String modelName = (CleanVisualsClient.presetIndex == 1) ? "neon_sword" : "katana_sword";
            visualCopy.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("clean-visuals", modelName));
            return visualCopy;
        }
        return original;
    }
}
