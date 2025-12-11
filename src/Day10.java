void main() {
    var testData = List.of(
            parse("[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}"),
            parse("[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}"),
            parse("[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}")
    );
    System.out.println(testData.stream().mapToInt(this::fewestButtonPressingToTurnOn).sum());
    System.out.println(testData.stream().mapToInt(this::fewestButtonPressingToSetJoltage).sum());


    var sc = new Scanner(System.in);
    var machines = new ArrayList<Machine>();
    while (sc.hasNext()) {
        var str = sc.nextLine();
        machines.add(parse(str));
    }
    System.out.println(machines.stream().mapToInt(this::fewestButtonPressingToTurnOn).sum());
    System.out.println(machines.stream().mapToInt(this::fewestButtonPressingToSetJoltage).sum());

}


private int fewestButtonPressingToSetJoltageV2(Machine machine) {
    return 0;
}


private int fewestButtonPressingToSetJoltage(Machine machine) {
    Joltage currentState = new Joltage(new int[machine.joltageRequirements.get().length]);
    var visited = new HashSet<Joltage>();
    visited.add(currentState);

    var queue = new HashSet<Joltage>();
    var nextQueue = new HashSet<Joltage>();
    int steps = 0;
    queue.add(currentState);
    while (true) {
        steps++;
        for (var state : queue) {
            for (var buttonPress : machine.buttons) {
                var newState = state.increment(buttonPress);
                if (newState.equals(machine.joltageRequirements)) {
                    System.out.println(steps);
                    return steps;
                }
                if (visited.contains(newState)) {
                    continue;
                }
                if (newState.overjolt(machine.joltageRequirements)) {
                    visited.add(newState);
                    continue;
                }
                nextQueue.add(newState);
            }
        }
        var tmp = queue;
        queue = nextQueue;
        nextQueue = tmp;
        nextQueue.clear();
    }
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

private static class Joltage {
    private final int[] jolt;


    private Joltage(int[] jolt) {
        this.jolt = jolt;
    }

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

    Joltage increment(int[] toAdd){
        var newJolt = jolt.clone();
        for (var i : toAdd) {
            newJolt[i]++;
        }
        return new Joltage(newJolt);
    }

    boolean overjolt(Joltage another) {
        var x = get();
        for (int i = 0; i < jolt.length; i++) {
            if (x[i] < jolt[i]) {
                return true;
            }
        }
        return false;
    }
}