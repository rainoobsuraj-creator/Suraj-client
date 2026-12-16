
package com.suraj.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SurajClient implements ClientModInitializer {

    private KeyBinding openMenu;

    @Override
    public void onInitializeClient() {

        ModuleManager.init();

        openMenu = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.surajclient.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
        });

        System.out.println("[Suraj Client] Loaded!");
    }
}
