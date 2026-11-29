class Solution {
    public int maxFreqSum(String s) {
        int n = s.length();
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                map1.put(ch, map1.getOrDefault(ch, 0)+1);
            }
            else{
                map2.put(ch, map2.getOrDefault(ch, 0)+1);
            }
        }
        int max1 = 0;
        for(Character str : map1.keySet()){
            max1 = Math.max(max1, map1.get(str));
        }

        int max2 = 0;
        for(Character str : map2.keySet()){
            max2 = Math.max(max2, map2.get(str));
        }
    return max1+max2;
    }
}