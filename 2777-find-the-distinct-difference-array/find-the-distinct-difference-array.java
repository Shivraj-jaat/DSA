class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int n = nums.length;
        HashSet<Integer> prefix = new HashSet<>();
        HashSet<Integer> suffix = new HashSet<>();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            prefix.clear();
            suffix.clear();
            for (int a = 0; a <= i; a++) {
                prefix.add(nums[a]);
            }
            for (int b = i+1; b < n; b++) {
                suffix.add(nums[b]);
            }
            arr[i] = prefix.size() - suffix.size();
        }
        return arr;
    }
}