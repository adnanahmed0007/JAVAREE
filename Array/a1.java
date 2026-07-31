package Array;

public class a1 {
    public void movezero(int arr[]) {
        int k = arr.length;
        int i = 0;
        int j = 0;
        while (j < k) {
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

}

class main133 {
    public static void main(String[] args) {
        a1 hye = new a1();
        int arr[] = { 0, 1, 0, 3, 12 };
        hye.movezero(arr);
    }
}