package kj;

import java.util.HashSet;

public class k2 {
    public void Reorat(String s) {
        HashSet<Character> set1 = new HashSet<>();
        boolean k = false;
        char ch[] = s.toCharArray();
        for (char ch1 : ch) {
            if (set1.contains(ch1)) {
                k = true;
                System.out.println("we gpt the first repating charcter" + "" + ch1);
                break;

            } else {
                set1.add(ch1);
            }
        }
        if (!k) {
            System.out.println("we dont have reaptig charcter");
        }

    }

}

class maibdee {
    public static void main(String[] args) {
        k2 hke = new k2();
        String s = "swiss";
        hke.Reorat(s);
    }
}
