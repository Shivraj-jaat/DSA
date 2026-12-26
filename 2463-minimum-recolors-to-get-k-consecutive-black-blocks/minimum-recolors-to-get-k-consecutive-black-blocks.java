class Solution {
    public int minimumRecolors(String blocks, int k) {
        int n = blocks.length();
        int i = 0;
        int j = 0;
        int minCount = Integer.MAX_VALUE;
        int count = 0;

        while(j < n){
            char ch = blocks.charAt(j);
            
            if(ch == 'W'){
                count++;
            }
            if(j-i+1 < k){
                j++;
            }
            else{
                minCount = Math.min(minCount, count);
                if(blocks.charAt(i) == 'W'){
                    count--;
                }
                i++;
                j++;
            }
        }
        return minCount;
    }
}