package Array;

public class a7 {
    public void maxzero(int arr[], int k) {
        int zeros = 0;
        int left = 0;
        int maxlen = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                zeros++;
            }
            while (zeros > k) {
                if (arr[left] == 0) {
                    zeros--;

                }
                left++;

            }
            maxlen = Math.max(maxlen, i - left + 1);

        }
        System.out.println(maxlen);

    }

}

class gttt {
    public static void main(String[] args) {
        a7 hk = new a7();
        int arr[] = { 1, 1, 0, 0, 1, 0, 1, 1, 1, 1, 0 };
        hk.maxzero(arr, 2);

    }
}