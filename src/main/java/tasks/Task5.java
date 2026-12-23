package tasks;

import java.util.*;

public class Task5 {
    public static void run() {
        long[] a = {1, 1, 1, 2, 3, -1, 2};
        long k = 3;

        System.out.println("Массив: " + Arrays.toString(a));
        System.out.println("k = " + k);

        HashMap<Long, Integer> cnt = new HashMap<>();
        cnt.put(0L, 1);
        long pref = 0;
        long ans = 0;
        for (long x : a) {
            pref += x;
            ans += cnt.getOrDefault(pref - k, 0);
            cnt.merge(pref, 1, Integer::sum);
        }
        System.out.println("Количество подмассивов с суммой " + k + ": " + ans);
    }
}