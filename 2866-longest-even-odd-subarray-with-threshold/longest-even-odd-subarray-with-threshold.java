class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int n = nums.length;
        int count = 0;
      

        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                for (int j = i; j < n; j++) {
                     if (nums[j] > threshold) {
                        break;
                    }

                    if (j > i && nums[j] % 2 == nums[j - 1] % 2) {
                        break;
                    }
                   
                    count =Math.max(count, j-i+1);
                
                }
                
            }
        }
        return count;
    }
}