import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeaponTest {

    @Test
    void createWeapon(){
        Weapon gun = new Weapon("rifle", 100);
        assertEquals("rifle", gun.getName());
        assertEquals(100, gun.getDamage());
    }
    @Test
    void testNpcAttack() {
        GameCharacter npc = new Npc("boo");
        GameCharacter player = new Player("foo", 100);
        int playerHP = player.getHitPoints();
        int dmgDealt = npc.attack(player);
        assertEquals(playerHP - dmgDealt, player.getHitPoints());
    }
    @Test
    void testPlayerAttack() {
        GameCharacter npc = new Npc("boo");
        int npcHP = npc.getHitPoints();
        Player player = new Player("foo", 100);
        player.setEquiped("Gun", 100);
        int dmgDealt = player.attack(npc);
        assertEquals(npcHP - dmgDealt, npc.getHitPoints());
    }
}