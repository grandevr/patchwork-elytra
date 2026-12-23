package net.patchworkglider.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.patchworkglider.Config;
import net.patchworkglider.PatchworkGliderItem;

/**
 * Adds one {@code item} to the loot when the conditions pass (normally a loot table id) and a roll
 * of {@code chance} times the configured rarity multiplier succeeds.
 */
public class AddItemModifier extends LootModifier {
    public static final MapCodec<AddItemModifier> CODEC = RecordCodecBuilder.mapCodec(inst -> codecStart(inst)
            .and(BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(m -> m.item))
            .and(Codec.floatRange(0, 1).fieldOf("chance").forGetter(m -> m.chance))
            .apply(inst, AddItemModifier::new));

    private final Item item;
    private final float chance;

    public AddItemModifier(LootItemCondition[] conditions, Item item, float chance) {
        super(conditions);
        this.item = item;
        this.chance = chance;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        float finalChance = Math.min(1.0f, chance * Config.LOOT_RARITY.get().multiplier);
        if (finalChance > 0 && context.getRandom().nextFloat() < finalChance) {
            ItemStack stack = new ItemStack(item);
            if (stack.getItem() instanceof PatchworkGliderItem) {
                PatchworkGliderItem.syncMaxDamage(stack);
            }
            generatedLoot.add(stack);
        }
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
