class Solution {
    public boolean scoreBalance(String s) {
        int totalSum = 0;

        for(int i=0; i<s.length(); i++){
            totalSum += s.charAt(i) - 'a' + 1;
        }
        int prefix = 0;

        for(int i=0; i<s.length(); i++){
            prefix += s.charAt(i) - 'a' + 1;

            if(prefix == totalSum-prefix) return true;
        }
        return false;
    }
}