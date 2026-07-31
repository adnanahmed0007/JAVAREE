package heap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class b4 {
    public void frequenword(String arr[], int k) {
        HashMap<String, Integer> map1 = new HashMap<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.reversed();
        for (String word : arr) {
            if (map1.containsKey(word)) {
                int h = map1.get(word);
                int og = h + 1;
                map1.put(word, og);
            } else {
                map1.put(word, 1);
            }
        }
        PriorityQueue<String> pq = new PriorityQueue<>(
                (a, b) -> {
                    int h = map1.get(a);
                    int h1 = map1.get(b);
                    if (h != h1) {
                        return h - h1;
                    } else {
                        return b.compareTo(a);
                    }
                });

        for (String key : map1.keySet()) {
            pq.add(key);
            if (pq.size() > k) {
                pq.poll();

            }
        }
        String str[] = new String[k];
        int i = k - 1;
        while (!pq.isEmpty()) {

            str[i--] = pq.poll();

        }
        for (String str1 : str) {
            System.out.println(str1);
        }

    }

}

class main92dd {
    public static void main(String[] args) {
        b4 k1 = new b4();
        String words[] = { "i", "love", "leetcode", "i", "love", "coding" };
        int k = 2;
        k1.frequenword(words, k);

    }
}
