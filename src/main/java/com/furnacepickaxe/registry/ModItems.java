package com.furnacepickaxe.registry;

import com.furnacepickaxe.FurnacePickaxeMod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    private ModItems() {
    }

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, FurnacePickaxeMod.MOD_ID);

    public static final RegistryObject<Item> FURNACE_PICKAXE = ITEMS.register("furnace_pickaxe",
            () -> new PickaxeItem(Tiers.IRON, 1, -2.8F, new Item.Properties()));
}
