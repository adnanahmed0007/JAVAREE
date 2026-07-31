package AW;

import java.util.*;

public class m2 {
    public void subarray(int arr[], int k) {
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < k; i++) {
            sum += arr[i];

        }
        max = Math.max(max, sum);

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i - k];
            sum = sum + arr[i];
            max = Math.max(max, sum);

        }
        System.out.println(max);
    }

    public void count1(int arr[]) {
        int count = 0;
        int max = 0;
        for (int value : arr) {
            if (value == 1) {
                count++;
                max = Math.max(count, max);
            } else {
                count = 0;
            }
        }
        System.out.println(max);
    }

    public void countswap(int arr[], int k) {
        int i = 0;
        int j = 0;
        int count = 0;
        int max1 = 0;
        while (j < arr.length) {
            if (arr[j] == 0) {
                count++;
            }
            while (count > k) {
                if (arr[i] == 0) {
                    count--;
                }
                i++;

            }
            max1 = Math.max(max1, j - i + 1);
            j++;

        }
        System.out.println(max1);
    }

    public void maaium(int arr[], int k) {
        int prop = 1;
        int j = 0;
        int i = 0;
        int max = 0;
        while (j < arr.length) {
            prop = prop * arr[j];
            while (prop >= k) {
                prop = prop / arr[i];

                i++;
            }
            max = max + j - i + 1;
            j++;

        }
        System.out.println(max);
    }

    public void sum(int arr[], int k) {
        int sum = 0;
        int j = 0;
        int i = 0;
        int min = Integer.MAX_VALUE;

        while (j < arr.length) {
            sum = sum + arr[j];
            while (sum >= k) {
                min = Math.min(min, j - i + 1);
                sum = sum - arr[i];
                i++;
            }

            j++;
        }
        System.out.println(min);
    }

    public void largets(int arr[], int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < arr.length; i++) {
            dq.add(i);
            if (arr[i] > arr[dq.peek()]) {
                dq.remove();
                dq.add(i);
            }
        }
    }
}

class maibde {
    public static void main(String[] args) {
        m2 he = new m2();
        int arr[] = { 2, 1, 5, 1, 3, 2 };
        int arr1[] = { 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1 };
        int arr2[] = { 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0 };
        int arr3[] = { 10, 5, 2, 6 };
        int arr4[] = { 2, 3, 1, 2, 4, 3 };
        int nums[] = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;
        // he.subarray(arr, 3);
        // he.count1(arr1);
        // he.countswap(arr2, 2);
        // he.maaium(arr3, 100);
        // he.sum(arr4, 7);
        he.largets(nums, k);

    }
}