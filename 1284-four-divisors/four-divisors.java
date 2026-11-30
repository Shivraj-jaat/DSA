class Solution {
    public int sumFourDivisors(int[] nums) {
        int n = nums.length;
         int sum = 0;
            int count = 0;
            int divisorSum = 0;

        for (int i = 0; i < n; i++) {
           sum = 0;
           count = 0;
            for (int j = 1; j <= nums[i]; j++) {
                if (nums[i] % j == 0) {
                    count++;
                    sum += j;
                }
                if(count > 4) break;
            }
            if (count == 4)
                divisorSum += sum;
        }
        return divisorSum;
    }
}