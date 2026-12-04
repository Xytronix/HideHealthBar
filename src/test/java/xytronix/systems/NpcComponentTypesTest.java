package xytronix.systems;

import static org.junit.jupiter.api.Assertions.*;

import com.hypixel.hytale.component.ComponentType;
import org.junit.jupiter.api.Test;

class NpcComponentTypesTest {
    @Test
    void findsNpcComponentExactlyOnPreReleaseServers() throws Exception {
        String server = System.getProperty("hytale.test.server.version");
        assertNotNull(server);
        Class<?> npcComponent = NpcComponentTypes.npcComponentClass(getClass().getClassLoader());
        if (server.startsWith("0.7.")) {
            assertNull(npcComponent);
            return;
        }
        assertNotNull(npcComponent);
        assertEquals(
                ComponentType.class, npcComponent.getMethod("getComponentType").getReturnType());
    }
}
