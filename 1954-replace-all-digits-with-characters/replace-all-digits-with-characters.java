class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if ((i & 1) == 0) {
                sb.append(s.charAt(i));
            } else {
                sb.append(shift(s.charAt(i - 1), (s.charAt(i) - '0')));
            }
        }
        return sb.toString();
    }

    public static char shift(char c, int x) {
        char result = (char) ('a' + (c - 'a' + x % 26 + 26) % 26);
        return result;
    }
}