class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int b1to32 = 0, b33to64 = 0, b65to96 = 0, b97to100 = 0;

        for (int bulb : bulbs) {
            if (bulb > 96 && bulb < 101) {
                b97to100 ^= (1 << (bulb - 97));
            } else if (bulb > 64) {
                b65to96 ^= (1 << (bulb - 65));
            } else if (bulb > 32) {
                b33to64 ^= (1 << (bulb - 33));
            } else {
                b1to32 ^= (1 << (bulb - 1));
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i < 101; i++) {
            if (i > 96 && i < 101) {
                if ((b97to100 & (1 << (i - 97))) == (1 << (i - 97))) {
                    ans.add(i);
                }
            } else if (i > 64) {
                if ((b65to96 & (1 << (i - 65))) == (1 << (i - 65))) {
                    ans.add(i);
                }
            } else if (i > 32) {
                if ((b33to64 & (1 << (i - 33))) == (1 << (i - 33))) {
                    ans.add(i);
                }
            } else {
                if ((b1to32 & (1 << (i - 1))) == (1 << (i - 1))) {
                    ans.add(i);
                }
            }
        }

        return ans;
    }
}