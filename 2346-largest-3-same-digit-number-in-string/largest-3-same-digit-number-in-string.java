class Solution {
    public String largestGoodInteger(String num) {
        int n = num.length();
        int count = 1;
        int i = 0;
        int j = 0;
        String sb = "";

        while(j < n-1){
            if(num.charAt(j) == num.charAt(j+1)){
                count++;
                j++;
            } 
            else{
                count = 1;
                j++;
                i = j;
            }
            if(count == 3){
               if(sb.isEmpty() || (num.substring(i, j+1)).compareTo(sb) > 0){
                sb = num.substring(i, j+1);
               }
            }
        }
      return sb.toString();  
    }
}