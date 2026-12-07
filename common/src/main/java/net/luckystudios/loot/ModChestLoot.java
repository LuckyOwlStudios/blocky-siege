package net.luckystudios.loot;

import net.luckystudios.init.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;

import java.util.Map;

/**
 * Extra pools added on top of vanilla chest loot tables (nothing is replaced). Each loader calls
 * {@link #poolFor(ResourceLocation)} from its own loot table hook.
 */
public class ModChestLoot {
    /** Chance of one fort banner pattern per chest, similar to the Snout pattern in bastions. */
    private static final Map<ResourceLocation, Float> FORT_PATTERN_CHANCE = Map.of(
            ResourceLocation.withDefaultNamespace("chests/bastion_other"), 0.1f,
            ResourceLocation.withDefaultNamespace("chests/bastion_treasure"), 0.1f,
            ResourceLocation.withDefaultNamespace("chests/nether_bridge"), 0.1f);

    /** @return the pool to add to the given loot table, or null if the table isn't modified */
    public static LootPool.Builder poolFor(ResourceLocation tableId) {
        Float chance = FORT_PATTERN_CHANCE.get(tableId);
        if (chance == null) return null;
        return LootPool.lootPool()
                .setRolls(net.minecraft.world.level.storage.loot.providers.number.ConstantValue.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(chance))
                .add(LootItem.lootTableItem(ModItems.FORT_BANNER_PATTERN.get()));
    }
}
