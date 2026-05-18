package com.furnacepickaxe.loot;

import com.furnacepickaxe.config.FurnacePickaxeConfig;
import com.furnacepickaxe.registry.ModItems;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class AutoSmeltLootModifier extends LootModifier {
    // Codec used by Forge to decode the JSON loot modifier entry.
    public static final Codec<AutoSmeltLootModifier> CODEC = RecordCodecBuilder.create(instance ->
            codecStart(instance).apply(instance, AutoSmeltLootModifier::new));

    public AutoSmeltLootModifier(LootItemCondition[] conditionsIn) {
        super(conditionsIn);
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (!FurnacePickaxeConfig.ENABLE_AUTO_SMELT.get()) {
            return generatedLoot;
        }

        ItemStack tool = context.getParamOrNull(LootContextParams.TOOL);
        if (tool == null || !tool.is(ModItems.FURNACE_PICKAXE.get())) {
            return generatedLoot;
        }

        // Silk Touch should preserve normal block behavior and bypass smelting.
        if (EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SILK_TOUCH, tool) > 0) {
            return generatedLoot;
        }

        ServerLevel serverLevel = context.getLevel();

        ObjectArrayList<ItemStack> processedLoot = new ObjectArrayList<>();

        for (ItemStack stack : generatedLoot) {
            ItemStack smelted = getSmeltedResult(stack, serverLevel);
            if (smelted.isEmpty()) {
                mergeStack(processedLoot, stack.copy());
                continue;
            }

            // Keep original drop scaling (including Fortune effects) by multiplying output by input count.
            ItemStack totalSmelted = smelted.copy();
            totalSmelted.setCount(smelted.getCount() * stack.getCount());
            mergeStack(processedLoot, totalSmelted);
        }

        return processedLoot;
    }

    private static ItemStack getSmeltedResult(ItemStack input, ServerLevel level) {
        if (input.isEmpty()) {
            return ItemStack.EMPTY;
        }

        SimpleContainer inventory = new SimpleContainer(input.copyWithCount(1));
        Optional<SmeltingRecipe> recipe = level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, inventory, level);

        if (recipe.isEmpty()) {
            return ItemStack.EMPTY;
        }

        return recipe.get().assemble(inventory, level.registryAccess());
    }

    private static void mergeStack(ObjectArrayList<ItemStack> list, ItemStack stackToMerge) {
        for (ItemStack existing : list) {
            if (ItemStack.isSameItemSameTags(existing, stackToMerge)) {
                existing.grow(stackToMerge.getCount());
                return;
            }
        }
        list.add(stackToMerge);
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
