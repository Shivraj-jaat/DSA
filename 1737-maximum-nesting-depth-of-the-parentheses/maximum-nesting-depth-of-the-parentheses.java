class Solution {
    public int maxDepth(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        int maxi = 0;
        int count = 0;

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);

            if(ch == '('){
                st.push(ch);
                count++;
                maxi = Math.max(maxi, count);
            }
            else if(ch == ')'){
                st.pop();
                count--;
            }
        } return maxi;
    }
}