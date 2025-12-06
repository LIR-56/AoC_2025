import java.util.*;

public class Day5 {

    static void main() {
        var testRanges = new ArrayList<>(List.of(new long[]{3, 5},
                new long[]{10, 14},
                new long[]{16, 20},
                new long[]{12, 18}
        ));
        var testIngredients = List.of(1L, 5L, 8L, 11L, 17L, 32L);

        System.out.println(countFreshIngredients(testRanges, testIngredients)); //3
        System.out.println(countFreshIngredients2(testRanges)); //14

        var sc = new Scanner(System.in);
        var ranges = new ArrayList<long[]>();
        while (true) {
            var r = sc.nextLine();
            if (r.equals("")) {
                break;
            }
            ranges.add(Arrays.stream(r.split("-")).mapToLong(Long::parseLong).toArray());
        }
        var ingredients = new ArrayList<Long>();
        while (sc.hasNext()) {
            ingredients.add(Long.parseLong(sc.nextLine()));
        }

        System.out.println(countFreshIngredients(ranges, ingredients));
        System.out.println(countFreshIngredients2(ranges));
    }

    private static long countFreshIngredients(List<long[]> ranges, List<Long> ingredients) {
        int result = 0;
        for (long ingredient : ingredients) {
            for (var range : ranges) {
                if (ingredient >= range[0] && ingredient <= range[1]) {
                    result++;
                    break;
                }
            }
        }
        return result;
    }

    private static long countFreshIngredients2(List<long[]> ranges) {
        long result = 0;
        ranges.sort(Comparator.comparingLong(x -> x[0]));
        var stack = new LinkedList<long[]>();
        stack.addFirst(ranges.getFirst());
        for (int i = 1; i < ranges.size(); i++) {
            var range = ranges.get(i);
            var old = stack.getFirst();
            if (range[0] <= old[1]) {
                if (range[1] > old[1]) {
                    old[1] = range[1];
                }
            } else {
                stack.addFirst(range);
            }
        }
        for (var range : stack) {
            result += range[1] - range[0] + 1;
        }
        return result;
    }
}
