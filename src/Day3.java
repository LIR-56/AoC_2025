import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day3 {
    static void main() {
        var testData = List.of("987654321111111",
                "811111111111119",
                "234234234234278",
                "818181911112111");
        System.out.println(testData.stream()
                .mapToInt(Day3::findLargestJoltage1)
                .sum());  //357

        System.out.println(testData.stream()
                .mapToLong(Day3::findLargestJoltage2)
                .sum());  //3121910778619

        var sc = new Scanner(System.in);
        var banks = new ArrayList<String>();
        while (sc.hasNext()) {
            banks.add(sc.nextLine());
        }
        System.out.println(banks.stream()
                .mapToInt(Day3::findLargestJoltage1)
                .sum());

        System.out.println(banks.stream()
                .mapToLong(Day3::findLargestJoltage2)
                .sum());
    }

    private static int findLargestJoltage1(String x) {
        int maxI = -1;
        int maxVal = -1;
        for (int i = 0; i < x.length() - 1; i++) {
            if (maxVal < x.charAt(i)) {
                maxI = i;
                maxVal = x.charAt(i);
            }
        }
        int nextMaxI = -1;
        int nextMaxVal = -1;
        for (int i = maxI + 1; i < x.length(); i++) {
            if (nextMaxVal < x.charAt(i)) {
                nextMaxI = i;
                nextMaxVal = x.charAt(i);
            }
        }
        return Integer.parseInt(x.charAt(maxI) + "" + x.charAt(nextMaxI));
    }

    private static long findLargestJoltage2(String x) {
        int[] maxI = new int[12];
        int[] maxVal = new int[12];
        for (int i = 0; i < 12; i++) {
            maxI[i] = 0;
            maxVal[i] = -1;
        }
        for (int i = 0; i < 12; i++) {
            int j = 0;
            if (i > 0) j = maxI[i - 1] + 1;
            for (; j < x.length() - 11 + i; j++) {
                if (maxVal[i] < x.charAt(j)) {
                    maxI[i] = j;
                    maxVal[i] = x.charAt(j);
                }
            }
        }
        long result = 0;
        for (int i = 0; i < 12; i++) {
            result *= 10;
            result += Integer.parseInt(x.charAt(maxI[i]) + "");
        }
        return result;
    }

}
