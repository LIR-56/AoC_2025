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
    var horizontalLines = new ArrayList<HorizontalLine>();
    var verticalLines = new ArrayList<VerticalLine>();
    var a = input.getFirst();
    var b = input.getLast();
    var farthestHorizontalPoint = Integer.MIN_VALUE;
    var firstIsInner = true;
    if (a[0] == b[0]) {
        verticalLines.add(new VerticalLine(a[0], new int[]{Math.min(a[1], b[1]), Math.max(a[1], b[1])}, true));
        farthestHorizontalPoint = a[0];
    } else {
        horizontalLines.add(new HorizontalLine(new int[]{Math.min(a[0], b[0]), Math.max(a[0], b[0])}, a[1] ,true));
    }

    for (int i = 1; i < input.size(); i++) {
        a = input.get(i);
        b = input.get(i - 1);
        if (a[0] == b[0]) {
            var previousLine = horizontalLines.getLast();
            var y = new int[]{Math.min(a[1], b[1]), Math.max(a[1], b[1])};
            boolean isLeftFirst = countIsLeftFirst(previousLine, a[0], y);
            verticalLines.add(new VerticalLine(a[0], y, isLeftFirst));
            if (a[0] > farthestHorizontalPoint) {
                farthestHorizontalPoint = a[0];
                firstIsInner = isLeftFirst;
            }
        } else {
            var previousLine = verticalLines.getLast();
            int[] x = new int[]{Math.min(a[0], b[0]), Math.max(a[0], b[0])};
            boolean isUpFirst = countIsUpFirst(previousLine, x, a[1]);
            horizontalLines.add(new HorizontalLine(x, a[1], isUpFirst));
        }
    }


    for (int i = 0; i < input.size(); i++) {
        a = input.get(i);
        for (int j = i + 1; j < input.size(); j++) {
            b = input.get(j);
            long area = countRectangleArea(a, b);
            if (area > biggestArea) {
                if (isGoodRectangle(horizontalLines, verticalLines, input, i, j, firstIsInner))
                    biggestArea = area;
            }
        }
    }
    return biggestArea;
}

private boolean countIsUpFirst(VerticalLine previousVerticalLine, int[] x, int y) {
    if (previousVerticalLine.y()[1] == y && previousVerticalLine.x() == x[0]) {
        return !previousVerticalLine.isLeftFirst();
    } else if (previousVerticalLine.y()[1] == y && previousVerticalLine.x() == x[1]) {
        return previousVerticalLine.isLeftFirst();
    } else if (previousVerticalLine.y()[0] == y && previousVerticalLine.x() == x[0]) {
        return previousVerticalLine.isLeftFirst();
    } else if (previousVerticalLine.y()[0] == y && previousVerticalLine.x() == x[1]) {
        return !previousVerticalLine.isLeftFirst();
    } else {
        throw new RuntimeException(String.format("Oops with countIsLeftFirst!\nPrevious line: x - %d, y - %d - %d.\nNew line: x - %d - %d, y - %d",
                previousVerticalLine.x(), previousVerticalLine.y()[0], previousVerticalLine.y()[1],
                x[0], x[1], y));
    }
}

private boolean countIsLeftFirst(HorizontalLine previousHorizontalLine, int x, int[] y) {
    if (previousHorizontalLine.x()[1] == x && previousHorizontalLine.y() == y[0]) {
        return !previousHorizontalLine.isUpFirst();
    } else if (previousHorizontalLine.x()[1] == x && previousHorizontalLine.y() == y[1]) {
        return previousHorizontalLine.isUpFirst();
    } else if (previousHorizontalLine.x()[0] == x && previousHorizontalLine.y() == y[0]) {
        return previousHorizontalLine.isUpFirst();
    } else if (previousHorizontalLine.x()[0] == x && previousHorizontalLine.y() == y[1]) {
        return !previousHorizontalLine.isUpFirst();
    } else {
        throw new RuntimeException(String.format("Oops with countIsLeftFirst!\nPrevious line: x - %d - %d, y - %d.\nNew line: x - %d, y - %d - %d",
                previousHorizontalLine.x()[0], previousHorizontalLine.x()[1], previousHorizontalLine.y(),
                x, y[0], y[1]));
    }
}

private boolean isGoodRectangle(Collection<HorizontalLine> horizontals, Collection<VerticalLine> verticals, List<int[]> input, int first, int second, boolean firstIsInner) {
    var a = input.get(first);
    var b = input.get(second);
    var ltc /* left top corner */ = new int[]{Math.min(a[0], b[0]), Math.min(a[1], b[1])};
    var rbc /* right bottom corner */ = new int[]{Math.max(a[0], b[0]), Math.max(a[1], b[1])};

    //finding if our square is crossed by any lines
    for (var line : horizontals) {
        if (line.y() == ltc[1]) {
            if(line.x()[0] == ltc[0]) {
                if (line.isUpFirst() == firstIsInner) {
                    if (ltc[1] != rbc[1]) {
                        return false;
                    }
                }
            }
            continue;
        }
        if (line.y() == rbc[1]) {
            if (line.x()[1] == rbc[0]) {
                if (line.isUpFirst() != firstIsInner) {
                    if (ltc[1] != rbc[1]) {
                        return false;
                    }
                }
                continue;
            }
        }
        if (line.y() > ltc[1] && line.y() < rbc[1]) {
            var c = line.x;
            if ((ltc[0] >= c[0] && rbc[0] <= c[1]) || (ltc[0] < c[0] && rbc[0] > c[0]) || (ltc[0] < c[1] && rbc[0] > c[1])) {
                    //(a[0] <= c[0] && c[0] <= b[0]) || (a[0] <= c[1] && c[1] <= b[0]) || (a[0] >= c[0] && c[1] >= b[0])) {
                return false;
            }
        }
    }
    for (var line : verticals) {
        if (line.x() == ltc[0]) {
            if (line.y()[0] == ltc[1]) {
                if (line.isLeftFirst() == firstIsInner) {
                    if (ltc[0] != rbc[0]) {
                        return false;
                    }
                }
                continue;
            }
        }
        if (line.x() == rbc[0]) {
            if (line.y()[1] == rbc[1]) {
                if (line.isLeftFirst() != firstIsInner) {
                    if (ltc[0] != rbc[0]) {
                        return false;
                    }
                }
                continue;
            }
        }
        if (line.x() > ltc[0] && line.x() < rbc[0]) {
            var c = line.y;
            if ((ltc[1] >= c[0] && rbc[1] <= c[1]) || (ltc[1] < c[0] && rbc[1] > c[0]) || (ltc[1] < c[1] && rbc[1] > c[1])) {
            //if ((a[1] <= c[0] && c[0] <= b[1]) || (a[1] <= c[1] && c[1] <= b[1]) || (a[1] >= c[0] && c[1] >= b[1])) {
                return false;
            }
        }
    }
    return true;
}

private long countRectangleArea(int[] a, int[] b) {
    return (long) (Math.abs(a[0] - b[0]) + 1) * (Math.abs(a[1] - b[1]) + 1);
}

private record VerticalLine(int x, int[] y, boolean isLeftFirst) {}

private record HorizontalLine(int[] x, int y, boolean isUpFirst) {}

