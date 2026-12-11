class StockSpanner {
    Stack<Integer> st;
    ArrayList<Integer> list;
    public StockSpanner() {
       st = new Stack<>();
       list = new ArrayList<>();

    }
    
    public int next(int price) {
          int idx = list.size();
        list.add(price);
        int ans = 0;

        while(!st.empty() && list.get(st.peek()) <= price){
            st.pop();
        }

        if(st.empty()) ans = idx + 1;
        else ans = idx - st.peek();

         st.push(idx);

         return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */