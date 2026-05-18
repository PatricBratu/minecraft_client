package net.hermes.client.ui;

import net.hermes.client.ExampleModClient;
import net.hermes.client.module.Module;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_X = 20;
    private static final int PANEL_Y = 20;
    private static final int PANEL_WIDTH = 120;
    private static final int HEADER_HEIGHT = 16;
    private static final int MODULE_HEIGHT = 14;

    public ClickGuiScreen() {
        super(Component.literal("Hermes ClickGUI"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
        extractTransparentBackground(context);

        int moduleCount = ExampleModClient.moduleManager == null ? 0 : ExampleModClient.moduleManager.getModules().size();
        int panelHeight = HEADER_HEIGHT + moduleCount * MODULE_HEIGHT + 4;

        context.fill(PANEL_X, PANEL_Y, PANEL_X + PANEL_WIDTH, PANEL_Y + panelHeight, 0xCC101014);
        context.fill(PANEL_X, PANEL_Y, PANEL_X + PANEL_WIDTH, PANEL_Y + HEADER_HEIGHT, 0xFF2B7FFF);
        context.text(this.font, "Hermes", PANEL_X + 6, PANEL_Y + 4, 0xFFFFFFFF, true);

        if (ExampleModClient.moduleManager == null) {
            return;
        }

        int y = PANEL_Y + HEADER_HEIGHT + 2;
        for (Module module : ExampleModClient.moduleManager.getModules()) {
            boolean hovered = isInside(mouseX, mouseY, PANEL_X, y, PANEL_WIDTH, MODULE_HEIGHT);
            int backgroundColor = module.enabled ? 0xFF1F9D55 : hovered ? 0xFF2B2B33 : 0xFF1B1B22;
            int textColor = module.enabled ? 0xFFFFFFFF : 0xFFD8D8DF;

            context.fill(PANEL_X + 2, y, PANEL_X + PANEL_WIDTH - 2, y + MODULE_HEIGHT - 1, backgroundColor);
            context.text(this.font, module.name, PANEL_X + 6, y + 3, textColor, true);
            y += MODULE_HEIGHT;
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0 || ExampleModClient.moduleManager == null) {
            return super.mouseClicked(event, doubleClick);
        }

        int y = PANEL_Y + HEADER_HEIGHT + 2;
        for (Module module : ExampleModClient.moduleManager.getModules()) {
            if (isInside(event.x(), event.y(), PANEL_X, y, PANEL_WIDTH, MODULE_HEIGHT)) {
                module.toggle();
                return true;
            }
            y += MODULE_HEIGHT;
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static boolean isInside(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}
