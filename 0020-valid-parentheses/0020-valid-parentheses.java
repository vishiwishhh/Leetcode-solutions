import java.util.Stack;

class Solution {
    public boolean isValid(String S) {

        Stack<Character> s = new Stack<>();

        for (int i = 0; i < S.length(); i++) {
            char ch = S.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            }
            else {
                if (s.isEmpty()) {
                    return false;
                }

                char top = s.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return s.isEmpty();
    }
}