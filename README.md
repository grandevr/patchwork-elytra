# Patchwork Glider (Minecraft 1.21.1, NeoForge)

A crude, short-lived elytra stitched together from leather, sailcloth and a red-dyed patch over a bone frame.

* Glides exactly like an elytra (fireworks work too).
* Durability 100 (vanilla elytra: 432), so about 100 seconds of gliding. Change `ModItems.DURABILITY` to tune.
* Unlike an elytra it does not stop at 1 durability: when it runs out it tears apart and is gone.
* Cannot be repaired: no phantom membrane, no anvil combining, no grindstone or crafting-grid combining.
* Cannot be enchanted: no enchanting table, no books on an anvil, so no Mending or Unbreaking.
* No crafting recipe. Only found as a rare extra item in structure chests:

| Chest | Chance per chest |
|---|---|
| Jungle temple | 8% |
| Woodland mansion | 8% |
| Ancient city | 6% |
| Dungeon | 5% |
| Desert temple | 5% |
| Stronghold corridor | 4% |
| Pillager outpost | 4% |
| Shipwreck treasure | 4% |
| Mineshaft | 3% |

Chances live in `src/main/resources/data/patchworkglider/loot_modifiers/*.json` (`random_chance`).

## Building

Needs Java 21 and internet access to maven.neoforged.net and Mojang's servers.

```
./gradlew build
```

The jar is written to `build/libs/patchworkglider-1.21.1-1.0.0.jar`. Drop it in your `mods` folder.
`./gradlew runClient` starts a test client; the glider is in the Tools & Utilities creative tab.
