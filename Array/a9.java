package Array;

import java.util.HashMap;

public class a9 {
    public void fruits(int arr[]) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int left = 0;

        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            if (map1.containsKey(arr[i])) {
                int h = map1.get(arr[i]);
                int og = h + 1;
                map1.put(arr[i], og);
            } else {
                map1.put(arr[i], 1);
            }
            if (map1.size() > 2) {
                while (map1.size() > 2) {
                    int h = map1.get(arr[left]);
                    h = h - 1;
                    if (h == 0) {
                        map1.remove(arr[left]);

                    } else {
                        map1.put(arr[left], h);
                    }
                    left++;

                }

            }
            max = Math.max(max, i - left + 1);
        }
        System.out.println(max);

    }

}

class mainsqxs {
    public static void main(String[] args) {
        a9 gxs = new a9();
        int arr[] = { 0, 1, 2, 2 };
        gxs.fruits(arr);
    }
}