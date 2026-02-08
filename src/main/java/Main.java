import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        GameCharacter human = new Player("test", 50);
        Scanner scanner = new Scanner(System.in);
        String choice;
        boolean isRunning = true;
        GameCharacter saved = (GameCharacter) Tools.loadGame("./save/save.sav");
        if (saved != null) {
            if (UI.saveFound(saved)) {
                human = saved;
            } else UI.chooseName(human);
        } else UI.chooseName(human);

        while (isRunning) {
            GameCharacter enemy = UI.spawnEnemy();
            while (human.getHitPoints() > 0 && enemy.getHitPoints() > 0) {
                if (UI.makeAttack()) {
                    UI.choseWeapon(human);
                } else break;
                if (UI.showAttack(human, enemy)) continue;
                else break;
            }
            if (human.getHitPoints() <= 0) {
                UI.message("Game Over.\nThanks for playing!");
                break;
            }
            while (true) {
                String result = UI.chooseGameLoop(human, saved);
                if (result.equalsIgnoreCase("q")) {
                    isRunning = false;
                    break;
                } else if (!result.equalsIgnoreCase("c")) {
                    break;
                }
            }
        }
    }
}
