package heap;

import java.util.PriorityQueue;

public class b6 {
    public void maxiumost(int arr[]) {
        PriorityQueue<Integer> pq1 = new PriorityQueue<>();

        for (int value : arr) {
            pq1.add(value);
        }
        int sum = 0;
        int sum1 = 0;
        while (pq1.size() > 1) {
            int a = pq1.poll();
            int b = pq1.poll();
            System.out.println(a + " " + b);
            sum = a + b;
            sum1 += sum;
            pq1.add(sum);
            System.out.println(pq1);

        }
        System.out.println(sum1);

    }

}

class mainsaqq {
    public static void main(String[] args) {
        b6 gt = new b6();
        int ropes[] = { 2, 3, 4, 6 };
        gt.maxiumost(ropes);

    }
}