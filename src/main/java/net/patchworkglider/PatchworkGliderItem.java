package net.patchworkglider;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

/**
 * An elytra substitute with low durability that cannot be repaired or enchanted.
 * Unlike a real elytra it does not stop at 1 durability: when it runs out it tears apart.
 */
public class PatchworkGliderItem extends ElytraItem {

    public PatchworkGliderItem(Properties properties) {
        super(properties);
    }

    // ---- Durability (from the config) -------------------------------------

    /**
     * Keeps each glider's max durability in step with the durability setting. It is written onto
     * the stack on the server, so clients (whose own config may differ) always show the server's
     * value. When the setting changes, the wear is scaled so a half-worn glider stays half-worn
     * instead of suddenly breaking or getting a free repair.
     */
    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!level.isClientSide && Config.SPEC.isLoaded()) {
            syncMaxDamage(stack);
        }
    }

    public static void syncMaxDamage(ItemStack stack) {
        int wanted = Config.DURABILITY.get();
        int current = stack.getMaxDamage();
        if (current == wanted || current <= 0) {
            return;
        }
        int damage = stack.getDamageValue();
        int scaled = (int) Math.round((double) damage * wanted / current);
        stack.set(DataComponents.MAX_DAMAGE, wanted);
        // Never let the rescale itself destroy a glider that still had durability left.
        stack.setDamageValue(Math.min(scaled, wanted - 1));
    }

    // ---- Flight -------------------------------------------------------------

    @Override
    public boolean canElytraFly(ItemStack stack, LivingEntity entity) {
        return !stack.isEmpty();
    }

    @Override
    public boolean elytraFlightTick(ItemStack stack, LivingEntity entity, int flightTicks) {
        if (!entity.level().isClientSide) {
            int nextFlightTick = flightTicks + 1;
            if (nextFlightTick % 10 == 0) {
                if (nextFlightTick % 20 == 0) {
                    // Breaks (and disappears) when the last point is used.
                    stack.hurtAndBreak(1, entity, EquipmentSlot.CHEST);
                }
                entity.gameEvent(GameEvent.ELYTRA_GLIDE);
            }
        }
        return true;
    }

    // ---- No repairing -------------------------------------------------------

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack repairCandidate) {
        return false; // no phantom membrane (or anything else) in the anvil
    }

    @Override
    public boolean isRepairable(ItemStack stack) {
        return false; // no combining two in the crafting grid
    }

    // ---- No enchanting ------------------------------------------------------

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return false;
    }

    @Override
    public int getEnchantmentValue() {
        return 0;
    }

    @Override
    public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
        return false;
    }

    @Override
    public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
        return false;
    }

    @Override
    public boolean isPrimaryItemFor(ItemStack stack, Holder<Enchantment> enchantment) {
        return false;
    }

    // ---- Tooltip ------------------------------------------------------------

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.patchworkglider.patchwork_glider.desc").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.patchworkglider.patchwork_glider.warning").withStyle(ChatFormatting.DARK_RED));
        super.appendHoverText(stack, context, tooltip, flag);
    }
}
