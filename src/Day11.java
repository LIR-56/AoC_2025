void main() {
    var testData = new HashMap<String, List<String>>();
    testData.put("aaa", List.of("you", "hhh"));
    testData.put("you", List.of("bbb", "ccc"));
    testData.put("bbb", List.of("ddd", "eee"));
    testData.put("ccc", List.of("ddd", "eee", "fff"));
    testData.put("ddd", List.of("ggg"));
    testData.put("eee", List.of("out"));
    testData.put("fff", List.of("out"));
    testData.put("ggg", List.of("out"));
    testData.put("hhh", List.of("ccc", "fff", "iii"));
    testData.put("iii", List.of("out"));
    IO.println(countPathsFromYouToOut(testData)); //5

    var testData2 = new HashMap<String, List<String>>();
    testData2.put("svr", List.of("aaa", "bbb"));
    testData2.put("aaa", List.of("fft"));
    testData2.put("fft", List.of("ccc"));
    testData2.put("bbb", List.of("tty"));
    testData2.put("tty", List.of("ccc"));
    testData2.put("ccc", List.of("ddd", "eee"));
    testData2.put("ddd", List.of("hub"));
    testData2.put("hub", List.of("fff"));
    testData2.put("eee", List.of("dac"));
    testData2.put("dac", List.of("fff"));
    testData2.put("fff", List.of("ggg", "hhh"));
    testData2.put("ggg", List.of("out"));
    testData2.put("hhh", List.of("out"));
    IO.println(countPathsFromSvrToOut(testData2)); //2


    var sc = new Scanner(System.in);
    var devices = new HashMap<String, List<String>>();
    while (sc.hasNext()) {
        var str = sc.nextLine().split(":");

        devices.put(str[0].trim(), Arrays.stream(str[1].trim().split(" ")).toList());
    }

    IO.println(countPathsFromYouToOut(devices));
    IO.println(countPathsFromSvrToOut(devices));
}

private long countPathsFromSvrToOut(HashMap<String, List<String>> devices) {
    return countPathsToOutWithDacAndFft(devices, "svr", new HashMap<>())[0];
}

private long[] countPathsToOutWithDacAndFft(HashMap<String, List<String>> devices, String from, HashMap<String, long[]> countedPaths) {
    if (countedPaths.containsKey(from)) {
        return countedPaths.get(from);
    }
    if (from.equals("out")) {
        return new long[]{0, 0, 0, 1};  //path with both, "dac", "fft", none
    }
    long[] sum = new long[]{0, 0, 0, 0};
    for (var device : devices.get(from)) {
        var c = countPathsToOutWithDacAndFft(devices, device, countedPaths);
        if (!from.equals("dac") && !from.equals("fft")) {
            sum[0] += c[0];
            sum[1] += c[1];
            sum[2] += c[2];
            sum[3] += c[3];
        } else if (from.equals("dac")) {
            sum[0] += c[2];
            sum[1] += c[3];
            if (c[1] != 0 || c[0] != 0) {
                throw new RuntimeException("Unexpected result from " + from +
                        " while visiting " + device + " "
                        + c[0] + " " + c[1] + " " + c[2] + " " + c[3]);
            }
        } else if (from.equals("fft")) {
            sum[0] += c[1];
            sum[2] += c[3];
            if (c[2] != 0 || c[0] != 0) {
                throw new RuntimeException("Unexpected result from " + from +
                        " while visiting " + device + " "
                        + c[0] + " " + c[1] + " " + c[2] + " " + c[3]);
            }
        }
    }
    countedPaths.put(from, sum);
    return sum;
}

private int countPathsFromYouToOut(HashMap<String, List<String>> devices) {
    return countPathsToOut(devices, "you", new HashMap<>());

}

private int countPathsToOut(HashMap<String, List<String>> devices, String from, HashMap<String, Integer> countedPaths) {
    if (countedPaths.containsKey(from)) {
        return countedPaths.get(from);
    }
    if (from.equals("out")) {
        return 1;
    }
    int sum = 0;
    for (var device : devices.get(from)) {
        sum += countPathsToOut(devices, device, countedPaths);
    }
    countedPaths.put(from, sum);
    return sum;
}
