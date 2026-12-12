class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer , Integer> map = new HashMap<>();
        
        for(int it : nums){
            map.put(it , map.getOrDefault(it , 0) + 1);
        }
        
        int[] ans = new int[k];
         int idx = 0;
        
        while(k > 0){
            
           
            
            int maxFre = 0;
            int maxEle = 0;
            
            for(int key : map.keySet()){
                if(maxFre < map.get(key)){
                    maxFre = map.get(key);
                    maxEle = key;
                }
                
                else if(maxFre == map.get(key)){
                    maxEle = Math.max(maxEle , key);
                }
            }
            
            ans[idx] = maxEle;
            
            idx++;
            
            map.remove(maxEle);
            
            k--;
            
            
        }
        
    return ans;    
        
    }
}