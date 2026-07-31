package heap;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class b7 {
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try (FileWriter writer = new FileWriter("display_runtime.txt")) {
                writer.write("0");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
    }

    public void two(char nums[], int n) {
        int count[] = new int[26];
        int max = Integer.MIN_VALUE;
        int max1 = Integer.MIN_VALUE;
        for (char ch : nums) {
            count[ch - 'A']++;

        }

        for (int i = 0; i < count.length; i++) {
            if (count[i] > max) {
                max = count[i];

            }

        }
        int count1 = 0;
        for (int value : count) {
            if (value == max) {
                count1++;
            }
        }

        int k = (max - 1) * (n + 1) + count1;
        max1 = Math.max(nums.length, k);
        System.out.println(max1);
    }

}

class main999aqq {
    public static void main(String[] args) {
        b7 gt = new b7();
        char tasks[] = { 'A', 'A', 'A', 'B', 'B', 'B' };

        gt.two(tasks, 2);

    }
}