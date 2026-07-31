package Array;

import java.util.HashMap;

class a10 {
    public void maia(String s) {
        int maxlen = Integer.MIN_VALUE;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                for (int j = i + 1; j < s.length(); j++) {
                    if (s.charAt(j) == 'd') {
                        int len = j - i + 1;
                        maxlen = Math.max(maxlen, len);
                        break;
                    }

                }
            }

        }
        System.out.println(maxlen);
    }
}

class maube {
    public static void main(String[] args) {
        a10 gt = new a10();
        String s = "abcdabceffd";
        gt.maia(s);
    }
}