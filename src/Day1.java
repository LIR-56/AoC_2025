import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day1 {

    static {
    }

    static void main() {
        var testData1 = List.of(
                "L68",
                "L30",
                "R48",
                "L5",
                "R60",
                "L55",
                "L1",
                "L99",
                "R14",
                "L82");
        System.out.println(countZeros(testData1)); // == 3;
        System.out.println(countZeros2(testData1)); // == 6;


        var sc = new Scanner(System.in);
        var actions = new ArrayList<String>();
        while(sc.hasNext()) {
            actions.add(sc.nextLine());
        }
        System.out.println(countZeros2(actions));
    }

    private static int countZeros(List<String> actions) {
        int result = 0;
        int num = 50;
        for (var action : actions) {
            var number = getNumberFromRotation(action);
            if (action.charAt(0) == 'R') {
                num += number;
            } else {
                num -= number;
            }
            num = num % 100;
            if (num == 0) {
                result++;
            }
        }
        return result;
    }

    private static int countZeros2(List<String> actions) {
        int result = 0;
        int num = 50;
        for (var action : actions) {
            var rotation = getNumberFromRotation(action);
            result += rotation / 100;
            rotation = rotation % 100;
            int newNum = num;
            if (action.charAt(0) == 'R') {
                newNum += rotation;
            } else {
                newNum -= rotation;
            }
            if ((num > 0 && newNum < 0) ||
                (num < 100 && newNum > 100) ||
                newNum == 0 || newNum == 100) {
                result++;
            }
            num = newNum % 100;
            if (num < 0) num += 100;

        }
        return result;
    }


    private static int getNumberFromRotation(String action) {
        return Integer.parseInt(action.substring(1));
    }
}
