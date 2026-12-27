class Solution {
    public int findLHS(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        Arrays.sort(nums);
        int count = 0;

        while(j < n){
            int diff = nums[j] - nums[i];

            if(diff <= 1){
                if(diff == 1) count = Math.max(count, j-i+1);
                j++;
            }
            else{
                i++;
            }
        }
        return count;
    }
}