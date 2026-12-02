package dev.carter.triggerassist;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public final class TriggerAssistClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(
                    Identifier.fromNamespaceAndPath("cart3r_trigger_assist", "main"));

    private static final KeyMapping F4_TOGGLE = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.cart3r_trigger_assist.toggle_f4",
                    InputConstants.Type.KEYBOARD,
                    GLFW.GLFW_KEY_F4,
                    CATEGORY));

    // Configure a Pojav on-screen control to send G for a touch toggle.
    private static final KeyMapping TOUCH_G = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.cart3r_trigger_assist.touch_g",
                    InputConstants.Type.KEYBOARD,
                    GLFW.GLFW_KEY_G,
                    CATEGORY));

    private static boolean enabled = false;
    private static int lastAttackTick = -1;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (F4_TOGGLE.consumeClick()) {
                toggle(client);
            }
            while (TOUCH_G.consumeClick()) {
                toggle(client);
            }

            if (!enabled || client.player == null || client.level == null
                    || client.gameMode == null || client.screen != null
                    || client.isPaused()) {
                return;
            }

            if (!(client.hitResult instanceof EntityHitResult hit)
                    || !(hit.getEntity() instanceof LivingEntity target)
                    || target == client.player
                    || !target.isAlive()) {
                return;
            }

            // Prevent more than one attack in the same client tick.
            if (lastAttackTick == client.player.tickCount) {
                return;
            }

            // Require a fully charged vanilla attack cooldown.
            if (client.player.getAttackStrengthScale(0.0F) < 1.0F) {
                return;
            }

            // Conservative falling/critical window. Server rules remain authoritative.
            if (!isCriticalWindow(client)) {
                return;
            }

            client.gameMode.attack(client.player, target);
            client.player.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
            lastAttackTick = client.player.tickCount;
        });
    }

    private static void toggle(Minecraft client) {
        enabled = !enabled;
        if (client.player != null) {
            client.player.displayClientMessage(
                    Component.literal("CART3R Trigger Assist: " + (enabled ? "ON" : "OFF")),
                    true);
        }
    }

    private static boolean isCriticalWindow(Minecraft client) {
        var player = client.player;
        return player != null
                && !player.onGround()
                && player.fallDistance > 0.0F
                && !player.isInWater()
                && !player.isPassenger()
                && !player.onClimbable()
                && !player.isSprinting();
    }
}
