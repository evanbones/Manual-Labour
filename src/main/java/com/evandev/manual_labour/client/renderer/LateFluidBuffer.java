package com.evandev.manual_labour.client.renderer;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.createmod.catnip.render.PonderRenderTypes;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;

public record LateFluidBuffer(MultiBufferSource delegate, float alpha) implements MultiBufferSource {
    private static final float CLEAR_FLUID_ALPHA = 0.55F;

    public static LateFluidBuffer forFluid(MultiBufferSource delegate, FluidStack fluid) {
        boolean clear = ItemBlockRenderTypes.getRenderLayer(fluid.getFluid().defaultFluidState()) == RenderType.translucent();
        return new LateFluidBuffer(delegate, clear ? CLEAR_FLUID_ALPHA : 1.0F);
    }

    @Override
    public @NotNull VertexConsumer getBuffer(@NotNull RenderType type) {
        if (type != PonderRenderTypes.fluid()) return delegate.getBuffer(type);
        return new FluidVertices(delegate.getBuffer(LateFluidRenderType.TYPE), alpha);
    }

    private record FluidVertices(VertexConsumer delegate, float alpha) implements VertexConsumer {
        @Override
        public @NotNull VertexConsumer addVertex(float x, float y, float z) {
            delegate.addVertex(x, y, z);
            delegate.setOverlay(OverlayTexture.NO_OVERLAY);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setColor(int red, int green, int blue, int alpha) {
            delegate.setColor(red, green, blue, Math.round(alpha * this.alpha));
            return this;
        }

        @Override
        public @NotNull VertexConsumer setUv(float u, float v) {
            delegate.setUv(u, v);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setUv1(int u, int v) {
            delegate.setUv1(u, v);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setUv2(int u, int v) {
            delegate.setUv2(u, v);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setNormal(float x, float y, float z) {
            delegate.setNormal(x, y, z);
            return this;
        }
    }
}
