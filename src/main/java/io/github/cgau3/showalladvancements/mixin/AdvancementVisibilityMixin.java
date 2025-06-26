package io.github.cgau3.showalladvancements.mixin;

import it.unimi.dsi.fastutil.Stack;
import net.minecraft.advancements.Advancement;
import net.minecraft.server.advancements.AdvancementVisibilityEvaluator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AdvancementVisibilityEvaluator.class)
public class AdvancementVisibilityMixin {

    @Inject(
        method = "evaluateVisibilityRule(Lnet/minecraft/advancements/Advancement;Z)Lnet/minecraft/server/advancements/AdvancementVisibilityEvaluator$VisibilityRule;",
        at = @At("HEAD"),
        cancellable = true)
    private static void advancementAlwaysShow(
        Advancement advancement,
        boolean alwaysShow,
        CallbackInfoReturnable<AdvancementVisibilityEvaluator.VisibilityRule> cir) {
        cir.setReturnValue(AdvancementVisibilityEvaluator.VisibilityRule.SHOW);
    }

    @Inject(
        method = "evaluateVisiblityForUnfinishedNode(Lit/unimi/dsi/fastutil/Stack;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void advancementAlwaysVisible(
        Stack<AdvancementVisibilityEvaluator.VisibilityRule> visibilityRules,
        CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

}
