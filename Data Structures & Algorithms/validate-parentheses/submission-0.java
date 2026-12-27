class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        int n = s.length();
        int i = 0;

        while (i < n) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                if (st.isEmpty()) return false;

                if (ch == ')') {
                    if (st.pop() != '(') return false;
                } else if (ch == '}') {
                    if (st.pop() != '{') return false;
                } else if (ch == ']') {
                    if (st.pop() != '[') return false;
                }
            }
            i++;
        }

        return st.isEmpty();
    }
}