package tasks;

import java.util.*;

public class Task6 {
    public static void run() {
        long[] s = {0, 5, 15, 30, 35};
        long[] e = {30, 10, 20, 40, 45};

        System.out.println("Встречи:");
        for (int i = 0; i < s.length; i++)
            System.out.println("  [" + s[i] + ", " + e[i] + ")");

        long[] starts = s.clone();
        long[] ends = e.clone();
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int j = 0;
        for (int i = 0; i < starts.length; i++) {
            if (starts[i] < ends[j]) rooms++;
            else j++;
        }
        System.out.println("Минимальное количество переговорных комнат: " + rooms);
    }
}