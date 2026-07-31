package AW;

import java.util.*;

class m1 {
    public void sum1(int arr[], int target) {
        int j = arr.length - 1;
        int i = 0;

        while (i < j) {
            int sum = arr[i] + arr[j];
            if (sum > target) {
                j--;
            } else if (sum < target) {
                i++;
            } else {
                System.out.println("we got " + " " + i + " " + j);
                return;
            }

        }
    }

    public void sum3(int arr[], int target) {
        Arrays.sort(arr);
        ArrayList<ArrayList<Integer>> list1 = new ArrayList<>();

        for (int i = 0; i < arr.length - 2; i++) {
            if (i > 0) {
                if (arr[i] == arr[i - 1]) {
                    continue;
                }
            }
            int sum = 0;
            int j = i + 1;
            int k = arr.length - 1;

            while (j < k) {
                sum = arr[i] + arr[k] + arr[j];
                if (sum > target) {
                    k--;
                } else if (sum < target) {
                    j++;

                } else if ((sum == target)) {
                    ArrayList<Integer> list2 = new ArrayList<>();
                    list2.add(arr[i]);
                    list2.add(arr[j]);
                    list2.add(arr[k]);

                    list1.add(list2);

                    j++;
                    k--;

                    while ((j < k) && (arr[j] == arr[j - 1])) {
                        j++;
                    }
                    while ((j < k) && (arr[k] == arr[k + 1])) {
                        k++;
                    }
                }
            }

        }
        System.out.println(list1);

    }

    public void dutchflag(int arr[]) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 2) {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high = high - 1;
            } else if (arr[mid] == 0) {
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                low++;
                mid++;
            } else {
                mid = mid + 1;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }

    public void movesZer(int arr[]) {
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

    public void maximum(int arr[]) {
        int i = 0;
        int j = arr.length - 1;
        int min1 = 0;
        while (i < j) {
            int area = Math.min(arr[i], arr[j]) * (j - i);
            min1 = Math.max(area, min1);
            if (arr[i] > arr[j]) {
                j--;
            } else {
                i++;
            }
        }
        System.out.println(min1);
    }

    public void traping(int arr[]) {

        if (arr == null || arr.length == 0) {
            return;
        }
        int left = 0;
        int right = arr.length - 1;
        ;

        int leftmax = arr[0];
        int rightmax = arr[arr.length - 1];
        int water = 0;
        while (left < right) {
            leftmax = Math.max(leftmax, arr[left]);
            rightmax = Math.max(rightmax, arr[right]);
            if (leftmax < rightmax) {
                water = water + leftmax - arr[left];
                left++;
            } else {
                water = water + rightmax - arr[right];
                right--;

            }

        }
    }
}

class mainde {
    public static void main(String[] args) {
        m1 knke = new m1();
        int arr1[] = { 2, 7, 11, 15 };
        int nums[] = { -1, 0, 1, 2, -1, -4 };
        int arrr3[] = { 0, 0, 2, 1, 1, 2 };
        int arrr4[] = { 1, 2, 0, 2, 0, 0, 3, 12 };
        int height[] = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        // knke.sum1(arr1, 18);
        // knke.sum3(nums, 0);
        // knke.dutchflag(arrr3);
        // knke.movesZer(arrr4);
        knke.maximum(height);
    }
}