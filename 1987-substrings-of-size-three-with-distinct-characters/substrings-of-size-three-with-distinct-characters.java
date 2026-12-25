class Solution {
    public int countGoodSubstrings(String s) {
        int n = s.length();
        int k = 3;
        HashMap<Character, Integer> map = new HashMap<>();
        int i = 0;
        int j = 0;
        int count = 0;
        

        while(j < n){
            boolean isFlag = true;
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0)+1);

            if(j-i+1 < k){
                j++;
            }
            else{
                for(Character key : map.keySet()){
                    if(map.get(key) > 1){
                        isFlag = false;
                    }
                }
                if(isFlag == true) count++;
                 map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)-1);
                 if(s.charAt(i) == 0) map.remove(s.charAt(i));

                i++;
                j++;
             
            }
        }
        return count;
    }
}