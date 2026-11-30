package de.srendi.advancedperipherals.common.blocks.base;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class APBlockEntityBlock<T extends BlockEntity> extends BaseBlockEntityBlock {

    private final Supplier<BlockEntityType<T>> blockEntityType;

    public APBlockEntityBlock(Supplier<BlockEntityType<T>> blockEntityType, boolean ticking, BlockBehaviour.Properties properties) {
        super(ticking, properties);
        this.blockEntityType = blockEntityType;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return blockEntityType.get().create(pos, state);
    }
}
