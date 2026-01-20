public class GameCharacter {

    public String name;
    public Integer hitpoint;

    public GameCharacter(String name, Integer hitpoint) {
        this.name = name;
        this.hitpoint = hitpoint;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getHitPoints() {
        return hitpoint;
    }

    public void setHitPoints(Integer hitpoint) {
        this.hitpoint = hitpoint;
    }

    public void takeDamage(Integer damage){
        this.hitpoint -= damage;
    }
}
