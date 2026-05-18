# ClickGUI Explained

This project uses Minecraft 26.1.2 with Mojang-style class names. A lot of older Fabric tutorials use Yarn-style names such as `DrawContext`, `net.minecraft.text.Text`, `MinecraftClient`, or `net.minecraft.client.gui.screen.Screen`. Those names do not exist in this project, so code copied from those tutorials will not compile here.

## The Important Files

- `src/client/java/net/hermes/client/ExampleModClient.java`
  - Creates the global `ModuleManager`.

- `src/client/java/net/hermes/client/module/Module.java`
  - Base class for every module.
  - Stores `name`, `key`, and `enabled`.
  - Provides `enable()`, `disable()`, and `toggle()`.

- `src/client/java/net/hermes/client/module/ModuleManager.java`
  - Creates the modules.
  - Registers keyboard binds.
  - Runs module `onTick()` every client tick.
  - Opens the ClickGUI when Right Shift is pressed.

- `src/client/java/net/hermes/client/ui/ClickGuiScreen.java`
  - Draws the ClickGUI.
  - Detects mouse clicks.
  - Toggles modules when you click their row.

## Why the Old ClickGUI Was Broken

The old file was named `ClickUi.java`, but it contained:

```java
public class ClickGuiScreen
```

In Java, a public class must be in a file with the same name. That means `ClickGuiScreen` must be inside `ClickGuiScreen.java`.

It also imported old or wrong classes:

```java
net.minecraft.client.gui.DrawContext
net.minecraft.client.gui.screen.Screen
net.minecraft.text.Text
net.hermes.client.HermesClient
```

In this project, the correct classes are:

```java
net.minecraft.client.gui.GuiGraphicsExtractor
net.minecraft.client.gui.screens.Screen
net.minecraft.network.chat.Component
net.hermes.client.ExampleModClient
```

## How the ClickGUI Opens

`ModuleManager` creates a separate keybind:

```java
clickGuiKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
        "key.hermes.clickgui",
        InputConstants.Type.KEYSYM,
        InputConstants.KEY_RSHIFT,
        KeyMapping.Category.MISC
));
```

Then, every client tick, it checks whether that key was pressed:

```java
while (clickGuiKey.consumeClick()) {
    client.setScreen(new ClickGuiScreen());
}
```

`client.setScreen(...)` tells Minecraft to open your custom screen.

## How the ClickGUI Draws

Minecraft 26.1.2 screens do not use:

```java
render(DrawContext context, int mouseX, int mouseY, float delta)
```

They use:

```java
extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta)
```

Inside that method, the GUI draws a panel:

```java
context.fill(x1, y1, x2, y2, color);
context.text(this.font, "Hermes", x, y, color, true);
```

Then it loops through all modules:

```java
for (Module module : ExampleModClient.moduleManager.getModules()) {
    ...
}
```

Enabled modules are drawn green. Disabled modules are drawn dark gray.

## How Clicking Toggles Modules

Minecraft 26.1.2 mouse clicks use `MouseButtonEvent`:

```java
public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick)
```

The ClickGUI checks if the left mouse button was used:

```java
if (event.button() != 0) {
    return super.mouseClicked(event, doubleClick);
}
```

Then it checks whether the mouse is inside a module row:

```java
if (isInside(event.x(), event.y(), PANEL_X, y, PANEL_WIDTH, MODULE_HEIGHT)) {
    module.toggle();
    return true;
}
```

When `module.toggle()` runs:

- if the module is off, it calls `enable()`
- if the module is on, it calls `disable()`

That means the ClickGUI uses the same module logic as the keyboard binds.

## How to Add Another Module

Create a new class that extends `Module`:

```java
public class ExampleModule extends Module {
    public ExampleModule() {
        super("Example", GLFW.GLFW_KEY_H);
    }

    @Override
    public void onEnable() {
        // Runs once when enabled.
    }

    @Override
    public void onDisable() {
        // Runs once when disabled.
    }

    @Override
    public void onTick() {
        // Runs every client tick.
    }
}
```

Then register it in `ModuleManager`:

```java
modules.add(new ExampleModule());
```

It will automatically appear in the ClickGUI because the ClickGUI reads the module list from `ExampleModClient.moduleManager`.

## Controls

- `Right Shift`: open ClickGUI
- Left click a module row: toggle that module
- Existing module keys still work:
  - `B`: FullBright
  - `G`: Flight

## Build Check

After changing GUI or module code, run:

```txt
./gradlew.bat build --console=plain
```

If it says `BUILD SUCCESSFUL`, the Java code compiles. For mixins and screens, also launch the client because some issues only show up at runtime.
