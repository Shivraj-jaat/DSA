class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        Deque<Integer> dq = new LinkedList<>();
        int i = 0;
        int j = 0;

        while(j < n){
            while(!dq.isEmpty() && dq.peekLast() < nums[j]){
                dq.removeLast();
            }
            dq.offerLast(nums[j]);
            if(j-i+1  < k){
                j++;
            }
            else if(j-i+1 == k){
                ans[i] = dq.peekFirst();
                if(dq.peekFirst() == nums[i]){
                    dq.removeFirst();
                }
                i++;
                j++;
            }
        }
        return ans;
    }
}