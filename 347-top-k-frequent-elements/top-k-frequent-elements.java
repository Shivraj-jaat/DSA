class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[k];

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        int num = 0;
        int idx = 0;

        while(k > 0){
            int max = Integer.MIN_VALUE;
            for(int key: map.keySet()){
                if(map.get(key) > max){
                    max = map.get(key);
                    num = key;
                }
            }
            ans[idx++] = num;
            map.remove(num);
            k--;
        }
        return ans;
    }
}