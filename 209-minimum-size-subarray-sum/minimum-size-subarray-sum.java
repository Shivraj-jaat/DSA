class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        int minLength = Integer.MAX_VALUE;
        int sum = 0;

        while(j < n){
            sum += nums[j];

             if(sum < target){
                j++;
             }
            else if(sum >= target){
                while(sum >= target){
                    minLength = Math.min(minLength, j-i+1);
                    sum -= nums[i];
                    i++;
                }

                // if(sum == target){
                //     minLength = Math.min(minLength, j-i+1);
                // }
                j++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}