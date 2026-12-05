class Solution {
    public int binaryGap(int n) {
        String binary = "";

        while(n > 0){
           binary += n%2;
           n = n / 2;
        }
        
        int count = 0;
        int maxCount = 0;
        int idx = -1;

        for(int i=binary.length()-1; i>=0; i--){
            if(binary.charAt(i) == '1' && idx == -1){
                count++;
                idx = 0;
            }
            else if(binary.charAt(i) == '1' && idx != -1){
                maxCount = Math.max(maxCount, count);
                count = 1;
              
            }
            else{
                count++;
            }
        }
        return maxCount;
    }
}
