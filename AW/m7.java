package AW;

import java.util.*;

import heap.b1;

class m7 {
    public void non(String s) {
        HashSet<Character> set1 = new HashSet<>();
        int max = 0;
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            while (set1.contains(ch)) {
                set1.remove(s.charAt(j));
                j++;
            }
            set1.add(ch);
            max = Math.max(max, set1.size());

        }
        System.out.println(max);

    }

    public void largestandsecond(int arr[]) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > first) {

                second = first;
                first = arr[i];
            }
            if (arr[i] > second && arr[i] < first) {
                second = arr[i];
            }

        }
        System.out.println(first + " " + second);
    }

    public void reverse(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public void palindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        boolean k = true;
        while (i <= j) {
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                k = false;
                break;
            }
            i++;
            j--;
        }
        System.out.println(k);
    }

    public void appeartwice(int arr[]) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        for (int value : arr) {
            if (map1.containsKey(value)) {
                int h = map1.get(value);
                int og = h + 1;
                map1.put(value, og);
            } else {
                map1.put(value, 1);
            }
        }
        for (Map.Entry<Integer, Integer> key : map1.entrySet()) {
            if (key.getValue() >= 2) {
                System.out.println(key);
            }

        }
    }

    public void movezero(int arr[]) {
        int i = 0;
        int j = 0;
        while (i < arr.length) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j++;

            } else {
                i++;

            }

        }
        for (int value : arr) {
            System.out.println(value);
        }
    }

    public void maximumsub(int arr[]) {
        int maxsum = arr[0];
        int cuurentsum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            cuurentsum = Math.max(arr[i], cuurentsum + arr[i]);
            maxsum = Math.max(maxsum, cuurentsum);

        }
        System.out.println(maxsum);
    }

    public void reverse1(int arr[], int k) {
        k = k % arr.length;
        revrsearr(arr, 0, arr.length - 1);
        revrsearr(arr, 0, k - 1);
        revrsearr(arr, k, arr.length - 1);
        for (int value : arr) {
            System.out.println(value);
        }

    }

    public int[] revrsearr(int arr[], int start, int end) {
        int i = start;
        int j = end;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return arr;

    }

    public void inter(int arr1[], int arr2[]) {
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for (int value : arr1) {
            set1.add(value);
        }
        for (int value : arr2) {
            set2.add(value);
        }

        for (int value : set1) {
            if (set2.contains(value)) {
                System.out.println(value);
            }
        }

    }

    public void anagram(String s1, String s2) {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        if (s1.length() != s2.length()) {
            System.out.println(false);
            return;

        }
        int count[] = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            count[ch - 'a']++;
        }
        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            count[ch - 'a']--;
        }
        for (int value : count) {
            if (value != 0) {
                System.out.println(false);
                return;

            }
        }
        System.out.println(true);
        return;
    }

    public void nonw(String s) {
        int count[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            count[ch - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int k = count[ch - 'a'];
            if (k == 1) {
                System.out.println("Character = " + ch + ", Index = " + i);
                return;
            }

        }
        System.out.println("No unique character found");
        return;

    }

    public void print(String s) {
        int count[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            count[ch - 'a']++;
        }
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0) {
                char ch = (char) (i + 'a');
                System.out.println(count[i] + " " + ch);
            }
        }

    }

    public void intersce(int arr[], int arr2[]) {
        int i = arr.length - 1;
        int j = 0;

        while (i >= 0) {

            if (arr[i] > arr2[j]) {
                int temp = arr[i];
                arr[i] = arr2[j];
                arr2[j] = temp;

            }
            i--;
            j++;
        }
        Arrays.sort(arr);
        Arrays.sort(arr2);
        for (int value : arr) {
            System.out.print(value);
        }

        for (int value : arr2) {
            System.out.print(value);
        }
    }

    public void coomon(String A[]) {
        Arrays.sort(A);
        String first = A[0];
        String last = A[A.length - 1];
        int i = 0;
        int j = 0;
        ArrayList<Character> list1 = new ArrayList<>();
        while (i < first.length() && j < last.length()) {
            char ch = first.charAt(i);
            char ch1 = last.charAt(j);
            if (ch == ch1) {
                list1.add(ch);

            } else {
                break;
            }
            i++;
            j++;
        }
        if (list1.isEmpty()) {
            System.out.println("No Common Prefix");
        } else {
            System.out.println(list1);
        }
        for (char ch : list1) {
            System.out.println(ch);
        }
    }

    public void check(String s) {
        int count[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            count[ch - 'a']++;
        }
        boolean k = true;
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 1) {
                k = false;
                System.out.println(k);
                return;
            }
        }
        System.out.println(k);

    }

    public void sum(int arr[], int sum) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int csum = 0;
        boolean k = false;
        for (int i = 0; i < arr.length; i++) {
            csum += arr[i];
            if (map1.containsKey(csum - sum)) {
                k = true;
                int h = map1.get(csum - sum) + 1;
                System.out.println("starting is " + " " + h + " " + "the end is " + " " + i);

            }
            map1.put(csum, i);

        }
        if (!k) {
            System.out.println("we can not found the sum " + " " + sum);
        }

    }

    public void twosum(int arr[], int k) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        boolean s = false;
        for (int i = 0; i < arr.length; i++) {
            int c = k - arr[i];
            if (map1.containsKey(c)) {
                s = true;
                int h = map1.get(c);
                System.out.println("we got" + " " + h + " " + i);

            }
            map1.put(arr[i], i);
        }
        if (!s) {
            System.out.println("we can found the pair");
        }
    }

    public List<List<String>> anagram(String s[]) {
        HashMap<String, ArrayList<String>> map1 = new HashMap<>();
        for (int i = 0; i < s.length; i++) {
            String s1 = s[i];
            char ch[] = s1.toCharArray();
            Arrays.sort(ch);
            String s2 = new String(ch);
            if (map1.containsKey(s2)) {
                map1.get(s2).add(s1);

            } else {
                ArrayList<String> list1 = new ArrayList<>();
                list1.add(s1);
                map1.put(s2, list1);

            }

        }
        return new ArrayList<>(map1.values());
    }

    public void longest(String s) {
        HashSet<Character> set1 = new HashSet<>();
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);
            while (set1.contains(ch)) {
                set1.remove(s.charAt(j));
                j++;
            }
            set1.add(ch);
            int len = i - j + 1;
            k = Math.max(len, k);
            i++;

        }
        System.out.println(k);
    }

    public void differ(int arr[], int k) {
        HashSet<Integer> set1 = new HashSet<>();
        for (int value : arr) {
            set1.add(value);
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int h = arr[i] + k;
            if (set1.contains(h)) {
                count++;
                System.out.println("we got the pair" + " " + h + " " + arr[i]);
            }
        }
        System.out.println(count);
    }

    public void fre(int arr[]) {
        HashMap<Integer, Integer> map1 = new HashMap<>();
        int max = Integer.MIN_VALUE;
        int val = 0;
        for (int i = 0; i < arr.length; i++) {
            if (map1.containsKey(arr[i])) {
                int h = map1.get(arr[i]);
                int og = h + 1;
                map1.put(arr[i], og);
            } else {
                map1.put(arr[i], 1);
            }
        }

        for (int i = 0; i < arr.length; i++) {
            int h = map1.get(arr[i]);

            if (h > max) {
                max = h;
                val = arr[i];
            }
        }

        System.out.println(val + " " + max);
    }
}

