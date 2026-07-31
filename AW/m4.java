package AW;

import java.util.HashMap;

public class m4 {
    public void maxiumsum(int arr[]) {
        int sum = 0;
        int maxiumsum = arr[0];
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            maxiumsum = Math.max(maxiumsum, sum);
            if (sum < 0) {
                sum = 0;
            }
        }
        System.out.println(maxiumsum);

    }

    public void mmaxprid(int arr[]) {
        int maxpro = arr[0];
        int minpr = arr[0];
        int global = arr[0];
        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < 0) {
                int temp = maxpro;
                maxpro = minpr;
                minpr = temp;
                maxpro = Math.max(arr[i], arr[i] * maxpro);
                minpr = Math.min(arr[i], arr[i] * minpr);
            } else {

                maxpro = Math.max(arr[i], maxpro * arr[i]);
                minpr = Math.min(arr[i], minpr * arr[i]);
            }

            global = Math.max(maxpro, global);
        }

    }

    public void miiumsum(int arr[]) {
        int min = arr[0];
        int sum = 0;
        int totalsum = 0;
        int max = arr[0];
        int sum1 = 0;
        for (int value : arr) {
            sum += value;
            sum1 += value;
            totalsum = totalsum + value;
            min = Math.min(min, sum);
            max = Math.max(max, sum1);
            if (sum > 0) {
                sum = 0;
            }
            if (sum1 < 0) {
                sum1 = 0;
            }
        }
        if (max < 0) {
            System.out.println(max);
        } else {
            System.out.println(Math.max(max, totalsum - min));
        }

    }

    public void absoule(int arr[]) {
        int max = arr[0];
        int min = arr[0];
        int sum = 0;
        int sum1 = 0;
        for (int value : arr) {
            sum += value;
            sum1 += value;
            max = Math.max(max, sum);
            min = Math.min(min, sum1);
            if (sum < 0) {
                sum = 0;
            }
            if (sum1 > 0) {
                sum1 = 0;
            }

        }
        System.out.println(Math.max(Math.abs(max), Math.abs(min)) + " " + max);
    }

    public void mainsum(int arr[])

    {
        int tsum = 0;
        int rsum = 0;
        int lsum = 0;
        for (int value : arr) {
            tsum += value;
        }
        for (int i = 0; i < arr.length; i++) {
            rsum = tsum - lsum - arr[i];
            if (rsum == lsum) {
                System.out.println("we got" + " " + rsum + " " + lsum + " " + arr[i]);
                break;
            }
            lsum += arr[i];

        }
    }

    public void productitself(int arr[]) {
        int product[] = new int[arr.length];
        product[0] = 1;
        for (int i = 1; i < arr.length; i++) {
            product[i] = product[i - 1] * arr[i - 1];
        }
        int right = 1;
        for (int i = arr.length - 1; i >= 0; i--) {
            product[i] = product[i] * right;
            right = right * arr[i];
        }
        for (int value : product) {
            System.out.println(value);
        }

    }

    public void subaeearsum(int arr[], int k) {
        int prefix = 0;
        HashMap<Integer, Integer> map1 = new HashMap<>();
        map1.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            prefix += arr[i];
            int rem = prefix % k;
            if (rem < 0) {
                rem += k;
            }
            if (map1.containsKey(rem)) {
                int h = map1.get(rem);
                int len = i - h;
                if (len >= 2) {
                    System.out.println(true);
                    return;
                }

            } else {
                map1.put(rem, i);
            }
        }
        System.out.println(false);
        return;
    }

    public void count(int arr[], int k) {
        int count = 0;
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int prefix = 0;

        for (int value : arr) {
            prefix += value;
            int rem = prefix % k;
            if (map1.containsKey(rem)) {
                int h = map1.get(rem);
                count += h;
                int og = h + 1;
                map1.put(rem, og);
            } else {
                map1.put(rem, 1);
            }
        }
        System.out.println(count);
    }

}

class maijknneeensnn {
    public static void main(String[] args) {
        m4 gte = new m4();
        int arr[] = { -9, -3, -4, -1, -5, -4 };
        int arr1[] = { 2, 3, -2 };
        int arr2[] = { 1, 2, 3, 4 };
        int arr3[] = { 23, 2, 4, 6, 7 };
        // int arr2[] = { 1, 7, 3, 6, 5, 6 };
        // // gte.maxiumsum(arr);
        // // gte.mmaxprid(arr1);
        // // gte.miiumsum(arr);
        // // gte.absoule(arr1);
        // gte.mainsum(arr2);
        // gte.productitself(arr2);
        // gte.subaeearsum(arr3, 6);
        gte.count(arr3, 6);

    }

}
