package com.example.testmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class TestMod implements ModInitializer {
    public static final String MOD_ID = "testmod";

    public static final Item TEST_WAND = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "test_wand"),
            new Item(new Item.Settings().maxCount(1)) {
                @Override
                public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
                    if (!world.isClient) {
                        user.addVelocity(0, 1.2, 0);
                        user.velocityModified = true;
                        user.sendMessage(Text.literal("§aЖезл сработал! Взлетаем!"), true);
                    }
                    return TypedActionResult.success(user.getStackInHand(hand));
                }
            }
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(TEST_WAND);
        });
    }
}
