package miskus.hatchdragons;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.component.ModDataComponentTypes;
import miskus.hatchdragons.item.ModItemGroups;
import miskus.hatchdragons.item.ModItems;
import miskus.hatchdragons.sound.ModSounds;
import miskus.hatchdragons.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HatchDragons implements ModInitializer {
	public static final String MOD_ID = "hatchdragons";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItemGroups.registerItemGroups();

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModSounds.registerSounds();
        ModWorldGeneration.generateModWorldGen();

        ModDataComponentTypes.registerDataComponentTypes();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
