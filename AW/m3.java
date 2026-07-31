package AW;

import java.util.HashMap;
import java.util.*;

public class m3 {
    public void ptefixusm(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();

        int sum = 0;
        int count = 0;
        map1.put(0, 1);
        for (int value : arr) {
            sum = sum + value;

            if (map1.containsKey(sum - k)) {
                count = count + map1.get(sum - k);
            }
            if (map1.containsKey(sum)) {
                int og = map1.get(sum);
                int h1 = og + 1;
                map1.put(sum, h1);
            } else {
                map1.put(sum, 1);
            }

        }
        System.out.println(count);
    }

    public void sumarray(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int sum = 0;
        int maxlen = 0;
        map1.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (map1.containsKey(sum - k)) {
                maxlen = Math.max(maxlen, i - map1.get(sum - k));

            }
            if (!map1.containsKey(sum)) {
                map1.put(sum, i);
            }
        }
        System.out.println(maxlen);
    }

    public void maximumlength(int arr[]) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int maxlen = 0;
        int sum = 0;
        map1.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = -1;
            }
            sum = sum + arr[i];
            if (map1.containsKey(sum)) {

                maxlen = Math.max(maxlen, i - map1.get(sum));

            }
            if (!map1.containsKey(sum)) {
                map1.put(sum, i);
            }

        }
        System.out.println(maxlen);

    }

    public void maxdidv(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        map1.put(0, 1);
        int j = 0;
        int sum = 0;
        int count = 0;
        while (j < arr.length) {
            sum += arr[j];
            int rem = sum % k;
            if (rem < 0) {
                rem = rem + k;

            }
            if (map1.containsKey(rem)) {

                int h = map1.get(rem);
                count = count + h;

                int og = h + 1;
                map1.put(rem, og);
            } else {
                map1.put(rem, 1);
            }
            j++;

        }
    }

    public void longestrem(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int j = 0;
        int sum = 0;
        int maxlen = 0;
        map1.put(0, -1);
        while (j < arr.length) {
            sum += arr[j];
            int rem = sum % k;
            if (rem < 0) {
                rem = rem + k;
            }
            if (map1.containsKey(rem)) {
                int h = map1.get(rem);
                int len = j - h;
                maxlen = Math.max(maxlen, len);
            } else {
                map1.put(rem, j);
            }
            j++;

        }
        System.out.println(maxlen);
    }

}

class maiolkonde {
    public static void main(String[] args) {
        m3 hde = new m3();
        int arr[] = { 1, 1, 1 };
        int arr2[] = { 1, -1, 5, -2, 3 };
        int k = 3;
        int arr4[] = { 0, 1, 0, 1, 1, 1, 0 };
        int arr5[] = { 4, 5, 0, -2, -3, 1 };
        // hde.ptefixusm(arr, 2);
        // hde.sumarray(arr2, k);
        hde.maximumlength(arr4);
        hde.maxdidv(arr5, 5);

    }
}