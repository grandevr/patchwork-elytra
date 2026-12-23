package net.patchworkglider;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.Enchantment;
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

    @Override
    public int getMaxDamage(ItemStack stack) {
        return Config.SPEC.isLoaded() ? Config.DURABILITY.get() : super.getMaxDamage(stack);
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
