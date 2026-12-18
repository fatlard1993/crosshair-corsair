package justfatlard.crosshair_corsair.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import justfatlard.crosshair_corsair.render.BlockOutlines;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The reacharound ghost, in vanilla's outline pass. At the head of it because vanilla returns from
 * the pass when no block is under the crosshair, before Fabric's outline event, and a reacharound
 * only exists on those frames.
 */
@Mixin(LevelRenderer.class)
public abstract class BlockOutlineMixin {

	@Inject(method = "submitBlockOutline", at = @At("HEAD"))
	private void corsair$reacharoundGhost(PoseStack pose, SubmitNodeCollector collector, LevelRenderState level,
			CallbackInfo ci) {
		BlockOutlines.drawReacharoundGhost(pose, collector, level);
	}
}
