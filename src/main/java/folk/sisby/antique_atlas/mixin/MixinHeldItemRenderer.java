package folk.sisby.antique_atlas.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import folk.sisby.antique_atlas.AntiqueAtlas;
import folk.sisby.antique_atlas.gui.HandheldAtlasRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.state.ArmsRenderState;
import net.minecraft.client.render.state.OverlayRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class MixinHeldItemRenderer {
	@Inject(method = "renderFirstPersonMap", at = @At("HEAD"), cancellable = true)
	protected void renderFirstPersonAtlas(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, ItemStack stack, boolean mainHand, ArmsRenderState armsRenderState, CallbackInfo ci) {
		if (MinecraftClient.getInstance().player == null || MinecraftClient.getInstance().world == null) return;
		if (!(AntiqueAtlas.isHandheldAtlas(stack))) return;
		HandheldAtlasRenderer.fromContext(MinecraftClient.getInstance().player).renderHandheldAtlas(matrices, queue, light);
		ci.cancel();
	}

	@ModifyExpressionValue(method = "renderFirstPersonItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;contains(Lnet/minecraft/component/ComponentType;)Z", ordinal = 0))
	protected boolean enableFirstPersonAtlasRendering(boolean original, OverlayRenderState overlayRenderState, ArmsRenderState armsRenderState, float tickProgress, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, int light) {
		return original || AntiqueAtlas.isHandheldAtlas(item);
	}
}
