
package de.relaxoo.threebypickaxe;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class ModMining {

    private ModMining() {}

    private static final ThreadLocal<Direction> BREAK_DIRECTION =
            new ThreadLocal<>();

    private static final ThreadLocal<Boolean> IS_MINING =
            ThreadLocal.withInitial(() -> false);

    public static void initialize() {

        PlayerBlockBreakEvents.BEFORE.register(
                (level, player, pos, state, blockEntity) -> {

                    if (IS_MINING.get()) {
                        return true;
                    }

                    HitResult hit = player.pick(5.0D, 0.0F, false);

                    if (hit instanceof BlockHitResult blockHit
                            && blockHit.getBlockPos().equals(pos)) {
                        BREAK_DIRECTION.set(blockHit.getDirection());
                    } else {
                        BREAK_DIRECTION.set(player.getDirection());
                    }

                    return true;
                }
        );

        PlayerBlockBreakEvents.AFTER.register(
                (level, player, pos, state, blockEntity) -> {

                    if (IS_MINING.get()) {
                        return;
                    }

                    if (!(level instanceof ServerLevel)) {
                        BREAK_DIRECTION.remove();
                        return;
                    }

                    if (!(player instanceof ServerPlayer serverPlayer)) {
                        BREAK_DIRECTION.remove();
                        return;
                    }

                    ItemStack tool = player.getMainHandItem();

                    if (!tool.is(ModItems.THREEBY_PICKAXE)) {
                        BREAK_DIRECTION.remove();
                        return;
                    }

                    Direction direction = BREAK_DIRECTION.get();
                    BREAK_DIRECTION.remove();

                    if (direction == null) {
                        direction = player.getDirection();
                    }

                    IS_MINING.set(true);

                    try {
                        mineArea(serverPlayer, pos, direction);
                    } finally {
                        IS_MINING.remove();
                        BREAK_DIRECTION.remove();
                    }
                }
        );

        ThreeX3Drill.LOGGER.info("3x3 mining initialized!");
    }

    private static void mineArea(
            ServerPlayer player,
            BlockPos center,
            Direction direction
    ) {

        Direction.Axis axis = direction.getAxis();
        ServerLevel level = player.level();

        for (int a = -1; a <= 1; a++) {
            for (int b = -1; b <= 1; b++) {

                if (a == 0 && b == 0) {
                    continue;
                }

                BlockPos target;

                if (axis == Direction.Axis.X) {
                    target = center.offset(0, a, b);
                } else if (axis == Direction.Axis.Y) {
                    target = center.offset(a, 0, b);
                } else {
                    target = center.offset(a, b, 0);
                }

                BlockState targetState = level.getBlockState(target);

                if (targetState.isAir()) {
                    continue;
                }

                if (targetState.getDestroySpeed(level, target) < 0) {
                    continue;
                }

                player.gameMode.destroyBlock(target);
            }
        }
    }
}
