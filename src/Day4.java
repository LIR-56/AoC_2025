import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day4 {
    static void main() {

        var testData = new ArrayList<>(List.of(
                "..@@.@@@@.",
                "@@@.@.@.@@",
                "@@@@@.@.@@",
                "@.@@@@..@.",
                "@@.@@@@.@@",
                ".@@@@@@@.@",
                ".@.@.@.@@@",
                "@.@@@.@@@@",
                ".@@@@@@@@.",
                "@.@.@@@.@."
        ));
        System.out.println(countAccessible1(testData)); //13
        System.out.println(countRemovable(testData)); //43


        var sc = new Scanner(System.in);
        ArrayList<String> data = new ArrayList<>();
        while (sc.hasNext()) {
            data.add(sc.nextLine());
        }
        System.out.println(countAccessible1(data));
        System.out.println(countRemovable(data));

    }

    private static int countAccessible1(ArrayList<String> data) {
        int result = 0;
        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < data.get(i).length(); j++) {
                if (data.get(i).charAt(j) == '@') {
                    int neighbours = 0;
                    if (i > 0) {
                        if (j > 0 && data.get(i - 1).charAt(j - 1) != '.') {
                            neighbours++;
                        }
                        if (data.get(i - 1).charAt(j) != '.') {
                            neighbours++;
                        }
                        if (j < data.get(i - 1).length() - 1 && data.get(i - 1).charAt(j + 1) != '.') {
                            neighbours++;
                        }
                    }
                    if (j > 0 && data.get(i).charAt(j - 1) != '.') {
                        neighbours++;
                    }
                    if (j < data.get(i).length() - 1 && data.get(i).charAt(j + 1) != '.') {
                        neighbours++;
                    }
                    if (i < data.size() - 1) {
                        if (j > 0 && data.get(i + 1).charAt(j - 1) != '.') {
                            neighbours++;
                        }
                        if (data.get(i + 1).charAt(j) != '.') {
                            neighbours++;
                        }
                        if (j < data.get(i + 1).length() - 1 && data.get(i + 1).charAt(j + 1) != '.') {
                            neighbours++;
                        }
                    }
                    if (neighbours < 4) {
                        result++;
                    }
                }
            }
        }
        return result;
    }

    private static int countRemovable(ArrayList<String> data) {
        var dataC = new ArrayList<char[]>();
        for (var str : data) {
            dataC.add(str.toCharArray());
        }
        int removed = 0;
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i < dataC.size(); i++) {
                for (int j = 0; j < dataC.get(i).length; j++) {
                    if (dataC.get(i)[j] == '@') {
                        int neighbours = 0;
                        if (i > 0) {
                            if (j > 0 && dataC.get(i - 1)[j - 1] == '@') {
                                neighbours++;
                            }
                            if (dataC.get(i - 1)[j] == '@') {
                                neighbours++;
                            }
                            if (j < dataC.get(i - 1).length - 1 && dataC.get(i - 1)[j + 1] == '@') {
                                neighbours++;
                            }
                        }
                        if (j > 0 && dataC.get(i)[j - 1] == '@') {
                            neighbours++;
                        }
                        if (j < dataC.get(i).length - 1 && dataC.get(i)[j + 1] == '@') {
                            neighbours++;
                        }
                        if (i < dataC.size() - 1) {
                            if (j > 0 && dataC.get(i + 1)[j - 1] == '@') {
                                neighbours++;
                            }
                            if (dataC.get(i + 1)[j] == '@') {
                                neighbours++;
                            }
                            if (j < dataC.get(i + 1).length - 1 && dataC.get(i + 1)[j + 1] == '@') {
                                neighbours++;
                            }
                        }
                        if (neighbours < 4) {
                            dataC.get(i)[j] = 'X';
                            removed++;
                            changed = true;
                        }
                    }
                }
            }
        }
        return removed;
    }
}