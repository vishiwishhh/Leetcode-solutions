import java.util.Stack;

class Solution {
    public String removeDuplicates(String S) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < S.length(); i++) {
            char ch = S.charAt(i);

            if (s.isEmpty()) {
                s.push(ch);
            } else {
                if (ch == s.peek()) {
                    s.pop();
                } else {
                    s.push(ch);
                }
            }
        }

        String ans = "";

        while (!s.isEmpty()) {
            ans = s.pop() + ans;
        }

        return ans;
    }
}