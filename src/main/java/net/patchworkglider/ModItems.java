package net.patchworkglider;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    /** Vanilla elytra has 432. One point is lost per second of gliding, so this is 5 minutes of flight. */
    public static final int DURABILITY = 300;

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PatchworkGlider.MODID);

    public static final DeferredItem<PatchworkGliderItem> PATCHWORK_GLIDER = ITEMS.register("patchwork_glider",
            () -> new PatchworkGliderItem(new Item.Properties()
                    .durability(DURABILITY)
                    .rarity(Rarity.UNCOMMON)));

    private ModItems() {}
}
