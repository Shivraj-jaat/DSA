class Solution {
    public int divisorSubstrings(int num, int k) {
        String s = String.valueOf(num);
        int n = s.length();
        int count = 0;
        int i = 0;
        int j = 0;
        StringBuilder sb = new StringBuilder("");

        while (j < n) {
            char ch = s.charAt(j);
            sb.append(ch);

            if (j - i + 1 < k) {
                j++;
            } else {
                int divisor = Integer.parseInt(sb.toString());

                if (divisor != 0 && num % divisor == 0) {
                    count++;
                }
                sb.deleteCharAt(0);
                i++;
                j++;
            }
        }
        return count;
    }
}