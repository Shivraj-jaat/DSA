class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.empty()) {
                st.push(ch);
            }else if((Character.isLowerCase(ch) &&  Character.isUpperCase(st.peek()) || Character.isLowerCase(st.peek()) &&  Character.isUpperCase(ch)) && Character.toLowerCase(ch) == Character.toLowerCase(st.peek())) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();

        while (!st.empty()) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}