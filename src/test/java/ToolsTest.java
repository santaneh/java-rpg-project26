import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ToolsTest {

    @Test
    void saveGameLoadGame() {
        GameCharacter test = new Player("testSaving", 50);
        test.setEquiped("testWeapon",1);
        Tools.saveGame(test,"./testsave/save.sav");
        test = (GameCharacter) Tools.loadGame("./testsave/save.sav");
        assertEquals("testSaving",test.getName());
        assertEquals("testWeapon",test.getEquiped().getName());
        assertEquals(1,test.getEquiped().getDamage());
    }

}