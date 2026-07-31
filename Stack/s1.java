package Stack;

import java.util.Stack;

public class s1 {
    public boolean valid(String s) {

        Stack<Character> st1 = new Stack<>();
        char ch[] = s.toCharArray();
        for (char ch1 : ch) {
            if (ch1 == '{' || ch1 == '[' || ch1 == '(') {
                st1.push(ch1);
            } else if (ch1 == '}' || ch1 == ']' || ch1 == ')') {
                if (st1.isEmpty()) {

                    return false;
                }
                char ch2 = st1.pop();
                if ((ch1 == '}' && ch2 != '{') || (ch1 == ']' && ch2 != '[') || (ch1 == ')' && ch2 != '(')) {

                    return false;

                }
            }
        }
        if (!st1.isEmpty()) {
            return false;
        }
        return true;
    }

}

class maibsee {
    public static void main(String[] args) {
        s1 khs = new s1();
        String s = "{()}";
        boolean k = khs.valid(s);
        System.out.println(k);
    }
}