package com.furnacepickaxe.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class FurnacePickaxeConfig {
    private FurnacePickaxeConfig() {
    }

    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ENABLE_AUTO_SMELT = BUILDER
            .comment("Enable or disable Furnace Pickaxe auto-smelting behavior.")
            .define("enableAutoSmelt", true);

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
