public abstract class GameCharacter {

    private String name;
    private int hitpoint;
    private Weapon equiped;
    public double dexterity;

    public GameCharacter(String name, int hitpoint) {
        this.name = name;
        this.hitpoint = hitpoint;
        this.setEquiped("fist", 5);
    }

    public String getName() {
        return name;
    }

    public Weapon getEquiped() {
        return equiped;
    }

    public void setEquiped(String name, int damage) {
        this.equiped = new Weapon(name, damage);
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

    public void takeDamage(int damage){
        this.hitpoint -= damage;
    }

    public int attack(GameCharacter defender){
        double maxDmg = this.getEquiped().getDamage();
        double minDmg = (this.getEquiped().getDamage()*this.dexterity);
        int damage = (int) (Math.random()*(maxDmg-minDmg)+minDmg);
        defender.takeDamage(damage);
        return damage;
    }
}
