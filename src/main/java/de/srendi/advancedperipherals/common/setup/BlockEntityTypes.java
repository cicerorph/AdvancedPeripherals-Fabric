package de.srendi.advancedperipherals.common.setup;

import de.srendi.advancedperipherals.AdvancedPeripherals;
import de.srendi.advancedperipherals.common.blocks.blockentities.BlockReaderEntity;
import de.srendi.advancedperipherals.common.blocks.blockentities.ChatBoxEntity;
import de.srendi.advancedperipherals.common.blocks.blockentities.EnvironmentDetectorEntity;
import de.srendi.advancedperipherals.common.blocks.blockentities.GeoScannerEntity;
import de.srendi.advancedperipherals.common.blocks.blockentities.NBTStorageEntity;
import de.srendi.advancedperipherals.common.blocks.blockentities.PlayerDetectorEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class BlockEntityTypes {

    public static final RegistryEntry<BlockEntityType<EnvironmentDetectorEntity>> ENVIRONMENT_DETECTOR = new RegistryEntry<>();
    public static final RegistryEntry<BlockEntityType<ChatBoxEntity>> CHAT_BOX = new RegistryEntry<>();
    public static final RegistryEntry<BlockEntityType<PlayerDetectorEntity>> PLAYER_DETECTOR = new RegistryEntry<>();
    public static final RegistryEntry<BlockEntityType<BlockReaderEntity>> BLOCK_READER = new RegistryEntry<>();
    public static final RegistryEntry<BlockEntityType<GeoScannerEntity>> GEO_SCANNER = new RegistryEntry<>();
    public static final RegistryEntry<BlockEntityType<NBTStorageEntity>> NBT_STORAGE = new RegistryEntry<>();

    private BlockEntityTypes() {
    }

    public static void register() {
        ENVIRONMENT_DETECTOR.set(register("environment_detector",
                FabricBlockEntityTypeBuilder.create(EnvironmentDetectorEntity::new, Blocks.ENVIRONMENT_DETECTOR.get()).build()));
        CHAT_BOX.set(register("chat_box",
                FabricBlockEntityTypeBuilder.create(ChatBoxEntity::new, Blocks.CHAT_BOX.get()).build()));
        PLAYER_DETECTOR.set(register("player_detector",
                FabricBlockEntityTypeBuilder.create(PlayerDetectorEntity::new, Blocks.PLAYER_DETECTOR.get()).build()));
        BLOCK_READER.set(register("block_reader",
                FabricBlockEntityTypeBuilder.create(BlockReaderEntity::new, Blocks.BLOCK_READER.get()).build()));
        GEO_SCANNER.set(register("geo_scanner",
                FabricBlockEntityTypeBuilder.create(GeoScannerEntity::new, Blocks.GEO_SCANNER.get()).build()));
        NBT_STORAGE.set(register("nbt_storage",
                FabricBlockEntityTypeBuilder.create(NBTStorageEntity::new, Blocks.NBT_STORAGE.get()).build()));
    }

    private static <T extends BlockEntity> BlockEntityType<T> register(String name, BlockEntityType<T> type) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, AdvancedPeripherals.getRL(name), type);
    }

    public static BlockEntityType<?>[] all() {
        return new BlockEntityType<?>[]{
                ENVIRONMENT_DETECTOR.get(),
                CHAT_BOX.get(),
                PLAYER_DETECTOR.get(),
                BLOCK_READER.get(),
                GEO_SCANNER.get(),
                NBT_STORAGE.get()
        };
    }
}
