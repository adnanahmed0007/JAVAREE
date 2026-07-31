package Array;

public class a5 {
    public void maxsubbary(int arr[], int k) {
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }
        int maxSum = sum;
        for (int i = k; i < arr.length; i++) {
            int s = sum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, s);
            sum = s;

        }
        System.out.println(maxSum);

    }

}

class mainwee {
    public static void main(String[] args) {
        a5 free = new a5();
        int arr[] = { 2, 1, 5, 1, 3, 2 };
        free.maxsubbary(arr, 3);

    }
}
