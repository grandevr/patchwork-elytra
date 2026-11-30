package net.patchworkglider.client;

import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.patchworkglider.PatchworkGlider;

@EventBusSubscriber(modid = PatchworkGlider.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model skin : event.getSkins()) {
            Object renderer = event.getSkin(skin);
            if (renderer instanceof PlayerRenderer playerRenderer) {
                playerRenderer.addLayer(new PatchworkGliderLayer<>(playerRenderer, event.getEntityModels()));
            }
        }
        Object armorStand = event.getRenderer(EntityType.ARMOR_STAND);
        if (armorStand instanceof ArmorStandRenderer armorStandRenderer) {
            armorStandRenderer.addLayer(new PatchworkGliderLayer<>(armorStandRenderer, event.getEntityModels()));
        }
    }

    private ClientEvents() {}
}
