package tasks;

import java.util.*;

public class Task3 {
    public static void run() {
        long[][] a = {{1, 3}, {2, 6}, {8, 10}, {15, 18}, {17, 20}};

        System.out.println("Исходные интервалы:");
        for (long[] iv : a) System.out.println("  [" + iv[0] + ", " + iv[1] + "]");

        Arrays.sort(a, (x, y) -> Long.compare(x[0], y[0]));

        List<long[]> res = new ArrayList<>();
        for (long[] iv : a) {
            if (res.isEmpty() || res.get(res.size() - 1)[1] < iv[0]) {
                res.add(new long[]{iv[0], iv[1]});
            } else {
                res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], iv[1]);
            }
        }

        System.out.println("Объединенные интервалы (" + res.size() + " шт.):");
        for (long[] iv : res) System.out.println("  [" + iv[0] + ", " + iv[1] + "]");
    }
}