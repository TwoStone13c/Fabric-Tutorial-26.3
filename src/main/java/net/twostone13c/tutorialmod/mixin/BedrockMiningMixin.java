package net.twostone13c.tutorialmod.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.twostone13c.tutorialmod.item.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public abstract class BedrockMiningMixin {
	@Inject(method = "getDestroyProgress", at = @At("HEAD"), cancellable = true)
	private void tutorialmod$allowObsidianPickaxeToMineBedrock(
			BlockState state,
			Player player,
			BlockGetter level,
			BlockPos pos,
			CallbackInfoReturnable<Float> cir
	) {
		boolean pickaxeThatCanBreakBedrock = player.getMainHandItem().is(ModItems.OBSIDIAN_PICKAXE) || player.getMainHandItem().is(ModItems.BEDROCK_PICKAXE);
		if (state.is(Blocks.BEDROCK)
				&& !player.isCreative()
				&& pickaxeThatCanBreakBedrock) {
			float miningSpeed = player.getDestroySpeed(Blocks.OBSIDIAN.defaultBlockState());
			cir.setReturnValue(miningSpeed / 50.0F / 30.0F);
		}
	}
}
