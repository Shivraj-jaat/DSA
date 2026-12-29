class Solution {
    public int maxScore(String s) {
        int n = s.length();
        int totalZero = 0;
        int totalOne = 0;
        // boolean isFlag = true;

        // for(int i=0; i<n; i++){
        //     char ch = s.charAt(0);
        //     if(s.charAt(i) != ch) isFlag = false;
        // }
        // if(isFlag) return n-1;

        for(int i=0; i<n; i++){
            if(s.charAt(i) == '0') totalZero++;
            else totalOne++;
        }

        int leftZero = 0;
        int leftOne = 0;
        int maxi = 0;
        for(int i=0; i<n-1; i++){
            if(s.charAt(i) == '0') leftZero++;
            else leftOne++;
            
            maxi = Math.max(maxi, leftZero + totalOne-leftOne);

        }
        return maxi;
    }
}