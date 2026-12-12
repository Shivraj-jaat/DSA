class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < nums.length; i++) {
            if(st.empty()){
                st.push(nums[i]);
            }
            else if(st.peek() > 0 && nums[i] < 0){
                 if (!st.empty() && Math.abs(st.peek()) < Math.abs(nums[i])) {

                    while (!st.empty() && st.peek() > 0 && st.peek() < Math.abs(nums[i])) {
                        st.pop();
                    }
                    if(st.empty() ||  st.peek() < 0){
                        st.push(nums[i]);
                    }
                    else if(st.peek() == Math.abs(nums[i])){
                        st.pop();
                    }
                }
                   else   if(!st.empty() && Math.abs(st.peek()) == Math.abs(nums[i])) st.pop();
                
                else{
                    continue;
                }
            }
            else{
                     st.push(nums[i]);
            }
        }

        int[] ans = new int[st.size()];
        int idx = st.size()-1;

       while(!st.empty()){
            ans[idx] = st.pop();
            idx--;
        }

        return ans;

    }
}