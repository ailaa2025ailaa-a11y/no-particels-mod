package com.jaafar.noparticles;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class JaafarNoParticles implements ClientModInitializer {
    public static boolean particlesDisabled = true;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.jaafar-no-particles.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                particlesDisabled = !particlesDisabled;
                if (client.player != null) {
                    client.player.sendMessage(
                            net.minecraft.text.Text.literal("[JAFAAR NO PARTICLES] " +
                                    (particlesDisabled ? "Particles: OFF" : "Particles: ON")),
                            true
                    );
                }
            }
        });
    }
}
