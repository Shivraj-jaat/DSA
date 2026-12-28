class Solution {
    public int freq(String s, HashMap<Character, Integer> map1, HashMap<Character, Integer> map2) {
        int n = s.length();
        map2.clear();
        boolean isFlag = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }

        for (Character key : map2.keySet()) {
            if (!map1.containsKey(key) || map2.get(key) > map1.get(key)) {
                isFlag = false;
            }
        }
        if(isFlag) return n;
        return 0;
    }

    public int countCharacters(String[] words, String chars) {
        int n = words.length;
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        int sum = 0;

        for (int i = 0; i < chars.length(); i++) {
            char ch = chars.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < n; i++) {
           sum += freq(words[i],map1, map2);
        }
        return sum;
    }
}