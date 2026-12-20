package com.aurasouls.client;

import com.aurasouls.AuraSouls;
import com.aurasouls.registry.ModEffects;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

@Mod.EventBusSubscriber(modid = AuraSouls.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class AuraModelRenderer {
    private AuraModelRenderer() {}

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Post event) {
        Player player = event.getEntity();
        if (player.isInvisible()) return;

        int aura = activeAura(player);
        if (aura < 0) return;

        PoseStack pose = event.getPoseStack();
        pose.pushPose();
        pose.translate(0.0D, 0.06D, 0.0D);
        VertexConsumer lines = event.getMultiBufferSource().getBuffer(RenderType.lines());

        switch (aura) {
            case 0 -> golden(pose, lines);
            case 1 -> shadow(pose, lines);
            case 2 -> frost(pose, lines);
            case 3 -> inferno(pose, lines);
            case 4 -> nature(pose, lines);
            case 5 -> cosmic(pose, lines);
            case 6 -> god(pose, lines);
            default -> { }
        }
        pose.popPose();
    }

    private static int activeAura(Player p) {
        if (p.hasEffect(ModEffects.GOD.get())) return 6;
        if (p.hasEffect(ModEffects.GOLDEN.get())) return 0;
        if (p.hasEffect(ModEffects.SHADOW.get())) return 1;
        if (p.hasEffect(ModEffects.FROST.get())) return 2;
        if (p.hasEffect(ModEffects.INFERNO.get())) return 3;
        if (p.hasEffect(ModEffects.NATURE.get())) return 4;
        if (p.hasEffect(ModEffects.COSMIC.get())) return 5;
        return -1;
    }

    // Every aura is drawn as a genuine 3D wire mesh around the player's body.
    private static void golden(PoseStack p, VertexConsumer v) {
        ring(p, v, 0.78F, 0.42F, 1F, 0.78F, 0.08F, 0.95F);
        ring(p, v, 0.62F, 1.35F, 1F, 0.88F, 0.18F, 0.9F);
        ring(p, v, 0.48F, 1.95F, 1F, 0.95F, 0.35F, 0.9F);
        verticalRays(p, v, 0.72F, 1F, 0.82F, 0.12F);
    }

    private static void shadow(PoseStack p, VertexConsumer v) {
        helix(p, v, 0.68F, 0.18F, 2.15F, 3, 0.34F, 0.08F, 0.62F, 0.95F);
        ring(p, v, 0.76F, 0.95F, 0.32F, 0.08F, 0.62F, 0.8F);
        ring(p, v, 0.58F, 1.72F, 0.48F, 0.12F, 0.82F, 0.8F);
    }

    private static void frost(PoseStack p, VertexConsumer v) {
        ring(p, v, 0.76F, 0.45F, 0.35F, 0.86F, 1F, 0.9F);
        ring(p, v, 0.66F, 1.55F, 0.45F, 0.9F, 1F, 0.9F);
        for (int i = 0; i < 6; i++) {
            double a = Math.PI * 2 * i / 6.0;
            crystal(p, v, (float)Math.cos(a) * 0.62F, 0.95F,
                    (float)Math.sin(a) * 0.62F, 0.28F, 0.48F, 0.95F, 1F);
        }
    }

    private static void inferno(PoseStack p, VertexConsumer v) {
        helix(p, v, 0.62F, 0.15F, 2.1F, 2, 1F, 0.22F, 0.025F, 0.95F);
        helix(p, v, 0.42F, 0.2F, 1.8F, 2, 1F, 0.62F, 0.05F, 0.9F);
        ring(p, v, 0.72F, 0.32F, 1F, 0.16F, 0.02F, 0.9F);
    }

    private static void nature(PoseStack p, VertexConsumer v) {
        helix(p, v, 0.64F, 0.2F, 2.0F, 2, 0.12F, 0.9F, 0.24F, 0.9F);
        ring(p, v, 0.74F, 0.55F, 0.12F, 0.72F, 0.2F, 0.85F);
        ring(p, v, 0.58F, 1.62F, 0.2F, 1F, 0.38F, 0.85F);
        for (int i = 0; i < 8; i++) {
            double a = Math.PI * 2 * i / 8.0;
            leaf(p, v, (float)Math.cos(a) * 0.62F, 0.75F + (i % 3) * 0.38F,
                    (float)Math.sin(a) * 0.62F, 0.18F, 0.12F, 0.82F, 0.2F);
        }
    }

    private static void cosmic(PoseStack p, VertexConsumer v) {
        ringTilted(p, v, 0.83F, 1.0F, 0.2F, 0.45F, 0.55F, 0.25F, 1F);
        ringTilted(p, v, 0.72F, 1.0F, 0.68F, 0.2F, 0.2F, 0.55F, 1F);
        ring(p, v, 0.48F, 1.05F, 0.9F, 0.35F, 1F, 0.9F);
        helix(p, v, 0.58F, 0.25F, 1.95F, 1, 0.65F, 0.25F, 1F, 0.85F);
    }

    private static void god(PoseStack p, VertexConsumer v) {
        golden(p, v);
        shadow(p, v);
        frost(p, v);
        inferno(p, v);
        nature(p, v);
        cosmic(p, v);
    }

    private static void ring(PoseStack p, VertexConsumer v, float radius, float y,
                             float r, float g, float b, float alpha) {
        ringAt(p, v, radius, y, 0F, r, g, b, alpha);
    }

    private static void ringTilted(PoseStack p, VertexConsumer v, float radius, float y,
                                   float tiltX, float tiltZ, float r, float g, float b) {
        p.pushPose();
        p.translate(0, y, 0);
        p.mulPose(Axis.XP.rotation(tiltX));
        p.mulPose(Axis.ZP.rotation(tiltZ));
        ringAt(p, v, radius, 0, 0, r, g, b, 0.9F);
        p.popPose();
    }

    private static void ringAt(PoseStack p, VertexConsumer v, float radius, float y, float unused,
                              float r, float g, float b, float alpha) {
        for (int i = 0; i < 48; i++) {
            double a1 = Math.PI * 2 * i / 48.0;
            double a2 = Math.PI * 2 * (i + 1) / 48.0;
            line(p, v, (float)Math.cos(a1)*radius, y, (float)Math.sin(a1)*radius,
                    (float)Math.cos(a2)*radius, y, (float)Math.sin(a2)*radius, r,g,b,alpha);
        }
    }

    private static void helix(PoseStack p, VertexConsumer v, float radius, float y0, float y1,
                              int turns, float r, float g, float b, float alpha) {
        int steps = 96;
        for (int i = 0; i < steps; i++) {
            double a1 = Math.PI * 2 * turns * i / steps;
            double a2 = Math.PI * 2 * turns * (i + 1) / steps;
            float h1 = y0 + (y1-y0)*i/steps;
            float h2 = y0 + (y1-y0)*(i+1)/steps;
            line(p,v,(float)Math.cos(a1)*radius,h1,(float)Math.sin(a1)*radius,
                    (float)Math.cos(a2)*radius,h2,(float)Math.sin(a2)*radius,r,g,b,alpha);
        }
    }

    private static void verticalRays(PoseStack p, VertexConsumer v, float radius,
                                     float r, float g, float b) {
        for (int i = 0; i < 12; i++) {
            double a = Math.PI * 2 * i / 12.0;
            float x = (float)Math.cos(a)*radius, z = (float)Math.sin(a)*radius;
            line(p,v,x,0.35F,z,x*0.72F,2.05F,z*0.72F,r,g,b,0.65F);
        }
    }

    private static void crystal(PoseStack p, VertexConsumer v, float x, float y, float z,
                                float size, float r, float g, float b) {
        float topY = y + size, bottomY = y - size;
        float[][] corners = new float[4][3];
        for (int i=0;i<4;i++) {
            double a = Math.PI*2*i/4.0;
            corners[i][0] = x + (float)Math.cos(a)*size*0.45F;
            corners[i][1] = y;
            corners[i][2] = z + (float)Math.sin(a)*size*0.45F;
            line(p,v,x,y,z,corners[i][0],y,corners[i][2],r,g,b,0.95F);
            line(p,v,corners[i][0],y,corners[i][2],x,topY,z,r,g,b,0.95F);
            line(p,v,corners[i][0],y,corners[i][2],x,bottomY,z,r,g,b,0.95F);
        }
    }

    private static void leaf(PoseStack p, VertexConsumer v, float x, float y, float z,
                             float size, float r, float g, float b) {
        line(p,v,x,y,z,x+size,y+size*0.55F,z,r,g,b,0.9F);
        line(p,v,x+size,y+size*0.55F,z,x+size*0.5F,y+size*1.35F,z+size*0.2F,r,g,b,0.9F);
        line(p,v,x+size*0.5F,y+size*1.35F,z+size*0.2F,x,y,z,r,g,b,0.9F);
        line(p,v,x,y,z,x+size*0.5F,y+size*0.7F,z+size*0.1F,r,g,b,0.7F);
    }

    private static void line(PoseStack pose, VertexConsumer out,
                             float x1,float y1,float z1,float x2,float y2,float z2,
                             float r,float g,float b,float a) {
        Matrix4f matrix = pose.last().pose();
        Matrix3f normal = pose.last().normal();
        float dx=x2-x1, dy=y2-y1, dz=z2-z1;
        float length=(float)Math.sqrt(dx*dx+dy*dy+dz*dz);
        if (length < 1.0E-5F) return;
        float nx=dx/length, ny=dy/length, nz=dz/length;
        out.vertex(matrix,x1,y1,z1).color(r,g,b,a).normal(normal,nx,ny,nz).endVertex();
        out.vertex(matrix,x2,y2,z2).color(r,g,b,a).normal(normal,nx,ny,nz).endVertex();
    }
}
