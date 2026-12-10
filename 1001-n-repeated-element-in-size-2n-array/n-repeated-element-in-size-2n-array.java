class Solution {
    public int repeatedNTimes(int[] nums) {
        int n = nums.length/2;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n*2; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        for(int it : map.keySet()){
            if(map.get(it) == n){
                return it;
            }
        }
        return 0;
    }
}