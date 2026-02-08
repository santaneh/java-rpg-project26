import java.io.*;
import java.util.Random;

public class Tools {

    public static int getRandNum(int minNum, int maxNum) {
        return new Random().nextInt((maxNum - minNum) + 1) + minNum;
    }

    public static void saveGame(Object player, String fileName) {

        File file = new File(fileName);
        File parentDir = file.getParentFile();

        if (parentDir != null && !parentDir.exists()) {
            boolean created = parentDir.mkdirs();
            if (!created) {
                System.err.println("Warning: Could not create directory: " + parentDir);
            }
        }

        try (ObjectOutputStream objOut = new ObjectOutputStream(new FileOutputStream(fileName))) {
            objOut.writeObject(player);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static Object loadGame(String fileName) {
        Object returnObj = null;

        try (ObjectInputStream objIn = new ObjectInputStream(new FileInputStream(fileName))) {

            returnObj = objIn.readObject();

        } catch (FileNotFoundException e) {
            return returnObj;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return returnObj;

    }
}
