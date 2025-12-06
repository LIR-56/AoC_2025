import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day6 {
    static void main() {
        var testData = List.of(new String[]{"123", "328", "51", "64"},
                new String[]{"45", "64", "387", "23"},
                new String[]{"6", "98", "215", "314"},
                new String[]{"*", "+", "*", "+"});

        var testData2 = List.of("123 328  51 64 ",
                " 45 64  387 23 ",
                "  6 98  215 314",
                "*   +   *   +  ");

        IO.println(mathHomework1(testData)); //4277556
        IO.println(mathHomework2(testData2)); //3263827

        var sc = new Scanner(System.in);
        ArrayList<String[]> input = new ArrayList<>();
        ArrayList<String> inputNotFormatted = new ArrayList<>();
        while (sc.hasNext()) {
            var x = sc.nextLine();
            inputNotFormatted.add(x);
            while (x.contains("  ")) {
                x = x.replaceAll(" {2}", " ");
            }
            input.add(x.split(" "));
        }
        IO.println(mathHomework1(input));
        IO.println(mathHomework2(inputNotFormatted));
    }

    private static Long mathHomework1(List<String[]> input) {
        long total = 0;
        for (int i = 0; i < input.getFirst().length; i++) {
            var operation = input.getLast()[i];
            long operationResult = 0L;
            if (operation.equals("*")) {
                operationResult = 1L;
            }
            for (int j = 0; j < input.size() - 1; j++) {
                if (operation.equals("+")) {
                    operationResult += Long.parseLong(input.get(j)[i]);
                } else if (operation.equals("*")) {
                    operationResult *= Long.parseLong(input.get(j)[i]);
                } else {
                    throw new RuntimeException("Unknown operation: " + operation);
                }
            }
            total += operationResult;
        }
        return total;
    }

    private static Long mathHomework2(List<String> input) {
        long total = 0;
        int currentOp = 0;
        int nextOp = 1;
        var ops = input.getLast();
        while (currentOp < input.getLast().length()) {
            while (nextOp < ops.length() && (ops.charAt(nextOp) != '+' && ops.charAt(nextOp) != '*')) {
                nextOp++;
            }
            var operation = ops.charAt(currentOp);
            long operationResult = 0L;
            if (operation == '*') {
                operationResult = 1L;
            }

            for (int i = currentOp; i < nextOp; i++) {
                StringBuilder number = new StringBuilder();
                for (int j = 0; j < input.size() - 1; j++) {
                    if (input.get(j).charAt(i) != ' ') {
                        number.append(input.get(j).charAt(i));
                    }
                }
                if (!number.isEmpty()) {
                    long n = Long.parseLong(number.toString());
                    if (operation == '+') {
                        operationResult += n;
                    } else if (operation == '*') {
                        operationResult *= n;
                    } else {
                        throw new RuntimeException("Unknown operation: " + operation);
                    }

                }

            }
            total += operationResult;
            currentOp = nextOp;
            nextOp++;
        }
        return total;
    }
}
