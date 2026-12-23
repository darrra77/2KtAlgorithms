package tasks;

import java.util.*;

public class Task1 {
    public static void run() {
        long[] nums = {1, 3, 5, 5, 7, 9};
        long target = 5;

        System.out.println("Массив: " + Arrays.toString(nums));
        System.out.println("Target: " + target);

        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        System.out.println("Ответ (индекс первого вхождения/позиция вставки): " + lo);
    }
}