/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.portalmod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.portalmod.item.PortalGunItem;
import net.mcreator.portalmod.PortalmodMod;

public class PortalmodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(PortalmodMod.MODID);
	public static final DeferredItem<Item> PORTAL_GUN;
	static {
		PORTAL_GUN = REGISTRY.register("portal_gun", PortalGunItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}