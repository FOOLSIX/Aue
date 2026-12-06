package com.foolsix.aue.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(method = "isDamageableItem()Z", at = @At("HEAD"), cancellable = true)
    private void aue$preventDamageability(CallbackInfoReturnable<Boolean> cir) {
        if (aue$hasUnbreakable((ItemStack) (Object) this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "setDamageValue(I)V", at = @At("HEAD"), cancellable = true)
    private void aue$preventDamage(int damage, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;
        if (damage > 0 && aue$hasUnbreakable(stack)) {
            ci.cancel();
        }
    }

    @Unique
    private static boolean aue$hasUnbreakable(ItemStack stack) {
        ItemEnchantments enchantments = stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        return enchantments.keySet().stream().map(Holder::getRegisteredName).anyMatch("aue:unbreakable"::equals);
    }
}
