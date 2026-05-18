package net.hermes.client.mixin;

import net.hermes.client.ExampleModClient;
import net.hermes.client.module.Module;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class InGameHudMixin {

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void onExtractRenderState(GuiGraphicsExtractor context, DeltaTracker tickCounter, CallbackInfo ci) {
        if (ExampleModClient.moduleManager == null) {
            return;
        }

        int yOffset = 10;

        for (Module m : ExampleModClient.moduleManager.getModules()) {
            if (m.enabled) {
                context.text(
                        Minecraft.getInstance().font,
                        m.name,
                        10,
                        yOffset,
                        0xFFFFFFFF,
                        true
                );
                yOffset += 10;
            }
        }
    }
}
