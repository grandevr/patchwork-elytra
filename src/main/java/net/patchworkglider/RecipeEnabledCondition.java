package net.patchworkglider;

import com.mojang.serialization.MapCodec;

import net.neoforged.neoforge.common.conditions.ICondition;

/** Recipe condition that follows the craftingRecipe setting. */
public final class RecipeEnabledCondition implements ICondition {
    public static final RecipeEnabledCondition INSTANCE = new RecipeEnabledCondition();
    public static final MapCodec<RecipeEnabledCondition> CODEC = MapCodec.unit(INSTANCE);

    private RecipeEnabledCondition() {}

    @Override
    public boolean test(IContext context) {
        return Config.CRAFTING_RECIPE.get();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}
