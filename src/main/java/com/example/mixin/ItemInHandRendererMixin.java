package com.example.mixin;

import com.example.CleanVisualsClient;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public class ItemInHandRendererMixin {

    @Inject(method = "submitArmWithItem", at = @At("HEAD"))
    private void adjustSwordPose(PlayerRenderState playerState, FirstPersonHandsAndItemsRenderState state, float partialTicks, float xRot, InteractionHand hand, float attack, ItemStack itemStack, float inverseArmHeight, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, CallbackInfo ci) {
        if (CleanVisualsClient.presetIndex == 2 && itemStack.is(ItemTags.SWORDS)) {
            poseStack.translate(0.06F, -0.09F, -0.05F);
            poseStack.scale(0.82F, 0.82F, 0.82F);
        }
    }

    @ModifyArg(
        method = "updateHandRenderState",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/item/ItemModelResolver;updateForTopItem(Lnet/minecraft/client/renderer/item/ItemStackRenderState;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;I)V"
        ),
        index = 1
    )
    private ItemStack swapSwordModel(ItemStack original) {
        if (CleanVisualsClient.presetIndex > 0 && original.is(ItemTags.SWORDS)) {
            ItemStack visualCopy = original.copy();
            String modelName = (CleanVisualsClient.presetIndex == 1) ? "neon_sword" : "katana_sword";
            visualCopy.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("clean-visuals", modelName));
            return visualCopy;
        }
        return original;
    }
}
