void main() {
    var testData = List.of(
            new long[]{162, 817, 812},
            new long[]{57, 618, 57},
            new long[]{906, 360, 560},
            new long[]{592, 479, 940},
            new long[]{352, 342, 300},
            new long[]{466, 668, 158},
            new long[]{542, 29, 236},
            new long[]{431, 825, 988},
            new long[]{739, 650, 466},
            new long[]{52, 470, 668},
            new long[]{216, 146, 977},
            new long[]{819, 987, 18},
            new long[]{117, 168, 530},
            new long[]{805, 96, 715},
            new long[]{346, 949, 466},
            new long[]{970, 615, 88},
            new long[]{941, 993, 340},
            new long[]{862, 61, 35},
            new long[]{984, 92, 344},
            new long[]{425, 690, 689}
    );

    IO.println(connectAndFindThreeLargestCircuits(testData, 10)); //40
    IO.println(connectAndFindTheLastConnectionBeforeUniting(testData)); //25272


    var sc = new Scanner(System.in);
    var input = new ArrayList<long[]>();
    while (sc.hasNext()) {
        input.add(
                Arrays.stream(sc.nextLine().trim().split(",")).mapToLong(Long::parseLong).toArray()
        );
    }
    IO.println(connectAndFindThreeLargestCircuits(input, 1000));
    IO.println(connectAndFindTheLastConnectionBeforeUniting(input));

}

private long connectAndFindTheLastConnectionBeforeUniting(List<long[]> input) {
    var circuitsDistances = getDistances(input);
    var boxesToCircuits = new HashMap<Integer, Integer>(); //boxes to circuit set
    var circuitsToBoxes = new HashMap<Integer, List<Integer>>(); //circuit set to size

    circuitsDistances.sort(Comparator.comparingDouble(d -> d.distance));
    int circuitsSetNum = 0;
    int totalBoxInCircuits = 0;
    int i = -1;
    while (!(circuitsToBoxes.size() == 2 && totalBoxInCircuits == input.size()) && !(circuitsToBoxes.size() == 1 && totalBoxInCircuits == input.size() - 1)) {
        i++;
        int a = circuitsDistances.get(i).circuits[0];
        int b = circuitsDistances.get(i).circuits[1];
        if (!boxesToCircuits.containsKey(a) && !boxesToCircuits.containsKey(b)) {
            int newCircuit = circuitsSetNum;
            circuitsSetNum++;
            boxesToCircuits.put(a, newCircuit);
            boxesToCircuits.put(b, newCircuit);
            var circuit = new ArrayList<Integer>();
            circuit.add(a);
            circuit.add(b);
            circuitsToBoxes.put(newCircuit, circuit);
            totalBoxInCircuits += 2;
            continue;
        } else if (boxesToCircuits.containsKey(a) && boxesToCircuits.containsKey(b)) {
            var oldACircuit = boxesToCircuits.get(a);
            var oldBCircuit = boxesToCircuits.get(b);
            if (oldBCircuit.equals(oldACircuit)) {
                continue;
            }
            boxesToCircuits.put(a, oldBCircuit);
            circuitsToBoxes.get(oldACircuit).forEach(
                    box -> boxesToCircuits.put(box, oldBCircuit)
            );
            circuitsToBoxes.get(oldBCircuit).addAll(circuitsToBoxes.get(oldACircuit));
            circuitsToBoxes.remove(oldACircuit);
            continue;
        } else if (boxesToCircuits.containsKey(b)) {
            var tmp = a;
            a = b;
            b = tmp;
        }
        var aCircuit = boxesToCircuits.get(a);
        boxesToCircuits.put(b, aCircuit);
        circuitsToBoxes.get(aCircuit).add(b);
        totalBoxInCircuits += 1;
    }
    i++;
    while (true) {
        int a = circuitsDistances.get(i).circuits[0];
        int b = circuitsDistances.get(i).circuits[1];
        if (boxesToCircuits.containsKey(a) && boxesToCircuits.containsKey(b)) {
            var oldACircuit = boxesToCircuits.get(a);
            var oldBCircuit = boxesToCircuits.get(b);
            if (!oldBCircuit.equals(oldACircuit)) {
                return input.get(a)[0] * input.get(b)[0];
            }
        } else if (boxesToCircuits.containsKey(a)) {
            return input.get(a)[0] * input.get(b)[0];
        } else if (boxesToCircuits.containsKey(b)) {
            return input.get(a)[0] * input.get(b)[0];
        } else {
            throw new RuntimeException("What?");
        }
        i++;
    }
}

private static long connectAndFindThreeLargestCircuits(List<long[]> input, long numberOfConnections) {
    var circuitsDistances = getDistances(input);
    var boxesToCircuits = new HashMap<Integer, Integer>(); //boxes to circuit set
    var circuitsToBoxes = new HashMap<Integer, List<Integer>>(); //circuit set to size

    circuitsDistances.sort(Comparator.comparingDouble(d -> d.distance));
    int circuitsSetNum = 0;
    for (int i = 0; i < numberOfConnections; i++) {
        int a = circuitsDistances.get(i).circuits[0];
        int b = circuitsDistances.get(i).circuits[1];
        if (!boxesToCircuits.containsKey(a) && !boxesToCircuits.containsKey(b)) {
            int newCircuit = circuitsSetNum;
            circuitsSetNum++;
            boxesToCircuits.put(a, newCircuit);
            boxesToCircuits.put(b, newCircuit);
            var circuit = new ArrayList<Integer>();
            circuit.add(a);
            circuit.add(b);
            circuitsToBoxes.put(newCircuit, circuit);
            continue;
        } else if (boxesToCircuits.containsKey(a) && boxesToCircuits.containsKey(b)) {
            var oldACircuit = boxesToCircuits.get(a);
            var oldBCircuit = boxesToCircuits.get(b);
            if (oldBCircuit.equals(oldACircuit)) {
                continue;
            }
            boxesToCircuits.put(a, oldBCircuit);
            circuitsToBoxes.get(oldACircuit).forEach(
                    box -> boxesToCircuits.put(box, oldBCircuit)
            );
            circuitsToBoxes.get(oldBCircuit).addAll(circuitsToBoxes.get(oldACircuit));
            circuitsToBoxes.remove(oldACircuit);
            continue;
        } else if (boxesToCircuits.containsKey(b)) {
            var tmp = a;
            a = b;
            b = tmp;
        }
        var aCircuit = boxesToCircuits.get(a);
        boxesToCircuits.put(b, aCircuit);
        circuitsToBoxes.get(aCircuit).add(b);
    }
    var top3CircuitSize = circuitsToBoxes.values()
            .stream()
            .map(List::size)
            .sorted(Comparator.reverseOrder())
            .limit(3)
            .mapToInt(x -> x)
            .toArray();
    return (long) top3CircuitSize[0] * top3CircuitSize[1] * top3CircuitSize[2];
}

private static ArrayList<Distance> getDistances(List<long[]> input) {
    var circuitsDistances = new ArrayList<Distance>();
    for (int i = 0; i < input.size(); i++) {
        for (int j = i + 1; j < input.size(); j++) {
            var a = input.get(i);
            var b = input.get(j);
            circuitsDistances.add(
                    new Distance(
                            (a[0] - b[0]) * (a[0] - b[0]) +
                                    (a[1] - b[1]) * (a[1] - b[1]) +
                                    (a[2] - b[2]) * (a[2] - b[2]),
                            new int[]{i, j}
                    )
            );
        }
    }
    return circuitsDistances;
}

record Distance(long distance, int[] circuits) {
}


