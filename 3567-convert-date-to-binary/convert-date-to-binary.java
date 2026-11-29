class Solution {
    public StringBuilder binary(StringBuilder sb){
        int n = Integer.parseInt(sb.toString());
        StringBuilder ans = new StringBuilder("");

        while(n > 0){
            int digit = n%2;
            ans.append(digit);
            n = n/2;
        }
        return ans.reverse();
    }
    public String convertDateToBinary(String date) {
        StringBuilder sb = new StringBuilder("");
        int n = date.length();
        StringBuilder sb1 = new StringBuilder("");

        for(int i=0; i<n; i++){
            char ch = date.charAt(i);

            if(ch != '-'){
                sb.append(ch);
            }
            else{
                sb1.append(binary(sb));
                sb1.append('-');
                sb.setLength(0);
            }
        }
        sb1.append(binary(sb));
        return sb1.toString();
    }
}