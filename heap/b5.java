package heap;

import java.util.HashMap;
import java.util.PriorityQueue;

public class b5 {
    public void sortbyfreq(String s) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        char ch[] = s.toCharArray();
        for (char ch1 : ch) {
            if (map1.containsKey(ch1)) {
                int h = map1.get(ch1);
                map1.put(ch1, h + 1);
            } else {
                map1.put(ch1, 1);
            }
        }
        PriorityQueue<Character> pq1 = new PriorityQueue<>((a, b) -> {
            int h = map1.get(a);
            int h1 = map1.get(b);
            return h1 - h;

        });
        for (char key : map1.keySet()) {
            pq1.add(key);

        }
        StringBuilder sb = new StringBuilder();
        while (!pq1.isEmpty()) {
            char ch1 = pq1.poll();
            int k = map1.get(ch1);
            for (int i = 0; i < k; i++) {
                sb.append(ch1);
            }
        }
        System.out.println(sb.toString());

    }

    public void revsreword(String s) {
        String words[] = s.split("\\s+");
        String s1 = "";
        String s2 = "";
        for (int i = words.length - 1; i >= 0; i--) {
            StringBuilder sb = new StringBuilder();
            sb.append(words[i]).reverse();
            s2 = s2 + sb.toString() + " ";

            s1 = s1 + words[i] + " ";
        }
        System.out.println(s1);
        System.out.println(
                s2);

    }

}

class maineee {
    public static void main(String[] args) {
        b5 k2 = new b5();
        String s = "tree";
        String s1 = "hello words";
        k2.sortbyfreq(s);
        k2.revsreword(s1);

    }
}
