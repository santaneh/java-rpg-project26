import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class GameTest {

    @Test
    public void makeCharacter(){
        GameCharacter g = new GameCharacter("foo", 100);
        assertEquals("foo", g.getName());
    }
    @Test
    public void damageCharacter() {
        GameCharacter g = new GameCharacter("foo", 100);
        g.takeDamage(30);
        assertEquals(70, g.getHitPoints());
    }
}
