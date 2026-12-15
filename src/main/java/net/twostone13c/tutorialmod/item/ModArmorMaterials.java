package net.twostone13c.tutorialmod.item;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.tags.ModTags;

public class ModArmorMaterials {
	public static final ResourceKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY =
			ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

	public static final ResourceKey<EquipmentAsset> FLUORITE_KEY =
			ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "fluorite"));

	public static final ArmorMaterial FLUORITE_ARMOR_MATERIAL = new ArmorMaterial(
			1200,
			ArmorMaterials.makeDefense(5, 10, 15, 5, 25),
			20,
			SoundEvents.ARMOR_EQUIP_CHAIN,
			10,
			10,
			ModTags.Items.FLUORITE_REPAIR,
			FLUORITE_KEY
			);


}
