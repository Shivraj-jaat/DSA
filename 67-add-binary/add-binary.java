class Solution {
    public String addBinary(String a, String b) {
      
      int i = a.length()-1;
      int j = b.length()-1;
      int sum = 0;
      int carry = 0;
      StringBuilder sb = new StringBuilder();

      while(i >= 0 || j >= 0){
        sum = 0;
            int digit1 = 0;

            if(i >= 0){
               digit1 = a.charAt(i) - '0';
            }

            int digit2 = 0;

            if(j >= 0){
                digit2 = b.charAt(j) - '0';
            } 
            i--;
            j--;

            sum += carry + digit1 + digit2;

            sb.append(sum%2);
            carry = sum / 2;

      }
      if(carry != 0){
        sb.append(carry);
      }
      return sb.reverse().toString(); 
    }
}