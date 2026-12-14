package net.twostone13c.tutorialmod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

public class BedrockPickaxeItem extends Item {
	public BedrockPickaxeItem(Properties properties) {
		super(properties);
	}

	@Override
	public boolean mineBlock(@NonNull ItemStack itemStack, @NonNull Level level, BlockState state, @NonNull BlockPos pos, @NonNull LivingEntity owner) {
		if (state.is(Blocks.BEDROCK))
			return super.mineBlock(itemStack, level, state, pos, owner);

		return true;
	}
}
