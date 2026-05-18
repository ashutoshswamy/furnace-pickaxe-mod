package com.furnacepickaxe.event;

import com.furnacepickaxe.FurnacePickaxeMod;
import com.furnacepickaxe.config.FurnacePickaxeConfig;
import com.furnacepickaxe.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FurnacePickaxeMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MiningEffectsHandler {
    private MiningEffectsHandler() {
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        if (!FurnacePickaxeConfig.ENABLE_AUTO_SMELT.get()) {
            return;
        }

        if (!(event.getLevel() instanceof ServerLevel serverLevel)) {
            return;
        }

        ItemStack tool = event.getPlayer().getMainHandItem();
        if (!tool.is(ModItems.FURNACE_PICKAXE.get())) {
            return;
        }

        if (EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SILK_TOUCH, tool) > 0) {
            return;
        }

        BlockPos pos = event.getPos();

        // Audio/visual feedback for the smelting action.
        serverLevel.sendParticles(
                ParticleTypes.FLAME,
                pos.getX() + 0.5D,
                pos.getY() + 0.5D,
                pos.getZ() + 0.5D,
                10,
                0.2D,
                0.2D,
                0.2D,
                0.02D
        );

        serverLevel.playSound(
                null,
                pos,
                SoundEvents.FURNACE_FIRE_CRACKLE,
                SoundSource.PLAYERS,
                0.7F,
                0.95F + (serverLevel.random.nextFloat() * 0.1F)
        );
    }
}
