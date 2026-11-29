class Solution {
    public String binary(int n){
         String ans = "";

        while(n > 0){
            int digit = n%2;
            ans = 1 - digit + ans;
            n = n/2;
        }
        return ans;
    }

    public int decimal(String str){
        int decimal = 0;

        for(int i=0; i<str.length(); i++){
            int bit = str.charAt(i) - '0';
            decimal = (decimal*2) + bit;
        }
        return decimal;
    }
    public int bitwiseComplement(int n) {
        if(n == 0) return 1;
        
        String ans = binary(n);

        int ans1 = decimal(ans); 

        return ans1;   
    }
}