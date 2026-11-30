class Solution {
    public int reverse(int n){
        int rev = 0;
        while(n > 0){
            int ld = n % 10;
            n = n / 10;
            rev = rev*10 + ld;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            set.add(nums[i]);
        }

        for(int i=0; i<n; i++){
            int rev = reverse(nums[i]);

            if(!set.contains(rev)) return nums[i];
        }
        return -1;
    }
}