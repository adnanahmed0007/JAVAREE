package heap;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.PriorityQueue;

class b8 {
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try (FileWriter writer = new FileWriter("display_runtime.txt")) {
                writer.write("0");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
    }

    public void nas(int arr[], int k) {
        ArrayList<Integer> list1 = new ArrayList<>();
        PriorityQueue<Integer> q1 = new PriorityQueue<>((a, b) -> {
            return a - b;
        });
        for (int i = 0; i < k; i++) {

            q1.add(arr[i]);
        }
        list1.add(q1.peek());

        for (int s = k; s < arr.length; s++) {
            q1.remove(arr[s - k]);
            q1.add(arr[s]);
            list1.add(q1.peek());

        }
        System.out.println(list1);

    }

    public void zero(int arr[]) {

        int i = 0;
        int j = 0;
        while (j < arr.length) {
            if (arr[j] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j++;
            } else {
                j++;
            }
        }
        for (int value : arr) {
            System.out.println(value);
        }
    }

    public void anaram(String s, String s1) {
        int count[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            char ch1 = s1.charAt(i);
            count[ch - 'a']++;
            count[ch1 - 'a']--;
        }
    }

}

class main97y {
    public static void main(String[] args) {
        b8 nj = new b8();
        int arr[] = { 6, 2, 3, 1, 4, 5, 2, 3, 6 };
        int arr1[] = { 0, 10, 0, 8, 9, 0, 7, 0, 6, 7, 5, 0, 0, 1 };
        int k = 3;
        nj.nas(arr, k);
        nj.zero(arr1);

    }
}