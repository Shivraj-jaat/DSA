class Solution {
    public String reverse(String s){
        String ans = "";

        for(int i = s.length()-1; i>=0; i--){
            char ch = s.charAt(i);
            ans = ans + ch;
        }
        return ans;
    }
    public boolean isSubstringPresent(String s) {
        HashSet<String> set = new HashSet<>();
        int n = s.length();
        if(n < 2) return false;
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));


        for(int i=1; i<n; i++){
            char ch = s.charAt(i);

            if(sb.length() < 2){
                sb.append(ch);
            }
            else if(sb.length() == 2){
                set.add(sb.toString());
                sb.deleteCharAt(0);
                sb.append(ch);
            } 
        }
        set.add(sb.toString());

        String s1 = reverse(s);
        sb.setLength(0);
        sb.append(s1.charAt(0));

        for(int i=1; i<s1.length(); i++){
           char ch = s1.charAt(i);

           if(sb.length() < 2){
            sb.append(ch);
           }
           else if(sb.length() == 2)
           if(set.contains(sb.toString())) return true;
           sb.deleteCharAt(0);
           sb.append(ch);
        }
           if(set.contains(sb.toString())) return true;

return false; 
    }
}