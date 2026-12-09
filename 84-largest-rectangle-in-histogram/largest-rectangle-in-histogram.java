class Solution {
    public int largestRectangleArea(int[] h) {
        int n = h.length;
        Stack<Integer> st = new Stack<>();
        int[] NSL = new int[n];
        int[] NSR = new int[n];

        for(int i=0; i<n; i++){
             while(!st.empty() && h[st.peek()] >= h[i]){
              st.pop();
            }
            if(st.empty()) NSL[i] = -1;
            else NSL[i] = st.peek();
            st.push(i);
        }
st.clear();
         for(int i=n-1; i>=0; i--){
             while(!st.empty() && h[st.peek()] >= h[i]){
              st.pop();
            }
            if(st.empty()) NSR[i] = n;
            else NSR[i] = st.peek();
            st.push(i);
        }
        int maxi = 0;
        for(int i=0; i<n; i++){
            int width = NSR[i] - NSL[i] -1;
            int area = h[i]*width;
            maxi = Math.max(maxi, area);
        }
     return maxi;
    }
}