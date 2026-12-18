package net.twostone13c.tutorialmod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;

public class FluoriteLampBlock extends Block {
	public static final BooleanProperty CLICKED = BooleanProperty.create("clicked");
	
	public FluoriteLampBlock(Properties properties) {
		super(properties);
		registerDefaultState(this.defaultBlockState().setValue(CLICKED, false));
	}
	
	@Override
	protected @NonNull InteractionResult useWithoutItem(
			@NonNull BlockState state, @NonNull Level level, @NonNull BlockPos pos,
			@NonNull Player player, @NonNull BlockHitResult hitResult
	) {
		level.setBlockAndUpdate(pos, state.cycle(CLICKED));
		
		return InteractionResult.SUCCESS;
	}
	
	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(CLICKED);
	}
}
