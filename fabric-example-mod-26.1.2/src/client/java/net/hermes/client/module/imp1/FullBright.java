package net.hermes.client.module.imp1;

import net.hermes.client.module.Module;
import org.lwjgl.glfw.GLFW;

// "extends Module" means this class copies everything from our Module base
public class FullBright extends Module {
    private static final double FULL_BRIGHTNESS = 1.0;
    private double previousGamma = FULL_BRIGHTNESS;

    public FullBright() {
        // Name: FullBright, Key: B (GLFW_KEY_B)
        super("FullBright", GLFW.GLFW_KEY_B);
    }

    @Override
    public void onEnable() {
        previousGamma = client.options.gamma().get();
        client.options.gamma().set(FULL_BRIGHTNESS);
    }

    @Override
    public void onDisable() {
        client.options.gamma().set(previousGamma);
    }

    @Override
    public void onTick() {
        // Brightness is applied when the module toggles.
    }
}
