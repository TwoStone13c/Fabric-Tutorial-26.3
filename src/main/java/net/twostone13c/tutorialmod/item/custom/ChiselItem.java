package net.twostone13c.tutorialmod.item.custom;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.data.ModDataComponents;
import net.twostone13c.tutorialmod.sound.ModSounds;
import net.twostone13c.tutorialmod.stat.ModStats;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class ChiselItem extends Item {
    public static Map<Block, Block> CHISEL_MAP = new HashMap<>(Map.ofEntries(
            Map.entry(Blocks.STONE, Blocks.STONE_BRICKS),
            Map.entry(Blocks.DEEPSLATE, Blocks.DEEPSLATE_BRICKS),
            Map.entry(Blocks.END_STONE, Blocks.END_STONE_BRICKS),
            Map.entry(Blocks.NETHERRACK, Blocks.NETHER_BRICKS),
            Map.entry(Blocks.PACKED_MUD, Blocks.MUD_BRICKS),
            Map.entry(Blocks.POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS),
            Map.entry(Blocks.TUFF, Blocks.TUFF_BRICKS),
            Map.entry(Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS),
            Map.entry(Blocks.QUARTZ_BLOCK, Blocks.QUARTZ_BRICKS),
            Map.entry(Blocks.RESIN_CLUMP, Blocks.RESIN_BRICKS), // Ensure RESIN_CLUMP is a Block type
            Map.entry(Blocks.CLAY, Blocks.BRICKS),
            Map.entry(ModBlocks.FLUORITE_BLOCK, ModBlocks.FLUORITE_BRICKS),
            Map.entry(Blocks.IRON_BLOCK, Blocks.DIAMOND_BLOCK)
    ));

    public ChiselItem(Properties properties) {
        super(properties);
    }
	
	@Override
	public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
		if (player.isCrouching())
			player.getMainHandItem().remove(ModDataComponents.COORDINATES);
		
		return super.use(level, player, hand);
	}
	
	@Override
    public @NonNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if (CHISEL_MAP.containsKey(clickedBlock) && !level.isClientSide()) {
            level.setBlockAndUpdate(context.getClickedPos(), CHISEL_MAP.get(clickedBlock).defaultBlockState());

            assert context.getPlayer() != null;
            context.getItemInHand().hurtAndBreak(1, context.getPlayer(), context.getHand());
			level.playSound(null, context.getClickedPos(), ModSounds.CHISEL_USE,
					SoundSource.BLOCKS, 7.5f, 0.8F + level.getRandom().nextFloat() * 0.4F);
			
			context.getItemInHand().set(ModDataComponents.COORDINATES, context.getClickedPos());
			
			context.getPlayer().awardStat(ModStats.CHISEL_USED_STAT, 1);
        }

        return InteractionResult.SUCCESS;
    }

	@Override
	public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display,
	                            @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
		if (Minecraft.getInstance().hasShiftDown())
			builder.accept(Component.translatable("tooltip.tutorialmod.chisel.shift_down"));
		else
			builder.accept(Component.translatable("tooltip.tutorialmod.chisel"));
		
		if (itemStack.has(ModDataComponents.COORDINATES))
			builder.accept(Component.literal(
					"Last Block chiseled at " + itemStack.get(ModDataComponents.COORDINATES)));

		super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
	}
}
