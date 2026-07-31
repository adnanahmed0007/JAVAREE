package heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class b1 {
    public void kthlargets(int arr[], int k) {
        PriorityQueue<Integer> hp1 = new PriorityQueue<>(Collections.reverseOrder());
        for (int value : arr) {
            hp1.add(value);
        }
        int s = 0;

        while (s < k) {
            hp1.poll();
        }
        System.out.println(hp1.peek());
    }

}

class main2d9d {
    public static void main(String[] args) {
        b1 ke = new b1();
        int arr[] = { 3, 2, 1, 5, 6, 4 };
        ke.kthlargets(arr, 2);
    }
}