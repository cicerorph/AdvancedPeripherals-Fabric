package de.srendi.advancedperipherals.common.setup;

import de.srendi.advancedperipherals.common.blocks.PlayerDetectorBlock;
import de.srendi.advancedperipherals.common.blocks.base.APBlockEntityBlock;
import de.srendi.advancedperipherals.common.blocks.base.BaseBlock;import de.srendi.advancedperipherals.AdvancedPeripherals;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public final class Blocks {

    public static final RegistryEntry<Block> ENVIRONMENT_DETECTOR = new RegistryEntry<>();
    public static final RegistryEntry<Block> CHAT_BOX = new RegistryEntry<>();
    public static final RegistryEntry<Block> PLAYER_DETECTOR = new RegistryEntry<>();
    public static final RegistryEntry<Block> BLOCK_READER = new RegistryEntry<>();
    public static final RegistryEntry<Block> GEO_SCANNER = new RegistryEntry<>();
    public static final RegistryEntry<Block> NBT_STORAGE = new RegistryEntry<>();
    public static final RegistryEntry<Block> PERIPHERAL_CASING = new RegistryEntry<>();

    private Blocks() {
    }

    public static void register() {
        ENVIRONMENT_DETECTOR.set(register("environment_detector", properties ->
                new APBlockEntityBlock<>(() -> BlockEntityTypes.ENVIRONMENT_DETECTOR.get(), false, properties)));
        CHAT_BOX.set(register("chat_box", properties ->
                new APBlockEntityBlock<>(() -> BlockEntityTypes.CHAT_BOX.get(), true, properties)));
        PLAYER_DETECTOR.set(register("player_detector", PlayerDetectorBlock::new));
        BLOCK_READER.set(register("block_reader", properties ->
                new APBlockEntityBlock<>(() -> BlockEntityTypes.BLOCK_READER.get(), true, properties)));
        GEO_SCANNER.set(register("geo_scanner", properties ->
                new APBlockEntityBlock<>(() -> BlockEntityTypes.GEO_SCANNER.get(), false, properties)));
        NBT_STORAGE.set(register("nbt_storage", properties ->
                new APBlockEntityBlock<>(() -> BlockEntityTypes.NBT_STORAGE.get(), false, properties)));
        PERIPHERAL_CASING.set(register("peripheral_casing", BaseBlock::new));
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory) {
        Identifier identifier = AdvancedPeripherals.getRL(name);
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, identifier);
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
                .setId(blockKey)
                .sound(SoundType.METAL)
                .mapColor(DyeColor.GRAY)
                .strength(1.0F, 5.0F)
                .noOcclusion()
                .requiresCorrectToolForDrops();

        Block block = factory.apply(properties);
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, identifier);
        Item.Properties itemProperties = new Item.Properties()
                .setId(itemKey)
                .useBlockDescriptionPrefix();
        Registry.register(BuiltInRegistries.ITEM, itemKey, new BlockItem(block, itemProperties));
        return block;
    }
}
