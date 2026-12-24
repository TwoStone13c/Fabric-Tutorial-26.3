package net.twostone13c.tutorialmod.block.custom;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.twostone13c.tutorialmod.item.ModItems;
import org.jspecify.annotations.NonNull;

public class StrawberryCropBlock extends CropBlock {
	public static final int MAX_AGE = 5;
	public static final IntegerProperty AGE = IntegerProperty.create("age", 0, MAX_AGE);
	
	public StrawberryCropBlock(Properties properties) {
		super(properties);
	}
	
	@Override
	protected @NonNull ItemLike getBaseSeedId() {
		return ModItems.STRAWBERRY_SEEDS;
	}
	
	@Override
	protected @NonNull IntegerProperty getAgeProperty() {
		return AGE;
	}
	
	@Override
	public int getMaxAge() {
		return MAX_AGE;
	}
	
	@Override
	protected void createBlockStateDefinition(StateDefinition.@NonNull Builder<Block, BlockState> builder) {
		builder.add(AGE);
	}
}
