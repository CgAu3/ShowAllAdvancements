package io.github.cgau3.showalladvancements.mixin;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementNode;
import net.minecraft.resources.Identifier;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.ServerAdvancementManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Set;

@Mixin(PlayerAdvancements.class)
public class PlayerAdvancementsMixin {
    @Shadow
    @Final
    private Set<AdvancementHolder> visible;

    @Shadow
    @Final
    private Set<AdvancementNode> rootsToUpdate;

    @Inject(method = "updateTreeVisibility", at = @At("HEAD"))
    void addRootVisibility(
        AdvancementNode root,
        Set<AdvancementHolder> added,
        Set<Identifier> removed,
        CallbackInfo ci) {
        AdvancementHolder advancement = root.holder();
        if (visible.add(advancement)) {
            added.add(advancement);
        }
    }

    @Inject(method = "load", at = @At("TAIL"))
    void updateAllRoots(ServerAdvancementManager manager, CallbackInfo ci){
        for (AdvancementNode node : manager.tree().roots()) {
            this.rootsToUpdate.add(node);
        }
    }
}
