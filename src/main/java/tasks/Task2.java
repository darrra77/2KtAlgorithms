package tasks;

import java.util.*;

public class Task2 {
    public static void run() {
        long[] nums = {1, 2, 3, 4, 5};
        int[][] queries = {{0, 2}, {1, 3}, {0, 4}};

        System.out.println("Массив: " + Arrays.toString(nums));
        System.out.println("Запросы: " + Arrays.deepToString(queries));

        int n = nums.length;
        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++) pref[i + 1] = pref[i] + nums[i];

        for (int[] q : queries) {
            int L = q[0], R = q[1];
            long sum = pref[R + 1] - pref[L];
            System.out.println("Сумма [" + L + "," + R + "] = " + sum);
        }
    }
}