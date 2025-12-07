import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Day7 {
    static void main() {
        var testData = List.of(".......S.......",
                "...............",
                ".......^.......",
                "...............",
                "......^.^......",
                "...............",
                ".....^.^.^.....",
                "...............",
                "....^.^...^....",
                "...............",
                "...^.^...^.^...",
                "...............",
                "..^...^.....^..",
                "...............",
                ".^.^.^.^.^...^.",
                "...............");

        System.out.println(countSplits(testData)); //21
        System.out.println(countTimelines(testData)); //40
        var sc = new Scanner(System.in);
        ArrayList<String> input = new ArrayList<>();
        while (sc.hasNext()) {
            input.add(sc.nextLine());
        }
        System.out.println(countSplits(input));
        System.out.println(countTimelines(input));

    }

    private static long countTimelines(List<String> input) {
        var timelinesCount = new long[input.size()][input.getFirst().length()];
        return countTimelines(input, timelinesCount, 0, input.getFirst().indexOf('S'));
    }

    private static long countTimelines(List<String> input, long[][] timelinesCount, int y, int x) {
        if (y >= input.size() - 1) {
            timelinesCount[y][x] = 1;
            return timelinesCount[y][x];
        }
        if (timelinesCount[y][x] != 0) {
            return timelinesCount[y][x];
        } else {
            if (input.get(y + 1).charAt(x) == '^') {
                long result = 0;
                if (x > 0 ) {
                    result += countTimelines(input, timelinesCount, y + 1, x - 1);
                }
                if (x < input.getFirst().length() - 1) {
                    result += countTimelines(input, timelinesCount, y + 1, x + 1);
                }
                timelinesCount[y+1][x] = result;
                return timelinesCount[y+1][x];
            } else {
                timelinesCount[y][x] = countTimelines(input, timelinesCount, y + 1, x);
                return timelinesCount[y][x];
            }
        }
    }

    private static int countSplits(List<String> input) {
        HashSet<Integer> beamsCoordinates = new HashSet<>();
        beamsCoordinates.add(input.getFirst().indexOf('S'));
        int result = 0;
        for (int i = 1; i < input.size(); i++) {
            var newCoordinates = new HashSet<Integer>();
            var str = input.get(i);
            for (var coordinates : beamsCoordinates) {

                if (str.charAt(coordinates) == '.') {
                    newCoordinates.add(coordinates);
                } else {
                    result++;
                    if (coordinates > 0) {
                        newCoordinates.add(coordinates - 1);
                    }
                    if (coordinates < str.length() - 1) {
                        newCoordinates.add(coordinates + 1);
                    }
                }
                beamsCoordinates = newCoordinates;
            }
        }
        return result;
    }
}

