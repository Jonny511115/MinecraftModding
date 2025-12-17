package net.jonny5.tutorialmod.event;

import net.jonny5.tutorialmod.component.ModDataComponents;
import net.jonny5.tutorialmod.item.custom.AreaClearToolItem;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class ClientScrollEvents {

    @SubscribeEvent
    public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        // Only care about main hand
        ItemStack stack = mc.player.getMainHandItem();
        if (!(stack.getItem() instanceof AreaClearToolItem)) return;

        // Must be holding shift
        if (!mc.player.isShiftKeyDown()) return;

        // Read current range
        Integer storedRange = stack.getComponents().get(ModDataComponents.RANGE.get());
        int range = storedRange != null ? storedRange : 1;

        // Adjust based on scroll direction
        if (event.getDeltaY() > 0) {
            range++;
        } else if (event.getDeltaY() < 0) {
            range--;
        }

        // Clamp to 1..3 (3 = 7x7)
        range = Math.max(0, Math.min(range, 3));

        // Save back to the item
        stack.set(ModDataComponents.RANGE.get(), range);

        // Feedback
        mc.player.displayClientMessage(
                Component.literal("Area size: " + (range * 2 + 1) + "x" + (range * 2 + 1)),
                true
        );

        // Prevent hotbar scrolling
        event.setCanceled(true);
    }
}
