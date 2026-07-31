package kj;

import java.util.*;

public class k1 {
    public void sum(int n) {
        int sum = 0;
        for (int num = n; num != 0; num = num / 10) {
            int digit = num % 10;
            sum = sum + digit;

        }
        System.out.println(sum);
    }

    public void remov(String s) {
        HashSet<Character> set1 = new HashSet<>();
        String s1 = "";
        for (int i = 0; i < s.length(); i++) {
            set1.add(s.charAt(i));

        }
        for (char ch : set1) {
            s1 = s1 + ch;
        }
        System.out.println(s1);
    }

    public void secomnd(int arr[]) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value > first) {
                second = first;
                first = value;
            } else if (value > second && value != first) {
                second = value;
            }
        }
        System.out.println(second);
    }

    public void binary(int arr[], int k) {
        int i = 0;
        int j = arr.length - 1;
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] == k) {
                System.out.println("we got");
                break;
            } else if (arr[mid] < k) {
                i = mid + 1;
            } else {
                j = mid - 1;
            }
        }
    }

    public void sorting(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }

        }
        for (int value : arr) {
            System.out.println(value);
        }
    }

}

class mainsee {
    public static void main(String[] args) {
        k1 nk = new k1();
        int k = 123;
        int arr[] = { 1, 1, 2, 2, 3, 3, 4, 5, 6 };
        String s = "prograaming";
        nk.sum(k);
        nk.remov(s);
        nk.secomnd(arr);
        nk.binary(arr, 4);
        int arr1[] = { 2, 3, 100, 8, 9, 6, 3, 10 };
        nk.sorting(arr1);
    }
}