class Node1 {
    private int length = 0;
    private Node head;
    private Node tail;

    class Node {
        Node next;
        int value;

        Node(int value) {
            this.value = value;
        }
    }

    public void add(int value) {
        Node newnode = new Node(value);
        if (head == null) {
            head = newnode;
            tail = newnode;
            length++;
        } else {
            tail.next = newnode;
            tail = newnode;
            length++;
        }
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void revrse() {
        Node temp = null;
        Node temp1 = head;
        while (temp1 != null) {
            Node next1 = temp1.next;
            temp1.next = temp;
            temp = temp1;
            temp1 = next1;
        }
        Node temp2 = temp;
        while (temp2 != null) {
            System.out.println(temp2.value);
            temp2 = temp2.next;
        }

    }

    public void detect() {
        Node slow = head;
        Node fast = head;
        boolean k = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                k = true;
                System.out.println("loop detected");
                break;

            }
        }
        if (!k) {
            System.out.println("no lopp dtetecd" + " ");
            return;
        }
    }

    public void middle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(slow.value);
    }

    public Node merge(Node head, Node head1) {
        Node dummy = new Node(0);
        Node curren = dummy;
        Node first = head;
        Node second = head1;
        while (first != null && second != null) {
            if (first.value < second.value) {
                curren.next = first;

                first = first.next;
            } else {
                curren.next = second;
                second = second.next;
            }
            curren = curren.next;
        }
        if (first != null) {
            curren.next = first;
        }
        if (second != null) {
            curren.next = second;
        }
        return curren.next;
    }

    public void remove(int k) {
        Node fast = head;
        Node slow = head;
        for (int i = 0; i < k; i++) {
            fast = fast.next;
        }
        if (fast == null) {
            head = head.next;
            return;
        }
        while (fast != null && fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

}

class stack {
    public void removebalanced(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '{' || ch == '[' || ch == '(') {
                st.push(ch);

            } else if (ch == '}' || ch == ']' || ch == ')') {
                if (st.isEmpty()) {
                    System.out.println(false);
                    return;
                }
                char ch1 = st.pop();
                if ((ch1 == '(' && ch != ')') || (ch1 == '{' && ch != '}') || (ch1 == '[' && ch != ']')) {
                    System.out.println(false);
                    return;
                }
            }
        }
        if (st.isEmpty()) {
            System.out.println("balacned");
        } else {
            System.out.println("not balanced");
        }
    }

    public void add(int arr[]) {
        Queue<Integer> q1 = new ArrayDeque<>();
        Queue<Integer> q2 = new ArrayDeque<>();
        for (int value : arr) {
            q2.add(value);
            while (!q1.isEmpty()) {
                q2.add(q1.remove());
            }
            Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;

        }
    }

    public void largest(int arr[]) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int j = arr.length - 1; j >= 0; j--) {
            while (!st.isEmpty() && st.peek() <= arr[j]) {
                st.pop();
            }
            if (st.isEmpty()) {
                list1.add(-1);
            } else {
                list1.add(st.peek());
            }
            st.add(arr[j]);
        }
    }

    public void POst(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                continue;
            }

            if (Character.isDigit(ch)) {
                st.push(ch);
            } else {
                char ch1 = st.pop();
                char ch2 = st.pop();
                int first = ch2 - '0';
                int second = ch1 - '0';
                int result = 0;
                switch (ch) {
                    case '+':
                        result = first + second;

                        break;
                    case '-':
                        result = first - second;
                        break;
                    case '*':
                        result = first * second;
                        break;
                    case '/':
                        result = first / second;
                        break;

                    default:
                        break;
                }

                st.push((char) (result + '0'));

            }
        }
        System.out.println(st.peek());

    }
}

