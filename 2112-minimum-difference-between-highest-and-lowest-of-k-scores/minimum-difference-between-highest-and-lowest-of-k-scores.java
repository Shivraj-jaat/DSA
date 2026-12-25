class Solution {
    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        int mini = Integer.MAX_VALUE;
        Arrays.sort(nums);

        int i = 0;
        int j = 0;

        while(j < n){
            int diff = nums[j] - nums[i];

            if(j - i + 1 < k){
                j++;
            }
            else{
                mini = Math.min(mini, diff);
                i++;
                j++;
            }
        }
        return mini;
    }
}