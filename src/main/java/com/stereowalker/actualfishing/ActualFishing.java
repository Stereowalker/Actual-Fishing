package com.stereowalker.actualfishing;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.stereowalker.actualfishing.compat.CuriosCompat;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.resources.Identifier;

public class ActualFishing implements ModInitializer {
	public static final Logger LOGGER = LogManager.getLogger();

	public static ActualFishing instance;
	public ActualFishing() {
		instance = this;
	}
	
	@Override
	public void onInitialize() {
		if (FabricLoader.getInstance().isModLoaded("curios")) {
			
//			MinecraftForge.EVENT_BUS.addListener((Consumer<ItemFishedEvent>)event->{
//				if (event.getHookEntity() instanceof ModdedHook hook && hook.isHookingFish()) {
//					event.damageRodBy(1);
//				}
//			});
			boolean useCurios = false;
			try {Class.forName("top.theillusivec4.curios.api.event.CurioAttributeModifierEvent"); useCurios = true;} 
			catch (Exception e) {System.err.println("Curios support was disabled because the modifier event was not present");}
			if (useCurios) CuriosCompat.load();
		}
	}
	
	/**
	 * Returns an {@link Identifier} namespaced with this mod's modid ("tiered").
	 *
	 * @param path  path of identifier (eg. apple in "minecraft:apple")
	 * @return  Identifier created with a namespace of this mod's modid ("tiered") and provided path
	 */
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath("actuallyfishing", path);
	}
}