class binarys {
    public void binary(int arr[], int target) {
        int i = 0;
        int j = arr.length - 1;
        boolean k = false;
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] < target) {
                i = mid + 1;

            } else if (arr[mid] > target) {
                j = mid - 1;
            } else {
                k = true;
                System.out.println("we got the element" + " " + mid);
                break;
            }
        }
        System.out.println(k);
        return;
    }

    public void binaryfirst(int arr[], int target) {
        int i = 0;
        int j = arr.length - 1;
        int index = -1;
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] < target) {
                i = mid + 1;

            } else if (arr[mid] > target) {
                j = mid - 1;
            } else {
                index = mid;
                j = mid - 1;

            }
        }
        System.out.println(index);

    }

    public void binarylast(int arr[], int target) {
        int i = 0;
        int j = arr.length - 1;
        int index = -1;
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] < target) {
                i = mid + 1;

            } else if (arr[mid] > target) {
                j = mid - 1;
            } else {
                index = mid;
                i = mid + 1;

            }
        }
        System.out.println(index);

    }

    public void findrotate(int arr[], int target) {
        int first = 0;
        int last = arr.length - 1;
        while (first <= last) {
            int mid = (first + last) / 2;
            if (arr[mid] == target) {
                System.out.println("we found" + " " + mid);
                return;

            } else if (arr[first] < arr[mid]) {
                if (target >= arr[first] && target < arr[mid]) {
                    last = mid - 1;
                } else {
                    first = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[last]) {
                    first = mid + 1;
                } else {
                    last = mid - 1;
                }
            }
        }
        System.out.println(-1);

    }

    public void zero(int arr[]) {
        int low = 0;
        int mid = 0;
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
        for (int val : arr) {
            System.out.println(val);
        }
    }
}
class TRee{
    class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }
    public Node inser(Node root,int value)
    {
         if(root==null)
         {
            return new Node(value);

         }
         else if(root.value<value)
         {
            root.right=inser(root.right, value);
         }
         else{
            root.left=inser(root.left, value);
         }
         return root;
    }
    public int maximumheight(Node q)
    {
        if(q==null)
        {

            return 0;
        } 
        int k=1+maximumheight(q.left);
        int k1=1+maximumheight(q.right);
        return Math.max(k, k1);
    }
    public int chcekbalnex(Node q)
    {
        if(q==null)
        {
            return 0;
        }
        int s1=chcekbalnex(q.left);
        int s2=chcekbalnex(q.right);
        int h=Math.abs(s2-s1);
        if(h>1)
        {
            return -1;
        }
        return 1+Math.max(s2, s1);
    }
    
}

class mainwwW {
    public static void main(String[] args) {
        
    }
}