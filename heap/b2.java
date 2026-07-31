package heap;

import java.util.*;

public class b2 {
    public static void main(String[] args) {
        int arr[] = { 3, 2, 1, 5, 6, 4 };
        int k = 2;
        PriorityQueue<Integer> hp1 = new PriorityQueue<>();

        for (int value : arr) {
            hp1.add(value);
            if (hp1.size() > k) {
                hp1.poll();

            }

        }
        System.out.println(hp1.poll());

    }
}
