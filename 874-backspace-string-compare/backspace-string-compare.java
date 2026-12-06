class Solution {
    public boolean backspaceCompare(String s, String t) {
       Stack<Character> st1 = new Stack<>();
       Stack<Character> st2 = new Stack<>();

       for(int i=0; i<s.length(); i++){
        if(!st1.empty() && s.charAt(i)=='#'){
            st1.pop();
        }
        else if(st1.empty() && s.charAt(i)=='#'){
            continue;
        }
        else{
            st1.push(s.charAt(i));
        }
       }

         for(int i=0; i<t.length(); i++){
        if(!st2.empty() && t.charAt(i)=='#'){
            st2.pop();
        }
         else if(st2.empty() && t.charAt(i)=='#'){
            continue;
        }
        else{
            st2.push(t.charAt(i));
        }
       }

       while(!st1.empty() && !st2.empty()){
            if(st1.pop() != st2.pop()) return false;
       }

       if(!st1.empty() || !st2.empty()){
           return false;
       }
return true;
    }
}