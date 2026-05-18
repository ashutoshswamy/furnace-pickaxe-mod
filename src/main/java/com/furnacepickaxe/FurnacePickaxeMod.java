package com.furnacepickaxe;

import com.furnacepickaxe.config.FurnacePickaxeConfig;
import com.furnacepickaxe.registry.ModItems;
import com.furnacepickaxe.registry.ModLootModifiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FurnacePickaxeMod.MOD_ID)
public class FurnacePickaxeMod {
    public static final String MOD_ID = "furnace_pickaxe";

    public FurnacePickaxeMod() {
        // Register all mod content on the mod event bus.
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModLootModifiers.LOOT_MODIFIER_SERIALIZERS.register(modEventBus);

        // Register common config so behavior can be tuned by pack/server owners.
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, FurnacePickaxeConfig.SPEC);
    }
}
