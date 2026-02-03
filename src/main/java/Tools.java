import java.util.Random;

public class Tools {

    public static int getRandNum(int minNum, int maxNum){
        return new Random().nextInt((maxNum - minNum) + 1) + minNum;
    }
}
