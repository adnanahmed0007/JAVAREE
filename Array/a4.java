package Array;

public class a4 {
    public void maxiumwater(int arr[]) {
        int i = 0;
        int j = arr.length - 1;
        int max = Integer.MIN_VALUE;
        while (i < j) {
            max = Math.max(max, Math.min(arr[i], arr[j]) * (j - i));
            if (arr[i] < arr[j]) {
                i++;
            } else if (arr[i] > arr[j]) {
                j--;
            } else {
                i++;
                j--;
            }
        }
        System.out.println(max);
    }

}

class maine33 {
    public static void main(String[] args) {
        a4 heew = new a4();
        int arr[] = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        heew.maxiumwater(arr);

    }
}
