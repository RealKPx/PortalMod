/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.portalmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mcreator.portalmod.entity.PortalOrangeShootEntity;
import net.mcreator.portalmod.PortalmodMod;

public class PortalmodModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, PortalmodMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<PortalOrangeShootEntity>> PORTAL_ORANGE_SHOOT = register("portal_orange_shoot",
			EntityType.Builder.<PortalOrangeShootEntity>of(PortalOrangeShootEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}
}