package Stack;

import java.util.ArrayList;
import java.util.Stack;

public class s2 {
    public void nextgreater(int arr[]) {
        ArrayList<Integer> list1 = new ArrayList<>();
        Stack<Integer> st1 = new Stack<>();
        st1.push(arr[arr.length - 1]);
        for (int i = arr.length - 2; i >= 0; i--) {
            int k = st1.peek();
            if (arr[i] > k) {
                st1.pop();
                st1.push(arr[i]);
            } else {
                st1.push(arr[i]);
            }
        }
        System.out.println(st1);
    }

}

class mainee {
    public static void main(String[] args) {
        s2 njs = new s2();
        int arr[] = { 4, 5, 2, 25 };
        njs.nextgreater(arr);
    }
}