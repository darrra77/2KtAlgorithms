package tasks;

import java.util.*;

public class Task4 {
    public static void run() {
        long[] w = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;

        System.out.println("Веса: " + Arrays.toString(w));
        System.out.println("Дней: " + days);

        long lo = 0, hi = 0;
        for (long x : w) {
            if (x > lo) lo = x;
            hi += x;
        }

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (canShip(w, days, mid)) hi = mid;
            else lo = mid + 1;
        }
        System.out.println("Мин. вместимость корабля: " + lo);
    }

    private static boolean canShip(long[] w, int days, long cap) {
        int used = 1;
        long cur = 0;
        for (long x : w) {
            if (cur + x > cap) {
                used++;
                cur = x;
                if (used > days) return false;
            } else {
                cur += x;
            }
        }
        return true;
    }
}