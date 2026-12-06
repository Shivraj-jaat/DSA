class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        int top = -1;

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

             if(!st.empty() && st.peek() == ch){
                st.pop();
             }
             else{
                st.push(ch);
                top = 0;
             }
        }
        StringBuilder sb = new StringBuilder();

        while(!st.empty()){
            sb.append(st.pop());
        }
    return sb.reverse().toString();
    }
}