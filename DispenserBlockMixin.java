package com.example.maydo.mixin;

import com.example.maydo.MayDoMod;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.DropperBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DispenserBlock.class)
public class DispenserBlockMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void maydo$heard(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        MayDoMod.record(level, pos, state.getBlock() instanceof DropperBlock ? "Dropper" : "Dispenser");
    }
}
