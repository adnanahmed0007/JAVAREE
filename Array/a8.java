package Array;

public class a8 {
    public void max(int arr[], int k) {
        if (k <= 1) {
            System.err.println("not valid");
            return;
        }
        int left = 0;

        int product = 1;
        int count = 0;
        for (int right = 0; right < arr.length; right++) {

            product = product * arr[right];
            if (product >= k) {
                while (product >= k) {
                    product = product / arr[left];
                    left++;
                }
            }

            count += right - left + 1;

        }
        System.out.println(count);
    }

}

class gt {
    public static void main(String[] args) {
        a8 hk = new a8();
        int arr[] = { 10, 5, 2, 6 };
        hk.max(arr, 100);

    }
}