package net.patchworkglider;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    /**
     * Registered default. The live value comes from {@link Config#DURABILITY}
     * and is written onto each stack by {@link PatchworkGliderItem#syncMaxDamage}.
     */
    public static final int DEFAULT_DURABILITY = 300;

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(PatchworkGlider.MODID);

    public static final DeferredItem<PatchworkGliderItem> PATCHWORK_GLIDER = ITEMS.register("patchwork_glider",
            () -> new PatchworkGliderItem(new Item.Properties()
                    .durability(DEFAULT_DURABILITY)
                    .rarity(Rarity.UNCOMMON)));

    private ModItems() {}
}
