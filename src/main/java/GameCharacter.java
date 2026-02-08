import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

public abstract class GameCharacter implements Serializable {

    private String name;
    private int hitpoint;
    private Weapon equiped;
    public double dexterity;
    public ArrayList<Weapon> inventory = new ArrayList<>();

    public GameCharacter(String name, int hitpoint) {
        this.setName(name);
        this.setHitPoints(hitpoint);
        this.setEquiped("fist", 5);
    }

    public String getName() {
        return name;
    }

    public Weapon getInventory(int index) {
        return inventory.get(index);
    }

    public void setInventory(Weapon item) {
        this.inventory.add(item);
    }

    public Weapon getEquiped() {
        return equiped;
    }

    public void setEquiped(String name, int damage) {
        this.equiped = new Weapon(name, damage);
    }

    public void setEquiped(Weapon weapon) {
        this.equiped = weapon;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHitPoints() {
        return hitpoint;
    }

    public void setHitPoints(int hitpoint) {
        this.hitpoint = hitpoint;
    }

    public void takeDamage(int damage) {
        this.hitpoint -= damage;
    }

    public int attack(GameCharacter defender) {
        double maxDmg = this.getEquiped().getDamage();
        double minDmg = (this.getEquiped().getDamage() * this.dexterity);
        int damage = (int) (new Random().nextDouble((maxDmg - minDmg + 1)) + minDmg);
        defender.takeDamage(damage);
        return damage;
    }

    public void heal(int num) {
        this.hitpoint += num;
    }

    public String showInventory() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= this.inventory.size(); i++) {
            sb.append(String.format("Weapon %d %s \n", i, getInventory(i - 1).getName()));
        }
        return sb.toString();
    }

    public String deleteItem(int index) {
        String item = getInventory(index).getName();
        inventory.remove(getInventory(index));
        return item;
    }
}
