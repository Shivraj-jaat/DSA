class Solution {
    public int minimumAverageDifference(int[] nums) {
        // 0 2  7   10 19 24 27
        // 27 25  20 17  8  3 0

        int n = nums.length;
        long[] prefix = new long[n + 1];
        long[] suffix = new long[n + 1];

        prefix[0] = 0;
        suffix[n] = 0;

        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + nums[i-1];
        }

        for (int i = n-1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        long min = Long.MAX_VALUE;
        int idx = 0;

        for (int i = 1; i <= n; i++) {
            long right = i == n ? 0 : suffix[i] / (n - i);

            long val = Math.abs(prefix[i] / (i) - right);

            if (min > val) {
                min = val;
                idx = i;
            }
        }
            // if(idx == 0) return idx;
        return idx - 1;
    }
}