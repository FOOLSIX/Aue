package com.foolsix.aue.mixin;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.foolsix.aue.Aue.UNBREAKABLE;

@Mixin(ItemStack.class)
public class ItemStackMixin {
    @Inject(method = "isDamageableItem()Z", at = @At("HEAD"), cancellable = true)
    private void aue$preventDamageability(CallbackInfoReturnable<Boolean> cir) {
        ItemStack stack = (ItemStack) (Object) this;
        if (UNBREAKABLE.isPresent() && stack.getEnchantmentLevel(UNBREAKABLE.get()) > 0) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "setDamageValue(I)V", at = @At("HEAD"), cancellable = true)
    private void aue$preventDamage(int damage, CallbackInfo ci) {
        ItemStack stack = (ItemStack) (Object) this;
        if (damage > 0 && UNBREAKABLE.isPresent() && stack.getEnchantmentLevel(UNBREAKABLE.get()) > 0) {
            ci.cancel();
        }
    }
}
