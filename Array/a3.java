package Array;

public class a3 {
    public void sort(int arr[]) {
        int mid = 0;
        int low = 0;
        int high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;

            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[high];
                arr[high] = arr[mid];
                arr[mid] = temp;

                high--;

            }
        }
        for (int value : arr) {
            System.out.println(value);
        }
    }

}

class maqq {
    public static void main(String[] args) {
        a3 he = new a3();
        int arr[] = { 2, 0, 2, 1, 1, 0 };
        he.sort(arr);

    }
}