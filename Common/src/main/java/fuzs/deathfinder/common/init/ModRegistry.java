package fuzs.deathfinder.common.init;

import fuzs.deathfinder.common.DeathFinder;
import fuzs.deathfinder.common.attachment.DeathTracker;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import net.minecraft.world.entity.Entity;

public class ModRegistry {
    public static final DataAttachmentType<Entity, DeathTracker> DEATH_TRACKER_ATTACHMENT_TYPE = DataAttachmentRegistry.<DeathTracker>entityBuilder()
            .persistent(DeathTracker.CODEC)
            .copyOnDeath()
            .build(DeathFinder.id("death_tracker"));

    public static void bootstrap() {
        // NO-OP
    }
}
