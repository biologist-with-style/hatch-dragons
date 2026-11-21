package miskus.hatchdragons.sound;

import miskus.hatchdragons.HatchDragons;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.client.sound.Sound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent DRAGON_WORLD_MUSIC_DISC = registerSoundEvent("dragon_world_music_disc");
    public static final RegistryKey<JukeboxSong> DRAGON_WORLD_MUSIC_DISC_KEY =
            RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(HatchDragons.MOD_ID, "dragon_world_music_disc"));


    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(HatchDragons.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }


    public static void registerSounds() {
        HatchDragons.LOGGER.info("Registering Mod Sounds for" + HatchDragons.MOD_ID);
    }
}
