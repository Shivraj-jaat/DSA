class Solution {
    public int findLHS(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxi = 0;

        for(int i=0; i<n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        for(int key : map.keySet()){
            if(map.containsKey(key+1)){
                int ans = map.get(key) + map.get(key+1);
                maxi = Math.max(maxi, ans);
            }
        }
        return maxi;
    }
}