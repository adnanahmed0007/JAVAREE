package AW;

import java.util.HashMap;
import java.util.HashSet;

public class m5 {
    public void satringrece(char ch[]) {

        int i = 0;
        int j = ch.length - 1;
        while (i <= j) {
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
        for (char ch1 : ch) {
            System.out.println(ch1);

        }

    }

    public void plaondro(String str) {

        int i = 0;
        int j = str.length() - 1;
        while (i < j) {
            char ch = str.charAt(i);
            char ch1 = str.charAt(j);
            if (!Character.isLetterOrDigit(ch)) {
                i++;
                continue;

            }
            if (!Character.isLetterOrDigit(ch1)) {
                j--;
                continue;
            }
            ch = Character.toLowerCase(ch);
            ch1 = Character.toLowerCase(ch1);
            if (ch != ch1) {
                System.out.println(false);
                return;
            }
            i++;
            j--;

        }
        System.out.println(true);

    }

    public boolean valipalidrom(String str) {
        int i = 0;
        int j = str.length() - 1;
        while (i < j) {
            char ch = str.charAt(i);
            char ch1 = str.charAt(j);
            if (ch != ch1) {

                boolean k = chcek(str, i + 1, j) || chcek(str, i, j - 1);
                return k;

            }
            i++;
            j--;
        }
        return true;
    }

    public boolean chcek(String str, int i, int j) {

        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }

    public void longestpalindrome(String s) {
        int centre = 0;
        String k = "" + s.charAt(0);

        while (centre < s.length()) {
            int left = centre;
            int right = centre;
            int left1 = centre;
            int right1 = centre + 1;
            String s1 = "";
            while (left >= 0 && right < s.length()) {
                if (s.charAt(right) == s.charAt(left)) {

                    s1 = s.substring(left, right + 1);
                    if (s1.length() > k.length()) {
                        k = s1;
                    }

                    left--;
                    right++;

                }

                else {
                    break;
                }
            }
            while (left1 >= 0 && right1 < s.length()) {
                if (s.charAt(right1) == s.charAt(left1)) {

                    s1 = s.substring(left1, right1 + 1);
                    if (s1.length() > k.length()) {
                        k = s1;
                    }

                    left1--;
                    right1++;

                }

                else {
                    break;
                }
            }
            centre++;
        }
        System.out.println(k);

    }

    public int countSubstrings(String s) {
        int c = 0;
        int ct = 0;
        while (c < s.length()) {
            int left = c;
            int right = c;
            int left1 = c;
            int right1 = c + 1;
            while (left >= 0 && right < s.length()) {
                if (s.charAt(left) == s.charAt(right)) {
                    ct++;
                    left--;
                    right++;
                } else {
                    break;
                }
            }
            while (left1 >= 0 && right1 < s.length()) {
                if (s.charAt(left1) == s.charAt(right1)) {
                    ct++;
                    left1--;
                    right1++;
                } else {
                    break;
                }
            }
            c++;
        }
        return ct;
    }

    public void longestSubstring(String str) {
        HashSet<Character> set1 = new HashSet<>();
        int left = 0;
        int right = 0;
        int maxlen = 0;
        while (right < str.length()) {
            if (set1.contains(str.charAt(right))) {
                set1.remove(str.charAt(left));
                left++;
            } else {
                set1.add(str.charAt(right));
                maxlen = Math.max(maxlen, right - left + 1);
                right++;
            }
        }
    }
}

class maie1122ddaww {
    public static void main(String[] args) {
        m5 he1 = new m5();
        // char ch[] = { 'a', 'b', 'c' };
        // String str = "A man, a plan, a canal: Panama";

        // he.satringrece(ch);
        String str = "abacc";
        // he1.plaondro(str)
        // boolean k = he1.valipalidrom(str);
        // System.out.println(k);
        he1.longestpalindrome(str);
        String str1 = "abcabcbb";
        he1.longestSubstring(str1);

        System.out.println(he1.countSubstrings(str));
    }
}