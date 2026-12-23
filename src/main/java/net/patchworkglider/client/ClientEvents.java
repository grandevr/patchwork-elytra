package net.patchworkglider.client;

import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.patchworkglider.PatchworkGlider;

/**
 * Adds the wing layer everywhere vanilla draws elytra wings: players, armor stands and humanoid
 * mobs (a zombie or skeleton can pick a glider up and wear it).
 */
@EventBusSubscriber(modid = PatchworkGlider.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEvents {

    @SubscribeEvent
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model skin : event.getSkins()) {
            Object renderer = event.getSkin(skin);
            if (renderer instanceof PlayerRenderer playerRenderer) {
                playerRenderer.addLayer(new PatchworkGliderLayer<>(playerRenderer, event.getEntityModels()));
            }
        }
        for (EntityType<?> type : event.getEntityTypes()) {
            EntityRenderer<?> renderer = event.getRenderer((EntityType) type);
            if (renderer instanceof ArmorStandRenderer armorStand) {
                armorStand.addLayer(new PatchworkGliderLayer<>(armorStand, event.getEntityModels()));
            } else if (renderer instanceof HumanoidMobRenderer humanoid) {
                humanoid.addLayer(new PatchworkGliderLayer(humanoid, event.getEntityModels()));
            }
        }
    }

    private ClientEvents() {}
}
