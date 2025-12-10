void main() {
    var testData = List.of(
            new int[]{7, 1},
            new int[]{11, 1},
            new int[]{11, 7},
            new int[]{9, 7},
            new int[]{9, 5},
            new int[]{2, 5},
            new int[]{2, 3},
            new int[]{7, 3}
    );
    System.out.println(findBiggestRectangleArea(testData)); //50
    System.out.println(findBiggestRedGreenRectangleArea(testData)); //24



    var sc = new Scanner(System.in);
    var input = new ArrayList<int[]>();
    while (sc.hasNext()) {
        input.add(Arrays.stream(sc.nextLine().split(",")).mapToInt(Integer::parseInt).toArray());
    }
    System.out.println(findBiggestRectangleArea(input));
    System.out.println(findBiggestRedGreenRectangleArea(input));
}

private long findBiggestRectangleArea(List<int[]> input) {
    long biggestArea = 0;
    for (int i = 0; i < input.size(); i++) {
        var a = input.get(i);
        for (int j = i + 1; j < input.size(); j++) {
            var b = input.get(j);
            long area = countRectangleArea(a, b);
            if (area > biggestArea) {
                biggestArea = area;
            }
        }
    }
    return biggestArea;
}

private long findBiggestRedGreenRectangleArea(List<int[]> input) {
    long biggestArea = 0;
    var horizontalLines = new HashSet<HorizontalLine>();
    var verticalLines = new HashSet<VerticalLine>();
    for (int i = 1; i < input.size(); i++) {
        var a = input.get(i);
        var b = input.get(i - 1);
        if (a[0] == b[0]) {
            verticalLines.add(new VerticalLine(a[0], new int[]{Math.min(a[1], b[1]), Math.max(a[1], b[1])}));
        } else {
            horizontalLines.add(new HorizontalLine(new int[]{Math.min(a[0], b[0]), Math.max(a[0], b[0])}, a[1]));
        }
    }
    var a = input.getFirst();
    var b = input.getLast();
    if (a[0] == b[0]) {
        verticalLines.add(new VerticalLine(a[0], new int[]{Math.min(a[1], b[1]), Math.max(a[1], b[1])}));
    } else {
        horizontalLines.add(new HorizontalLine(new int[]{Math.min(a[0], b[0]), Math.max(a[0], b[0])}, a[1]));
    }


    for (int i = 0; i < input.size(); i++) {
        a = input.get(i);
        for (int j = i + 1; j < input.size(); j++) {
            b = input.get(j);
            long area = countRectangleArea(a, b);
            if (area > biggestArea) {
                if (isGoodRectangle(horizontalLines, verticalLines, input, i, j))
                    biggestArea = area;
            }
        }
    }
    return biggestArea;
}

private boolean isGoodRectangle(Set<HorizontalLine> horizontals, Set<VerticalLine> verticals, List<int[]> input, int first, int second) {
    var a = input.get(first);
    var b = input.get(second);
    var ltc = new int[]{Math.min(a[0], b[0]), Math.min(a[1], b[1])};
    var rbc = new int[]{Math.max(a[0], b[0]), Math.max(a[1], b[1])};

    //finding if our square is crossed by any lines
    for (var line : horizontals) {
        if (line.y >= ltc[1] && line.y <= rbc[1]) {
            if (line.y == ltc[1] && line.x[0] == ltc[0]) {
                continue;
            } else if (line.y == rbc[1] && line.x[1] == rbc[0]) {
                continue;
            }
            var c = line.x;
            if ((a[0] <= c[0] && c[0] <= b[0]) || (a[0] <= c[1] && c[1] <= b[0]) || (a[0] >= c[0] && c[1] >= b[0])) {
                return false;
            }
        }
    }
    for (var line : verticals) {
        if (line.x >= ltc[0] && line.x <= rbc[0]) {
            if (line.x == ltc[0] && line.y[0] == ltc[1]) {
                continue;
            } else if (line.x == rbc[0] && line.y[1] == rbc[1]) {
                continue;
            }
            var c = line.y;
            if ((a[1] <= c[0] && c[0] <= b[1]) || (a[1] <= c[1] && c[1] <= b[1]) || (a[1] >= c[0] && c[1] >= b[1])) {
                return false;
            }
        }
    }
    return true;
}

private long countRectangleArea(int[] a, int[] b) {
    return (long) (Math.abs(a[0] - b[0]) + 1) * (Math.abs(a[1] - b[1]) + 1);
}

private record VerticalLine(int x, int[] y) {}

private record HorizontalLine(int[] x, int y) {}

