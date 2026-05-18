package net.hermes.client.module;

import net.minecraft.client.Minecraft;

public class Module {


    public String name;
    public  int key;
    public boolean enabled;
    public static Minecraft client = Minecraft.getInstance();

    public Module(String name, int key) {
        this.name = name;
        this.key = key;
        this.enabled = false;
    }
    public void enable() {
        this.enabled = true;
        onEnable();
    }

    public void disable() {
        this.enabled = false;
        onDisable();
    }

    public void toggle() {
        if (enabled) {
            disable();
        } else {
            enable();
        }
    }
    public void onEnable() { }
    public void onDisable() { }
    public void onTick() { } // This will run 20 times every second
}
