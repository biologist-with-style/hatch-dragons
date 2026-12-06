package miskus.hatchdragons.entity.custom;

import software.bernie.geckolib.animation.RawAnimation;

public class DragonCharacteristics {

    public enum Temperament {
        PASSIVE,
        NEUTRAL,
        AGGRESSIVE
    }

    public enum ActivityType {
        DIURNAL,
        CREPUSCULAR,
        NOCTURNAL
    }

    public enum HabitatType {
        TERRESTRIAL,
        AMPHIBIOUS
    }

    public enum DietType {
        HERBIVORE,
        CARNIVORE,
        OMNIVORE
    }

    public enum SocialType {
        SOLITARY,
        PAIR,
        PACK,
        HERD
    }

    public enum SizeCategory {
        SMALL(true, false),
        BIG(false, true);

        private final boolean shoulderMountable;
        private final boolean rideable;

        SizeCategory(boolean shoulderMountable, boolean rideable) {
            this.shoulderMountable = shoulderMountable;
            this.rideable = rideable;
        }

        public boolean canSitOnShoulder() {
            return shoulderMountable;
        }

        public boolean canBeRidden() {
            return rideable;
        }
    }

    public record AnimationSet(
            RawAnimation idle,
            RawAnimation walk,
            RawAnimation run,
            RawAnimation sit,
            RawAnimation sleep,
            RawAnimation hover,
            RawAnimation fly,
            RawAnimation attack,
            RawAnimation roar,
            double runSpeedMultiplier
    ) {
        public static AnimationSet fromPrefix(String prefix, double runSpeedMultiplier) {
            return new AnimationSet(
                    RawAnimation.begin().thenLoop("animation." + prefix + ".idle"),
                    RawAnimation.begin().thenLoop("animation." + prefix + ".walk"),
                    RawAnimation.begin().thenLoop("animation." + prefix + ".run"),
                    RawAnimation.begin().thenLoop("animation." + prefix + ".sit"),
                    RawAnimation.begin().thenLoop("animation." + prefix + ".sleep"),
                    RawAnimation.begin().thenLoop("animation." + prefix + ".hover"),
                    RawAnimation.begin().thenLoop("animation." + prefix + ".fly"),
                    RawAnimation.begin().thenPlay("animation." + prefix + ".attack"),
                    RawAnimation.begin().thenPlay("animation." + prefix + ".roar"),
                    runSpeedMultiplier
            );
        }
    }
}
