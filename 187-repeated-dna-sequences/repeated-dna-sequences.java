class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        int n = s.length();
        int i = 0;
        int j = 0;
        List<String> list = new ArrayList<>();
        HashMap<String, Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        while(j < n){
            char ch = s.charAt(j);
            sb.append(ch);

            if(j-i+1 < 10){
                j++;
            }
            else{
                map.put(sb.toString(), map.getOrDefault(sb.toString(), 0)+1);
                sb.deleteCharAt(0);
                i++;
                j++;
            }
        }

        for(String key : map.keySet()){
            if(map.get(key)>1){
                list.add(key);
            }
        }
        return list;
    }
}