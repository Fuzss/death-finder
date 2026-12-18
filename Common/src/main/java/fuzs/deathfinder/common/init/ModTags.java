package fuzs.deathfinder.common.init;

import fuzs.deathfinder.common.DeathFinder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModTags {
    public static class EntityTypes {
        public static final TagKey<EntityType<?>> SILENT_DEATHS_ENTITY_TYPE_TAG = register("silent_deaths");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, DeathFinder.id(name));
        }
    }
}
