package net.patchworkglider;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.patchworkglider.loot.ModLootModifiers;

@Mod(PatchworkGlider.MODID)
public class PatchworkGlider {
    public static final String MODID = "patchworkglider";

    public PatchworkGlider(IEventBus modBus) {
        ModItems.ITEMS.register(modBus);
        ModLootModifiers.SERIALIZERS.register(modBus);
        modBus.addListener(PatchworkGlider::addToCreativeTab);
    }

    // Creative-mode only (handy for testing); there is no survival recipe.
    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.PATCHWORK_GLIDER.get());
        }
    }
}
