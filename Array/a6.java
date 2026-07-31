package Array;

public class a6 {
    public int maxzero(int arr[]) {
        int max = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                count++;
                max = Math.max(count, max);

            } else if (arr[i] == 0) {

                count = 0;
            }
        }
        return max;
    }

}

class mainsee {
    public static void main(String[] args) {
        a6 hk = new a6();
        int arr[] = { 1, 1, 0, 0, 1, 0, 1, 1, 1, 1, 0 };
        hk.maxzero(arr);
    }
}