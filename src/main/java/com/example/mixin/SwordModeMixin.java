package com.example.mixin;

import com.example.CleanVisualsClient;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class SwordModelMixin {

    @Shadow
    public abstract boolean is(net.minecraft.tags.TagKey<net.minecraft.world.item.Item> tag);

    @Inject(method = "get", at = @At("HEAD"), cancellable = true)
    private <T> void overrideSwordModel(DataComponentType<? extends T> type, CallbackInfoReturnable<T> cir) {
        if (type == DataComponents.ITEM_MODEL && CleanVisualsClient.presetIndex > 0 && this.is(ItemTags.SWORDS)) {
            String modelName = (CleanVisualsClient.presetIndex == 1) ? "neon_sword" : "katana_sword";
            cir.setReturnValue((T) Identifier.fromNamespaceAndPath("clean-visuals", modelName));
        }
    }
}
