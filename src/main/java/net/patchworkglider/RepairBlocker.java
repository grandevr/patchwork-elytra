package net.patchworkglider;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.GrindstoneEvent;

/** Blocks the workstation paths that would otherwise repair or enchant the glider. */
@EventBusSubscriber(modid = PatchworkGlider.MODID, bus = EventBusSubscriber.Bus.GAME)
public final class RepairBlocker {

    private static boolean isGlider(ItemStack stack) {
        return stack.is(ModItems.PATCHWORK_GLIDER.get());
    }

    /**
     * Anvil: nothing may go in the second slot next to a glider (no combining, no material repair,
     * no enchanted books), and a glider can't be used as the second item either.
     * Renaming (glider alone in the first slot) is still allowed, since it doesn't repair anything.
     */
    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        if (event.getRight().isEmpty()) {
            return;
        }
        if (isGlider(event.getLeft()) || isGlider(event.getRight())) {
            event.setCanceled(true);
        }
    }

    /** Grindstone: combining two damaged gliders would repair them. */
    @SubscribeEvent
    public static void onGrindstonePlace(GrindstoneEvent.OnPlaceItem event) {
        ItemStack top = event.getTopItem();
        ItemStack bottom = event.getBottomItem();
        if (!top.isEmpty() && !bottom.isEmpty() && (isGlider(top) || isGlider(bottom))) {
            event.setCanceled(true);
        }
    }

    private RepairBlocker() {}
}
