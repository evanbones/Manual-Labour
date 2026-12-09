package com.evandev.manual_labour.compat.create.impl.millstone;

import com.evandev.manual_labour.Constants;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

public record MillstoneTurner(float speed) {
    public static final Codec<MillstoneTurner> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.floatRange(0.0F, MillstoneBlockEntity.SPEED_LIMIT).fieldOf("speed").forGetter(MillstoneTurner::speed)
    ).apply(instance, MillstoneTurner::new));

    public static final DataMapType<EntityType<?>, MillstoneTurner> DATA_MAP = DataMapType.builder(
            ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "millstone_turners"), Registries.ENTITY_TYPE, CODEC).build();

    public static float speedOf(Entity entity) {
        MillstoneTurner turner = entity.getType().builtInRegistryHolder().getData(DATA_MAP);
        return turner == null ? 0.0F : turner.speed();
    }
}
