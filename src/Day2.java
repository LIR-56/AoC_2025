void main() {
    //Test1
    var ranges = ("11-22,95-115,998-1012,1188511880-1188511890,222220-222224," +
            "1698522-1698528,446443-446449,38593856-38593862,565653-565659," +
            "824824821-824824827,2121212118-2121212124").split(",");
    IO.println(countWrongID1(ranges)); //1227775554
    IO.println(countWrongID2(ranges)); //4174379265

    var sc = new Scanner(System.in);
    ranges = sc.nextLine().split(",");
    IO.println(countWrongID1(ranges));
    IO.println(countWrongID2(ranges));
}

private static long countWrongID1(String[] ranges) {
    long result = 0;
    for (var range : ranges) {
        var h = range.split("-");
        var n = new long[]{Long.parseLong(h[0]), Long.parseLong(h[1])};
        var halfLeft = h[0].substring(0, h[0].length() / 2);
        var halfRight = h[0].substring(h[0].length() / 2);
        if (halfLeft.length() < halfRight.length()) { //10321 -> 100100
            halfLeft = String.valueOf(Math.powExact(10, halfLeft.length()));
            var intN = Integer.parseInt(halfLeft);
            long toCheck = Long.parseLong(halfLeft + halfLeft);
            while (toCheck <= n[1]) {
                result += toCheck;
                intN++;
                halfLeft = String.valueOf(intN);
                toCheck = Long.parseLong(halfLeft + halfLeft);
            }
        } else { //123456 || 456123
            long toCheck = Long.parseLong(halfLeft + halfLeft);
            if (toCheck <= n[1] && toCheck >= n[0]) {
                result += toCheck;
            }
            var intN = Integer.parseInt(halfLeft);
            intN++;
            halfLeft = String.valueOf(intN);
            toCheck = Long.parseLong(halfLeft + halfLeft);
            while (toCheck <= n[1]) {
                result += toCheck;
                intN++;
                halfLeft = String.valueOf(intN);
                toCheck = Long.parseLong(halfLeft + halfLeft);
            }
        }
    }
    return result;
}

private static long countWrongID2(String[] ranges) {
    long result = 0;
    for (var range : ranges) {
        var h = range.split("-");
        var n = new long[]{Long.parseLong(h[0]), Long.parseLong(h[1])};
        long i = n[0];
        while (i <= n[1]) {
            if (checkNumber(i)) {
                result += i;
            }
            i++;
        }
    }
    return result;
}

private static boolean checkNumber(long number) {
    var s = String.valueOf(number);
    for (int i = 1; i <= s.length() / 2; i++) {
        if (s.length() % i == 0) {
            var sub = s.substring(0, i);
            boolean broken = false;
            for (int j = 1; j < s.length() / i; j++) {
                if (!sub.equals(s.substring(j * i, (j + 1) * i))) {
                    broken = true;
                    break;
                }
            }
            if (!broken) {
                return true;
            }
        }
    }
    return false;
}