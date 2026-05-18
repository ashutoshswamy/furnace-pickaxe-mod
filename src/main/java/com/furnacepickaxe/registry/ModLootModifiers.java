package com.furnacepickaxe.registry;

import com.furnacepickaxe.FurnacePickaxeMod;
import com.furnacepickaxe.loot.AutoSmeltLootModifier;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModLootModifiers {
    private ModLootModifiers() {
    }

    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, FurnacePickaxeMod.MOD_ID);

    public static final RegistryObject<Codec<AutoSmeltLootModifier>> AUTO_SMELT =
            LOOT_MODIFIER_SERIALIZERS.register("auto_smelt", () -> AutoSmeltLootModifier.CODEC);
}
