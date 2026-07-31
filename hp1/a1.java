package hp1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class a1 {
    public void binarysearch(int arr[], int target) {
        int i = 0;
        int l = arr.length - 1;
        boolean k = false;
        while (i <= l) {
            int mid = i + (l - i) / 2;
            if (arr[mid] == target) {
                k = true;
                System.out.println("we got the elemnt" + " " + arr[mid]);
                break;
            } else if (arr[mid] > target) {
                l = mid - 1;
            } else {
                i = mid + 1;
            }
        }
        if (!k) {
            System.out.println("elemnt not found");
        }
    }

    public int[] firstandlast(int arr[], int target) {
        int arr1[] = new int[2];
        int f = first(arr, target);
        int k = lastoccurance(arr, target);
        arr1[0] = f;
        arr1[1] = k;
        return arr1;

    }

    public int first(int arr[], int target) {
        int i = 0;
        int k = arr.length - 1;
        int first = -1;
        while (i <= k) {
            int mid = i + (k - i) / 2;
            if (arr[mid] == target) {

                first = mid;
                k = mid - 1;

            } else if (arr[mid] < target) {
                i = mid + 1;
            } else {
                k = mid - 1;
            }
        }
        return first;
    }

    public int lastoccurance(int arr[], int target) {
        int i = 0;
        int k = arr.length - 1;
        int last = -1;
        while (i <= k) {
            int mid = i + (k - i) / 2;
            if (arr[mid] == target) {
                last = mid;
                i = mid + 1;

            } else if (arr[mid] > target) {
                k = mid - 1;
            } else {
                i = mid + 1;
            }
        }
        return last;
    }

    public void sorted(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low) + (high - low) / 2;
            if (arr[mid] == target) {
                System.out.println("we found");
            } else if (arr[mid] >= arr[low]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;

                } else {
                    low = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;

                } else {
                    high = mid - 1;
                }
            }
        }
    }

    public void maibn(int x) {
        int low = 0;
        int high = x;
        int ans = -1;
        while (low <= high) {
            int mid = (low) + (high - low) / 2;
            long squares = (long) (mid) * mid;
            if (squares == x) {
                System.out.println("we found");
                break;
            } else if (squares < x) {
                low = mid + 1;
                ans = mid;

            } else {
                high = mid - 1;
            }
        }
        System.out.println(ans);
    }

    public void kthlargets(int arr[], int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            return a - b;
        });

        for (int i = 0; i < arr.length; i++) {
            if (pq.size() < k) {
                pq.add(arr[i]);
            } else {
                if (arr[i] > pq.peek()) {
                    pq.poll();
                    pq.add(arr[i]);

                }
            }
        }
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }

    public void kthsamlees(int arr[], int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            return b - a;
        });

        for (int i = 0; i < arr.length; i++) {
            if (pq.size() < k) {
                pq.add(arr[i]);
            } else {
                if (arr[i] < pq.peek()) {
                    pq.poll();
                    pq.add(arr[i]);

                }
            }
        }
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }

    public void kja(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            int h = map1.get(a);
            int j1 = map1.get(b);
            if (h != j1) {
                return h - j1;
            }
            return a - b;

        });
        for (int value : arr) {
            if (map1.containsKey(value)) {
                int h = map1.get(value);
                int og = h + 1;
                map1.put(value, og);
            } else {
                map1.put(value, 1);
            }
        }
        for (int value : map1.keySet()) {
            if (pq.size() < k) {
                pq.add(value);
            } else {
                int k1 = map1.get(value);
                if (k1 > map1.get(pq.peek())) {
                    pq.poll();
                    pq.add(value);

                }

            }

        }
        while (!pq.isEmpty()) {
            System.out.println("the value" + " " + pq.peek() + " " + map1.get(pq.peek()));
            pq.poll();
        }
    }

    public void kthsoterd(int arr[], int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            return a - b;
        });
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (pq.size() < k + 1) {
                pq.add(arr[i]);
            } else {

                list1.add(pq.poll());
                pq.add(arr[i]);

            }
        }
        while (!pq.isEmpty()) {
            list1.add(pq.poll());
        }
        System.out.println(list1);
    }

    public void kthsorted(int arr[], int arr1[], int arr2[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b, c) -> {
            return a - b - c;
        });
        for (int i = 0; i < arr.length; i++) {

        }

    }

}

class maineeeddS {
    public static void main(String[] args) {
        a1 jke = new a1();
        int arr[] = { 1, 3, 3, 3, 3, 5, 7, 7, 7, 7, 9, 11 };
        // jke.binarysearch(arr, 7);
        // jke.first(arr, 7);
        // jke.lastoccurance(arr, 7);
        // jke.firstandlast(arr, 7);

        // jke.maibn(8);
        // jke.kthlargets(arr1, 2);
        // jke.kthsamlees(arr1, 2);
        // int arr1[] = { 1, 1, 1, 2, 2, 3 };
        int arr1[] = { 6, 5, 3, 2, 8, 10, 9 };
        int k = 3;
        jke.kthsoterd(arr1, k);

    }
}