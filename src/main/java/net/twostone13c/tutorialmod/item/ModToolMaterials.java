package net.twostone13c.tutorialmod.item;

import net.minecraft.world.item.ToolMaterial;
import net.twostone13c.tutorialmod.tags.ModTags;

public class ModToolMaterials {
	public static final ToolMaterial OBSIDIAN = new ToolMaterial(
			ModTags.Blocks.INCORRECT_FOR_OBSIDIAN_TOOL,
			25000,
			20.0f,
			6.0F,
			20,
			ModTags.Items.OBSIDIAN_TOOL_MATERIALS
	);

	public static final ToolMaterial BEDROCK = new ToolMaterial(
		ModTags.Blocks.INCORRECT_FOR_BEDROCK_TOOL,
			1000000,
			75.0f,
			20.0f,
			50,
			ModTags.Items.BEDROCK_TOOL_MATERIALS
	);

	public static final ToolMaterial FLUORITE = new ToolMaterial(
			ModTags.Blocks.INCORRECT_FOR_FLUORITE_TOOL,
			1200,
			5.0f,
			4.0f,
			20,
			ModTags.Items.FLUORITE_REPAIR
	);
}
