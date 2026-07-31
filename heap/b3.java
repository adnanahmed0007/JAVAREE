package heap;

import java.util.HashMap;
import java.util.PriorityQueue;

public class b3 {

    public void kath(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        for (int value : arr) {
            if (map1.containsKey(value)) {
                int h = map1.get(value);
                int og = h + 1;
                map1.put(value, og);
            } else {
                map1.put(value, 1);
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> a[1] - b[1]);
        for (int key : map1.keySet()) {
            int h = map1.get(key);
            pq.add(new int[] { key, h });
            if (pq.size() > k) {
                pq.poll();
            }
        }
        while (!pq.isEmpty()) {
            int pair[] = pq.poll();
            System.out.println("the elemt is" + " " + pair[0] + " " + " the frqircy is" + " " + pair[1]);
        }
    }

}

class maindde {
    public static void main(String[] args) {
        b3 ge = new b3();
        int arr[] = { 1, 1, 1, 2, 2, 3 };
        ge.kath(arr, 2);

    }
}