package com.example.cleanvisuals.mixin;

import com.example.cleanvisuals.CleanVisualsClient;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class ItemInHandRendererMixin {

    @Inject(method = "renderArmWithItem", at = @At("HEAD"))
    private void adjustSwordPose(AbstractClientPlayer player, float partialTicks, float pitch, InteractionHand hand, float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack, MultiBufferSource buffer, int combinedLight, CallbackInfo ci) {
        if (CleanVisualsClient.presetIndex == 2 && stack.is(ItemTags.SWORDS)) {
            poseStack.translate(0.06F, -0.09F, -0.05F);
            poseStack.scale(0.82F, 0.82F, 0.82F);
        }
    }

    @ModifyVariable(method = "renderArmWithItem", at = @At("HEAD"), argsOnly = true)
    private ItemStack swapSwordTexture(ItemStack original) {
        if (CleanVisualsClient.presetIndex > 0 && original.is(ItemTags.SWORDS)) {
            ItemStack visualCopy = original.copy();
            String modelName = (CleanVisualsClient.presetIndex == 1) ? "neon_sword" : "katana_sword";
            visualCopy.set(DataComponents.ITEM_MODEL, ResourceLocation.fromNamespaceAndPath("clean-visuals", modelName));
            return visualCopy;
        }
        return original;
    }
}