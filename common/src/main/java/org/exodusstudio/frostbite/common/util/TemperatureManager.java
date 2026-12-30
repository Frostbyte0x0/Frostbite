package org.exodusstudio.frostbite.common.util;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.exodusstudio.frostbite.common.mixinterfaces.PlayerWrapper;
import org.exodusstudio.frostbite.common.mixinterfaces.TE;
import org.exodusstudio.frostbite.common.mixinterfaces.TemperatureEntity;
import org.exodusstudio.frostbite.common.registry.DamageTypeRegistry;
import org.exodusstudio.frostbite.common.util.helpers.DataHelper;

import java.util.HashMap;
import java.util.Map;

import static org.exodusstudio.frostbite.common.util.Util.isFrostbite;

public class TemperatureManager {
    public static float MIN_INNER_TEMP;
    public static final float MAX_TEMP = 20f;
    public static final float MIN_TEMP = -60f;
    public static final float INNER_TEMP_DIFFERENCE = 10;
    private static final Map<String, Float> BLOCK_TEMPERATURES = new HashMap<>();
    private static final Map<String, Float> EXTRA_ENTITIES = new HashMap<>();

    static {
        MIN_INNER_TEMP = MIN_TEMP + INNER_TEMP_DIFFERENCE;
        BLOCK_TEMPERATURES.put("lava", 2f);
        BLOCK_TEMPERATURES.put("torch", 0.5f);
        BLOCK_TEMPERATURES.put("wall_torch", 1f);
        BLOCK_TEMPERATURES.put("lantern", 1f);
        BLOCK_TEMPERATURES.put("soul_lantern", 1f);
        BLOCK_TEMPERATURES.put("campfire", 5f);
        BLOCK_TEMPERATURES.put("soul_campfire", 5f);
        BLOCK_TEMPERATURES.put("brazier", 5f);
        BLOCK_TEMPERATURES.put("soul_brazier", 5f);
        BLOCK_TEMPERATURES.put("fire", 2f);
        BLOCK_TEMPERATURES.put("furnace", 1.5f);
        BLOCK_TEMPERATURES.put("blast_furnace", 1.5f);
        BLOCK_TEMPERATURES.put("smoker", 1.5f);
        EXTRA_ENTITIES.put(EntityTypes.FOX.getDescriptionId(), 3f);
        EXTRA_ENTITIES.put(EntityTypes.RABBIT.getDescriptionId(), 3f);
    }

    public static void updateEntityTemperature(LivingEntity entity) {
        float outerTempChange = 0;

        float innerTemperature = ((TE) entity).getInnerTemp();
        float outerTemperature = ((TE) entity).getOuterTemp();

        if (entity.tickCount % 20 == 0) {
            if (entity.level() instanceof ServerLevel serverLevel) {
                affectEntity(serverLevel, entity, innerTemperature);
            }

            if (isFrostbite(entity.level())) {
                float delta = 1.5f;
                if (DataHelper.getWeatherInfo(entity.level()).isWhiteouting) {
                    delta = 3.5f;
                } else if (DataHelper.getWeatherInfo(entity.level()).isBlizzarding) {
                    delta = 2.5f;
                }
                outerTempChange -= delta;
            } else if (entity.level().dimension().toString().equals("ResourceKey[minecraft:dimension / minecraft:nether]")) {
                outerTempChange += 5;
            } else {
                outerTempChange += 2;
            }

            outerTempChange += calculateBlockTemperature(entity);
            if (entity instanceof Player player) {
                outerTempChange = calculateLiningDamping(player, outerTempChange);
            }
            innerTemperature = Math.clamp(updateInnerTemperature(innerTemperature, outerTemperature), MIN_TEMP, MAX_TEMP);

            if (entity.isInWater()) {
                outerTempChange -= 1;
            } else if (entity.isOnFire()) {
                outerTempChange += 3;
            }

            outerTemperature = Math.clamp(outerTempChange + outerTemperature, MIN_TEMP, MAX_TEMP);
            if (entity instanceof TemperatureEntity tempEntity) {
                outerTemperature += tempEntity.getBaseOuterTempIncrease();
                tempEntity.tickAttributes();
            }

            if (EXTRA_ENTITIES.containsKey(entity.typeHolder().value().getDescriptionId())) {
                outerTemperature += EXTRA_ENTITIES.get(entity.typeHolder().value().getDescriptionId());
            }

            innerTemperature = Math.round(innerTemperature * 100f) / 100f;
            outerTemperature = Math.round(outerTemperature * 100f) / 100f;
            ((TE) entity).setInnerTemp(innerTemperature);
            ((TE) entity).setOuterTemp(outerTemperature);
        }
    }

    public static float calculateLiningDamping(Player player, float outerTempChange) {
        int i = ((PlayerWrapper) player).frostbite$getLiningLevel();

        if (i <= 12) {
            return Mth.lerp(i / 12f, outerTempChange, 0);
        } else {
            return Mth.lerp((i - 12) / 12f, 0, 4);
        }
    }

    public static float calculateBlockTemperature(LivingEntity entity) {
        final float[] temp = {0};

        AABB aabb = Util.squareAABB(entity.position(), 3f);
        for (BlockPos pos : Util.getBlockPositionsInAABB(aabb)) {
            String blockName = entity.level().getBlockState(pos).getBlock().toString().replace("Block{minecraft:", "").replace("}", "");
            String blockNameFrostbite = entity.level().getBlockState(pos).getBlock().toString().replace("Block{frostbite:", "").replace("}", "");
            if (BLOCK_TEMPERATURES.containsKey(blockName)) {
                temp[0] += (float) (BLOCK_TEMPERATURES.get(blockName) / (0.5 + entity.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5)));
            } else if (BLOCK_TEMPERATURES.containsKey(blockNameFrostbite)) {
                temp[0] += (float) (BLOCK_TEMPERATURES.get(blockNameFrostbite) / (0.5 + entity.distanceToSqr(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5)));
            }
        }

        return Math.min(temp[0], 5);
    }

    public static float updateInnerTemperature(float innerTemperature, float outerTemperature) {
        if (innerTemperature != outerTemperature) {
            float delta = outerTemperature - innerTemperature + INNER_TEMP_DIFFERENCE;
            innerTemperature += delta * 0.2f;
        }
        return innerTemperature;
    }

    public static void affectEntity(ServerLevel serverLevel, LivingEntity entity, float innerTemperature) {
        if (innerTemperature < -10 && entity.canFreeze()) {
            entity.hurtServer(serverLevel, entity.damageSources().source(DamageTypeRegistry.FREEZING),
                    Math.clamp(-innerTemperature / 10, 1, 3));
        }
    }
}
