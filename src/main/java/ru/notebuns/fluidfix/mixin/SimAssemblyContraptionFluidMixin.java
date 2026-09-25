package ru.notebuns.fluidfix.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The Physics Assembler asks movementAllowed for every block it wants to take. Any
 * block with a fluid in it (source, flowing, waterlogged) is refused here, so water and
 * lava never become part of a physics sub-level. Targeted by name, so the mod compiles
 * without Create Simulated; require = 0 keeps the game running if the method moves.
 */
@Mixin(targets = "dev.simulated_team.simulated.util.assembly.SimAssemblyContraption", remap = false)
public abstract class SimAssemblyContraptionFluidMixin {

    @Inject(
            method = "movementAllowed(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Z",
            at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private void fluidfix$denyFluidBlocks(BlockState state, Level level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (state != null && !state.getFluidState().isEmpty()) {
            cir.setReturnValue(false);
        }
    }
}
