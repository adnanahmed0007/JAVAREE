package frr;

public class a1 {
    public void single(int arr[], int target) {
        int i = 0;
        int j = arr.length - 1;
        while (i <= j) {
            int sum = arr[i] + arr[j];
            if (sum == target) {
                System.out.println("we founf the pair " + arr[i] + " and " + arr[j]);
                break;
            } else if (sum > target) {
                j--;
            } else {
                i++;
            }
        }
    }

    public void find(int arr[]) {
        int i = 0;
        int j = 1;
        while (j < arr.length) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];

            }
            j++;
        }
        for (int k = 0; k <= i; k++) {
            System.out.println(arr[k]);
        }
    }

    public void sss(int arr[]) {
        int min = Integer.MAX_VALUE;
        int pro = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            } else {

                pro = Math.max(pro, arr[i] - min);
            }
        }
        System.out.println(pro + " " + min);
    }

    public void arra(int arr[]) {
        int i = 0;
        int j = 0;
        while (j < arr.length) {
            if (arr[j] != 0) {
                int temp = arr[i];

                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
            j++;
        }
        for (int k = 0; k < arr.length; k++) {
            System.out.println(arr[k]);
        }
    }

    public void missin(int arr[]) {
        int sum = 0;
        int n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        int sum1 = (n * (n + 1)) / 2;
        System.out.println(sum1 - sum);
    }

    public void maxmium(int arr[]) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            max = Math.max(max, sum);
            if (sum < 0) {
                sum = 0;
            }

        }
        System.out.println(max);
    }

    public void maaa(int arr[], int m, int arr1[], int n) {
        int i = m - 1;
        int j = n - 1;

        int k = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (arr[i] < arr1[j]) {
                arr[k] = arr[i];

                k--;
                i--;

            } else {
                arr[k] = arr1[j];

                k--;
                j--;

            }
        }
        while (i >= 0) {
            arr[k] = arr[i];
            i--;
            k--;
        }
        while (j >= 0) {
            arr[k] = arr1[j];
            j--;
            k--;
        }
        for (int i1 = 0; i1 < arr.length; i1++) {
            System.out.println(arr[i1]);

        }
    }
}

class kjjee {
    public static void main(String[] args) {
        a1 gt = new a1();
        int arr1[] = { 1, 2, 3 };
        int ar2[] = { 1, 3, 4, 5, 6 };
        gt.maaa(arr1, arr1.length, ar2, ar2.length);
    }
}
