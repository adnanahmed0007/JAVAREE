package MIX;

public class max2 {
    public void resvrse(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        System.out.println(sb.toString());
    }

    public void palindrome(String str) {
        int i = 0;
        int j = str.length() - 1;
        boolean k = true;
        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                k = false;
                break;
            }
            i++;
            j--;

        }
        System.out.println(k);
    }

    public void anagram(String str, String str1) {
        if (str.length() != str1.length()) {
            System.out.println(false);
            return;
        }
        boolean k = true;
        int count[] = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            char ch1 = str1.charAt(i);
            count[ch - 'a']++;
            count[ch1 - 'a']--;

        }
        for (int i = 0; i < count.length; i++) {
            if (count[i] != 0) {
                k = false;
                break;

            }
        }
        System.out.println(k);
    }

}

class mainsee {
    public static void main(String[] args) {
        max2 jke = new max2();
        String st = "abad";
        jke.resvrse(st);
        jke.palindrome(st);
    }
}