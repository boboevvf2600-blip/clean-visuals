package com.example.mixin;

import com.example.CleanVisualsClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class ItemInHandRendererMixin {

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void adjustSwordPose(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        if (CleanVisualsClient.presetIndex == 2 && item.isIn(ItemTags.SWORDS)) {
            matrices.translate(0.06F, -0.09F, -0.05F);
            matrices.scale(0.82F, 0.82F, 0.82F);
        }
    }

    @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), argsOnly = true)
    private ItemStack swapSwordTexture(ItemStack original) {
        if (CleanVisualsClient.presetIndex > 0 && original.isIn(ItemTags.SWORDS)) {
            ItemStack visualCopy = original.copy();
            String modelName = (CleanVisualsClient.presetIndex == 1) ? "neon_sword" : "katana_sword";
            visualCopy.set(DataComponentTypes.ITEM_MODEL, Identifier.of("clean-visuals", modelName));
            return visualCopy;
        }
        return original;
    }
}
