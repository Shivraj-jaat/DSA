class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
            String ch = tokens[i];
            if(ch.equals("+") || ch.equals("-") || ch.equals("/") || ch.equals("*")){
                int a = st.pop();
                int b = st.pop();
                
                if(ch.equals("+")){
                    st.push(a+b);
                }
                else if(ch.equals("-")){
                    st.push(b-a);
                }
                else if(ch.equals("*")){
                    st.push(a*b);                    
                }
                else{
                    int div = 1;
                   
                        div = b/a;
                    
                    st.push(div);
                }
            }
            else{
                st.push(Integer.parseInt(ch));
            }
        }
        return st.peek();
    }
}