package de.srendi.advancedperipherals.common.setup;

import de.srendi.advancedperipherals.AdvancedPeripherals;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class CreativeTabs {
    private CreativeTabs() {
    }

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, AdvancedPeripherals.getRL("main"),
                CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                        .title(Component.translatable("itemGroup.advancedperipherals"))
                        .icon(() -> new ItemStack(Blocks.PERIPHERAL_CASING.get()))
                        .displayItems((parameters, output) -> {
                            output.accept(Blocks.PERIPHERAL_CASING.get());
                            output.accept(Blocks.ENVIRONMENT_DETECTOR.get());
                            output.accept(Blocks.CHAT_BOX.get());
                            output.accept(Blocks.PLAYER_DETECTOR.get());
                            output.accept(Blocks.BLOCK_READER.get());
                            output.accept(Blocks.GEO_SCANNER.get());
                            output.accept(Blocks.NBT_STORAGE.get());
                        })
                        .build());
    }
}
