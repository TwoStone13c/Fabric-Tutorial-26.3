package net.twostone13c.tutorialmod.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.twostone13c.tutorialmod.item.ModItems;
import net.twostone13c.tutorialmod.item.custom.KaupenBowItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin extends Player {
	public AbstractClientPlayerMixin(Level level, GameProfile gameProfile) {
		super(level, gameProfile);
	}
	
	@Inject(method = "getFieldOfViewModifier", at = @At("TAIL"), cancellable = true)
	private void getFieldOfViewModifierMixin(boolean firstPerson, float effectScale, CallbackInfoReturnable<Float> info) {
		if (this.isUsingItem() && this.getUseItem().is(ModItems.KAUPEN_BOW)) {
			float scale = Math.min(this.getTicksUsingItem() * KaupenBowItem.DRAW_TICKS_FOR_MAX_POWER / 20.0F, 1.0F);
			float zoomModifier = 1.0F - Mth.square(scale) * 0.15F;
			
			float current = info.getReturnValue();
			info.setReturnValue(Mth.lerp(effectScale, current, current * zoomModifier));
		}
	}
}
