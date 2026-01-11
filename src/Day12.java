void main() {

    var testData = new ArrayList<Region>() {
        { add(parse("4x4: 0 0 0 0 2 0")); }
        { add(parse("12x5: 1 0 1 0 2 2")); }
        { add(parse("12x5: 1 0 1 0 3 2")); }
    };

    System.out.println(testData.stream().mapToInt(x -> fit(x) ? 1 : 0).sum()); //It's not working this way, but actual puzzle is much easier then example


    var sc = new Scanner(System.in);
    var regions = new ArrayList<Region>();
    while (sc.hasNext()) {
        regions.add(parse(sc.nextLine()));
    }

    int result = 0;
    for (var region : regions) {
        if (fit(region)) {
            result++;
        }
    }
    System.out.println(result);
}

private boolean fit(Region region) {
    return (region.dimensions()[0] / 3) * (region.dimensions[1] / 3) >= Arrays.stream(region.requirements()).sum();
}

private Region parse(String s) {
    var s1 = s.split(":");
    int[] dimensions = Arrays.stream(s1[0].split("x")).mapToInt(Integer::parseInt).toArray();
    int [] requirements = Arrays.stream(s1[1].trim().split(" ")).mapToInt(Integer::parseInt).toArray();
    return new Region(dimensions, requirements);
}

private record Region(int[] dimensions, int[] requirements) {}
