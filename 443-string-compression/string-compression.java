class Solution {
    public int compress(char[] chars) {
        StringBuilder sb = new StringBuilder("");
        int n = chars.length;
        int count = 1;

        if (n == 1)
            return 1;

        for (int i = 0; i < n - 1; i++) {

            if (chars[i] != chars[i + 1]) {
                if (count == 1) {
                    sb.append(chars[i]);
                } else {
                    sb.append(chars[i]);
                    sb.append(count);
                    count = 1;
                }
            } else {
                count++;
            }
        }

        sb.append(chars[n - 1]);
        if (count > 1) {
            sb.append(count);
        }

        for (int i = 0; i < sb.length(); i++) {
            chars[i] = sb.charAt(i);
        }

        return sb.length();

    }
}