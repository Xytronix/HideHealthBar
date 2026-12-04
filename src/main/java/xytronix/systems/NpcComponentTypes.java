package xytronix.systems;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.entities.NPCEntity;
import java.util.Objects;
import javax.annotation.Nonnull;

/**
 * Finds the component that marks an entity as an NPC. Hytale 0.8 pre-releases have {@code NPCComponent}, which this
 * mod looks up by name so the class never links on 0.7. Hytale 0.7 only has {@code NPCEntity}.
 */
final class NpcComponentTypes {
    static final String NPC_COMPONENT = "com.hypixel.hytale.server.npc.components.NPCComponent";

    private NpcComponentTypes() {}

    @SuppressWarnings("unchecked")
    @Nonnull
    static ComponentType<EntityStore, ?> get() {
        Class<?> npcComponent = npcComponentClass(NpcComponentTypes.class.getClassLoader());
        if (npcComponent == null) {
            return legacy();
        }
        try {
            return Objects.requireNonNull(
                    (ComponentType<EntityStore, ?>)
                            npcComponent.getMethod("getComponentType").invoke(null),
                    "NPCComponent type is not registered");
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot read the NPCComponent type", e);
        }
    }

    /** {@code NPCComponent} on Hytale 0.8 pre-releases, {@code null} on 0.7. */
    static Class<?> npcComponentClass(ClassLoader loader) {
        try {
            return Class.forName(NPC_COMPONENT, false, loader);
        } catch (ClassNotFoundException e) {
            return null;
        }
    }

    @SuppressWarnings("removal")
    @Nonnull
    private static ComponentType<EntityStore, ?> legacy() {
        return NPCEntity.getComponentType();
    }
}
