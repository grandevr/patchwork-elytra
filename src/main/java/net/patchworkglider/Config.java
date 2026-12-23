package net.patchworkglider;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Player-editable settings: config/patchworkglider-common.toml, or Mods > Patchwork Glider > Config in game. */
public final class Config {

    public enum LootRarity {
        OFF(0.0f),
        SUPER_RARE(0.25f),
        RARE(1.0f),
        COMMON(3.0f);

        /** Multiplier applied to each chest's base chance. */
        public final float multiplier;

        LootRarity(float multiplier) {
            this.multiplier = multiplier;
        }
    }

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue DURABILITY = BUILDER
            .comment("How long the glider lasts. One point is used per second of gliding, so 300 = 5 minutes. A vanilla elytra has 432.")
            .translation("patchworkglider.configuration.durability")
            .defineInRange("durability", 300, 1, 10000);

    public static final ModConfigSpec.EnumValue<LootRarity> LOOT_RARITY = BUILDER
            .comment("How often gliders show up in structure chests: OFF, SUPER_RARE, RARE or COMMON.",
                    "RARE is roughly 3-8% per chest depending on the structure, SUPER_RARE is a quarter of that, COMMON is three times that.")
            .translation("patchworkglider.configuration.lootRarity")
            .defineEnum("lootRarity", LootRarity.RARE);

    public static final ModConfigSpec.BooleanValue CRAFTING_RECIPE = BUILDER
            .comment("Whether the glider can be crafted. Takes effect when a world is loaded, or after /reload.")
            .translation("patchworkglider.configuration.craftingRecipe")
            .define("craftingRecipe", true);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {}
}
