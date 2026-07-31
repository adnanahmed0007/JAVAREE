package Array;

public class a2 {
    public void twosum(int arr[], int target) {
        int i = 0;
        int j = arr.length - 1;
        boolean k = false;
        while (i < j) {
            int sum = arr[i] + arr[j];
            if (sum > target) {
                j--;
            } else if (sum < target) {
                i++;
            } else {
                k = true;
                System.out.println("we found it" + " " + i + " " + j);
                break;
            }
        }
        if (!k) {
            System.out.println("not found");
        }

    }

}

class main933 {
    public static void main(String[] args) {
        a2 kee = new a2();
        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
        kee.twosum(arr, 11);
    }
}