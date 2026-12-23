package net.patchworkglider.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.patchworkglider.PatchworkGlider;

/** Adds the Config button for this mod in the Mods list. */
@Mod(value = PatchworkGlider.MODID, dist = Dist.CLIENT)
public class PatchworkGliderClient {
    public PatchworkGliderClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
