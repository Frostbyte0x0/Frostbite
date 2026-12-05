package org.exodusstudio.frostbite.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.exodusstudio.frostbite.common.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(EndRodParticle.class)
public class EndRodParticleMixin {
    @Inject(method = "move", at = @At("HEAD"), cancellable = true)
    private void frostbite$collideWithBlocks(double xMotion, double yMotion, double zMotion, CallbackInfo ci) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || !Util.isFrostbite(level)) return;

        Particle particle = (Particle) (Object) this;
        AABB currentBox = particle.getBoundingBox();

        if (xMotion * xMotion + yMotion * yMotion + zMotion * zMotion < 100.0D) {
            Vec3 clippedMotion = Entity.collideBoundingBox(
                    CollisionContext.positionContext(currentBox.minY),
                    new Vec3(xMotion, yMotion, zMotion),
                    currentBox,
                    level,
                    List.of());
            xMotion = clippedMotion.x;
            yMotion = clippedMotion.y;
            zMotion = clippedMotion.z;
        }

        if (xMotion != 0.0D || yMotion != 0.0D || zMotion != 0.0D) {
            AABB movedBox = currentBox.move(xMotion, yMotion, zMotion);
            particle.setPos(
                    (movedBox.minX + movedBox.maxX) / 2.0D,
                    movedBox.minY,
                    (movedBox.minZ + movedBox.maxZ) / 2.0D);
        }

        ci.cancel();
    }
}
