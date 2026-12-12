class Solution {
    public int[] numberOfPairs(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[2];

        for(int i=0; i<n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        int pair = 0;

        for(int key : map.keySet()){
            if(map.get(key) > 1){
               pair += map.get(key)/2;
            //   map.put(key, map.getOrDefault(key, 0)-pair);
            }
            // if(map.get(key) == 0){
            //     map.remove(key);
            // }
        }
        ans[0] = pair;
        ans[1] = n - pair*2;

        return ans;
    }
}