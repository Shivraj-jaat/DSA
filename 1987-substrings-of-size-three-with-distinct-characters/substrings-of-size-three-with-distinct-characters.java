class Solution {
    public int countGoodSubstrings(String s) {
        int n = s.length();
        int k = 3;
        int i = 0;
        int j = 0;
        int count = 0;
        

        while(j < n){
          if(j-i+1 < k){
            j++;
          }
          else{
            if(s.charAt(i) != s.charAt(i+1) && s.charAt(i+1) != s.charAt(j) &&  s.charAt(i) != s.charAt(j)){
                count++;
            }
            i++;
            j++;
          }
        }
        return count;
    }
}