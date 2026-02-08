import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NpcSpawnTest {

    @Test
    void spawnNpc() {
        List<String> validNames = Arrays.asList("Goblin", "Witch", "Ghoul", "Skeleton");
        GameCharacter npc = Npc.spawnNpc();
        assertNotNull(npc);
        assertTrue(validNames.contains(npc.getName()),
                "The spawned NPC name " + npc.getName() + " was not in the allowed list.");
    }
}