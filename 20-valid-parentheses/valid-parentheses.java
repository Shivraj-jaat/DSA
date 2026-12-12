class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(st.empty() || (st.peek() == '(' && ch != ')') || (st.peek() == '{' && ch != '}') || (st.peek() == '[' && ch != ']')){
                st.push(ch);
            }
            else if((st.peek() == '(' && ch == ')') || (st.peek() == '{' && ch == '}') || (st.peek() == '[' && ch == ']') ){
                st.pop();
            }
        }
        if(st.size() == 0) return true;
        return false;
    }
}