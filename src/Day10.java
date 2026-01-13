import static java.lang.Long.min;

void main() {
    var testData = List.of(
            parse("[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}"),
            parse("[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}"),
            parse("[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}")
    );
    System.out.println(testData.stream().mapToInt(this::fewestButtonPressingToTurnOn).sum());
    System.out.println(testData.stream().mapToLong(this::fewestButtonPressingToSetJoltageV2).sum());


    var sc = new Scanner(System.in);
    var machines = new ArrayList<Machine>();
    while (sc.hasNext()) {
        var str = sc.nextLine();
        machines.add(parse(str));
    }
    System.out.println(machines.stream().mapToInt(this::fewestButtonPressingToTurnOn).sum());
    System.out.println(machines.stream().mapToLong(this::fewestButtonPressingToSetJoltageV2).sum());

}

private long fewestButtonPressingToSetJoltageV2(Machine machine) {
    return countFewestButtonsToPress(machine.buttons(), machine.joltageRequirements(), new HashMap<>(), new HashMap<>());
}

private long countFewestButtonsToPress(List<int[]> buttons,
                                       Joltage requirement,
                                       HashMap<IndicatorLights, List<Set<Integer>>> switchLightsCache,
                                       HashMap<Joltage, Long> resultCache) {
    if (resultCache.containsKey(requirement)) {
        return resultCache.get(requirement);
    }
    var zero = true;

    boolean[] some = new boolean[requirement.get().length];
    for (int i = 0; i < some.length; i++) {
        some[i] = requirement.get()[i] % 2 != 1;
        if (requirement.get()[i] != 0) {
            zero = false;
        }
    }
    if (zero) {
        resultCache.put(requirement, 0L);
        return 0;
    }
    List<Set<Integer>> variants;
    var il = new IndicatorLights(some);
    if (switchLightsCache.containsKey(il)) {
        variants = switchLightsCache.get(il);
    } else {
        variants = getVariants(buttons, il);
        switchLightsCache.put(il, variants);
    }
    long answer = 10_000_000 / 2;
    for (var variant : variants) {
        var newR = Arrays.copyOf(requirement.get(), requirement.get().length);
        boolean findNegative = false;
        for (int i : variant) {
            for (int j : buttons.get(i)) {
                newR[j]--;
                if (newR[j] < 0) {
                    findNegative = true;
                }
            }
        }
        for (int i = 0; i < newR.length; i++) {
            if (newR[i] % 2 == 1) {
                throw new RuntimeException("OOOOPS " + newR[i]);
            }
            newR[i] = newR[i] / 2;
        }
        var newRequirement = new Joltage(newR);
        if (findNegative) continue;
        answer = min(answer, variant.size() + 2L * countFewestButtonsToPress(buttons, newRequirement, switchLightsCache, resultCache));
    }
    resultCache.put(requirement, answer);
    return answer;
}

private List<Set<Integer>> getVariants(List<int[]> buttons, IndicatorLights il) {
    int limit = Math.powExact(2, buttons.size());
    var result = new ArrayList<Set<Integer>>();
    for (int i = 0; i < limit; i++) {
        var c = i;
        var s = new HashSet<Integer>();
        for (int j = 0; j < buttons.size() && c > 0; j++) {
            if ((c & 1) == 1) {
                s.add(j);
            }
            c = c >> 1;
        }
        var copyB = il.getDataCopy();
        for (var j : s) {
            for (var k : buttons.get(j)) {
                copyB[k] = !copyB[k];
            }
        }
        boolean success = true;
        for (boolean v : copyB) {
            if (!v) {
                success = false;
                break;
            }
        }
        if (success) {
            result.add(s);
        }
    }
    return result;
}

private Machine parse(String str) {
    var l = str.split(" ");
    var state = l[0].substring(1, l[0].length() - 1).toCharArray();

    boolean[] requiredState = new boolean[state.length];
    for (int i = 0; i < state.length; i++) {
        requiredState[i] = state[i] == '#';
    }

    var buttons = new ArrayList<int[]>();
    for (int i = 1; i < l.length - 1; i++) {
        buttons.add(Arrays.stream(l[i].substring(1, l[i].length() - 1).split(",")).mapToInt(Integer::parseInt).toArray());
    }
    var joltage = Arrays.stream(
                    l[l.length - 1]
                            .substring(1, l[l.length - 1].length() - 1) //remove brackets
                            .split(",")
            )
            .mapToInt(Integer::parseInt)
            .toArray();

    return new Machine(requiredState, buttons, new Joltage(joltage));
}

private int fewestButtonPressingToTurnOn(Machine machine) {
    boolean[] currentState = new boolean[machine.requiredState.length];
    var queue = new HashSet<boolean[]>();
    var nextQueue = new HashSet<boolean[]>();
    int steps = 0;
    queue.add(currentState);
    while (true) {
        steps++;
        for (var state : queue) {
            for (var buttonPress : machine.buttons) {
                var s = state.clone();
                for (int i : buttonPress) {
                    s[i] = !s[i];
                }
                if (Arrays.equals(s, machine.requiredState)) {
                    return steps;
                }
                nextQueue.add(s);
            }
        }
        var tmp = queue;
        queue = nextQueue;
        nextQueue = tmp;
        nextQueue.clear();
    }
}

private record Machine(boolean[] requiredState, List<int[]> buttons, Joltage joltageRequirements) {
}

private record IndicatorLights(boolean[] indicators) {

    public boolean[] getDataCopy() {
        return Arrays.copyOf(indicators, indicators.length);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IndicatorLights that = (IndicatorLights) o;
        return Objects.deepEquals(indicators, that.indicators);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(indicators);
    }
}

private record Joltage(int[] jolt) {

    private int[] get() {
        return jolt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Joltage joltage = (Joltage) o;
        return Objects.deepEquals(jolt, joltage.jolt);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(jolt);
    }

}