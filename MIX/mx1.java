package MIX;

public class mx1 {
    public void maxsmall(int arr[]) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value > max) {
                max = value;
            }
            if (value < min) {
                min = value;
            }
        }
        System.out.println(max + " " + min);
    }

    public void reverse(int arr[]) {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int value : arr) {
            System.out.print(value);
            System.out.println();
        }
    }

    public void movezeros(int arr[]) {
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

    public void missing(int arr[]) {
        int n = arr.length + 1;
        int sum = (n * (n + 1)) / 2;
        System.out.println(sum);
        int sum1 = 0;
        for (int value : arr) {
            sum1 = sum1 + value;
        }
        int mis = sum - sum1;
        System.out.println("the missing number is" + mis);
    }

    public void rotate(int arr[], int k) {
        int arr1[] = new int[arr.length];
        int arr2[] = new int[k];
        for (int i = 0; i < k; i++) {
            arr2[i] = arr[i];

        }
        int s = 0;
        for (int i = k; i < arr.length; i++) {
            arr1[s] = arr[i];

            s++;
        }
        for (int i = s; i < arr.length; i++) {
            arr1[i] = arr2[i - s];

        }
        for (int value : arr1) {
            System.out.println(value);
        }

    }

    public void revrserotate(int arr[], int k) {
        k = k % arr.length;
        rotate1(arr, 0, k - 1);
        rotate1(arr, k, arr.length - 1);
        rotate1(arr, 0, arr.length - 1);
        for (int value : arr) {
            System.out.println(value);
        }

    }

    public void rotate1(int arr[], int i, int l) {
        while (i <= l) {
            int temp = arr[i];
            arr[i] = arr[l];
            arr[l] = temp;
            i++;
            l--;
        }
    }

    public void maxsub(int arr[]) {
        int maxsum = Integer.MIN_VALUE;
        int sum = 0;
        for (int value : arr) {
            sum = sum + value;
            if (value > sum) {
                sum = value;
            }
            maxsum = Math.max(maxsum, sum);
        }
    }
}

class maibsdse {
    public static void main(String[] args) {
        mx1 j = new mx1();
        int arr[] = { 1, 28, 9, 10, -9, 8, 6, 7 };
        int arr2[] = { 0, 0, 8, 9, 0, 9, 0, 8, 0 };
        int arr3[] = { 1, 2, 3, 5 };
        // j.maxsmall(arr);
        // j.reverse(arr);
        // j.movezeros(arr2);
        // j.missing(arr3);
        // j.rotate(arr, 5);
        j.revrserotate(arr, 3);
    }
}
