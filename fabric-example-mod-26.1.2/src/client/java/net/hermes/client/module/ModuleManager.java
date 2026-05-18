package net.hermes.client.module;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.hermes.client.ui.ClickGuiScreen;
import net.minecraft.client.KeyMapping;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    private final List<KeyMapping> keyMappings = new ArrayList<>();
    private final KeyMapping clickGuiKey;

    public ModuleManager() {
        modules.add(new net.hermes.client.module.imp1.FullBright());
        modules.add(new net.hermes.client.module.imp1.Flight());

        clickGuiKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.hermes.clickgui",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_RSHIFT,
                KeyMapping.Category.MISC
        ));

        for (Module module : modules) {
            keyMappings.add(KeyMappingHelper.registerKeyMapping(new KeyMapping(
                    "key.hermes." + module.name.toLowerCase(),
                    InputConstants.Type.KEYSYM,
                    module.key,
                    KeyMapping.Category.MISC
            )));
        }

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (clickGuiKey.consumeClick()) {
                client.setScreen(new ClickGuiScreen());
            }

            for (int i = 0; i < modules.size(); i++) {
                Module module = modules.get(i);
                KeyMapping keyMapping = keyMappings.get(i);

                while (keyMapping.consumeClick()) {
                    module.toggle();
                }

                module.onTick();
            }
        });
    }

    public List<Module> getModules() {
        return modules;
    }
}
