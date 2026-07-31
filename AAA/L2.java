
package AAA;

import java.util.Arrays;

class L2 {
    public void arravere(int arr[]) {
        int i = 0;
        int j = arr.length - 1;
        while (i <= j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int value : arr) {
            System.out.println(value);
        }
    }

    public void second(int arr[]) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value > first) {
                second = first;
                first = value;
            } else if (value > second && value < first) {
                second = value;
            }
        }
        System.out.println(first + " " + second);

    }

    public void moves(int arr[]) {
        int i = 0;
        int j = 0;
        while (i < arr.length) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
            i++;
        }
        for (int value : arr) {
            System.out.println(value);
        }
    }

    public void suss(int arr[], int target) {
        Arrays.sort(arr);
        int i = 0;
        int j = arr.length - 1;
        while (i <= j) {
            int sum = arr[i] + arr[j];
            if (sum == target) {
                System.out.println("we fpund" + " " + arr[i] + " " + arr[j]);
                return;
            } else if (sum > target) {
                j--;
            } else {
                i++;
            }
        }
    }

    public void revsre(String str) {
        int j = str.length() - 1;
        String str1 = "";
        while (j >= 0) {
            str1 = str1 + str.charAt(j);
            j--;

        }
        System.out.println(str1);
    }

    public void palindrom(String str1) {
        int i = 0;
        int j = str1.length() - 1;
        boolean k = true;
        while (i <= j) {
            char ch = str1.charAt(i);
            char ch1 = str1.charAt(j);
            if (ch != ch1) {
                k = false;
                System.out.println("no palindorm");
                break;
            } else {
                i++;
                j--;
            }
        }
        System.out.println(k);
    }

    public void binary(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (high + low) / 2;
            if (arr[mid] == target) {
                System.out.println("we found " + " ");
            } else if (arr[mid] > target) {
                high = mid - 1;
                ;

            } else {
                low = mid + 1;
            }
        }
    }

    public void miss(int arr[]) {
        int sum1 = 0;
        int n = arr.length + 1;

        int sum = (n * (n + 1)) / 2;
        for (int value : arr) {
            sum1 += value;
        }
        System.out.println(sum1 - sum);

    }

    public void anagram(String str, String str1) {
        int arr[] = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            char ch1 = str1.charAt(i);
            arr[ch - 'a']++;
            System.out.print((char) (arr[ch - 'a']));

            arr[ch1 - 'a']--;

        }
        for (int value : arr) {
            if (value != 0) {
                System.out.println("false");
                return;
            }
        }
        System.out.println(true);
    }

    public void dupli(int arr[]) {
        int i = 0;
        int j = 1;
        while (j < arr.length) {
            if (arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];

            }
            j++;
        }
        for (int k = 0; k <= i; k++) {
            System.out.println(arr[k]);
        }
    }

    public int fact(int ar) {
        if (ar == 1) {
            return 1;
        }
        return ar * fact(ar - 1);

    }

    public int fing(int ar) {
        if (ar == 1) {
            return 1;
        } else if (ar == 0) {
            return 0;
        }
        return fing(ar - 1) + fing(ar - 2);

    }

    public void splia(String arr) {
        String arr1[] = arr.split("\\s+");
        String k = "";
        for (int i = arr1.length - 1; i >= 0; i--) {
            k = k + arr1[i] + " ";
        }
        System.out.println(k);

    }

    public void sp(String arr) {
        int count[] = new int[26];
        for (int i = 0; i < arr.length(); i++) {
            count[arr.charAt(i) - 'a']++;
        }
        for (int i = 0; i < arr.length(); i++) {
            if (count[arr.charAt(i) - 'a'] == 1) {
                System.out.println("we found" + " " + ((char) (count[arr.charAt(i) - 'a'])));
                break;
            }
        }

    }

    public void kafanes(int arr[]) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int value : arr) {
            sum = sum + value;
            max = Math.max(max, sum);

            if (sum < 0) {
                sum = 0;
            }

        }
        System.out.println(max);
    }
}

class mainhe {
    public static void main(String[] args) {
        L2 gt = new L2();
        int arr[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        gt.kafanes(arr);
    }
}