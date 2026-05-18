package net.hermes.client.module.imp1;

import net.hermes.client.module.Module;
import net.minecraft.client.player.LocalPlayer;
import org.lwjgl.glfw.GLFW;


public class Flight extends Module {
    private static boolean fallDamageProtection;

    private boolean previousMayfly;
    private boolean previousFlying;
    private boolean previousNoGravity;

    public Flight() {
        super("Flight", GLFW.GLFW_KEY_G);
    }

    public static boolean shouldPreventFallDamage() {
        return fallDamageProtection;
    }

    @Override
    public void onEnable() {
        LocalPlayer player = client.player;
        if (player == null) {
            return;
        }

        previousMayfly = player.getAbilities().mayfly;
        previousFlying = player.getAbilities().flying;
        previousNoGravity = player.isNoGravity();

        fallDamageProtection = true;
        player.getAbilities().mayfly = true;
        player.getAbilities().flying = true;

        player.setNoGravity(true);
        player.resetFallDistance();
        player.onUpdateAbilities();
    }

    @Override
    public void onTick() {
        LocalPlayer player = client.player;
        if (player == null) {
            return;
        }

        if (this.enabled) {
            player.getAbilities().mayfly = true;
            player.getAbilities().flying = true;
            player.setNoGravity(true);
            player.resetFallDistance();
        } else if (fallDamageProtection) {
            player.resetFallDistance();
            if (player.onGround()) {
                fallDamageProtection = false;
            }
        }
    }

    @Override
    public void onDisable() {
        LocalPlayer player = client.player;
        if (player == null) {
            return;
        }

        fallDamageProtection = true;
        player.getAbilities().mayfly = previousMayfly;
        player.getAbilities().flying = previousFlying;
        player.setNoGravity(previousNoGravity);
        player.resetFallDistance();
        player.onUpdateAbilities();
    }
}
