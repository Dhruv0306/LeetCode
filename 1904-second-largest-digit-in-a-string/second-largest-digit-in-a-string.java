class Solution {
    public int secondHighest(String s) {
        int digitL = -1, digitSL = -1;
        for (char c : s.toCharArray()) {
            if ('0' <= c && c <= '9') {
                int digitT = c - '0';
                if (digitT > digitL) {
                    digitSL = digitL;
                    digitL = digitT;
                } else if (digitT != digitL && digitT > digitSL) {
                    digitSL = digitT;
                }
            }
        }
        return digitSL;
    }
}