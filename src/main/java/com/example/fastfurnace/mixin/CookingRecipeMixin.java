package com.example.fastfurnace.mixin;

import net.minecraft.recipe.AbstractCookingRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractCookingRecipe.class)
public class CookingRecipeMixin {
    @Inject(method = "getCookTime", at = @At("HEAD"), cancellable = true)
    private void fast$cookTime(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(1);
    }
}
