class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }
        if (m == 0) {
            return true;
        }

        // For each source char 'from' (0..127), store two 64-bit masks of valid 'to' chars (0..127)
        long[][] canMapMask = new long[128][2];
        for (int c = 0; c < 128; c++) {
            setBit(canMapMask[c], c);
        }
        for (char[] map : mappings) {
            setBit(canMapMask[map[0]], map[1]);
        }

        // For each index j of sub, copy the allowed target bitmask for sub.charAt(j)
        long[][] posMask = new long[m][2];
        for (int j = 0; j < m; j++) {
            char from = sub.charAt(j);
            posMask[j][0] = canMapMask[from][0];
            posMask[j][1] = canMapMask[from][1];
        }

        int maxStart = n - m;
        for (int start = 0; start <= maxStart; start++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char ch = s.charAt(start + j);
                long[] mask = posMask[j];
                if ((mask[ch >>> 6] & (1L << (ch & 63))) == 0L) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }

        return false;
    }

    private void setBit(long[] mask, int bitIndex) {
        mask[bitIndex >>> 6] |= (1L << (bitIndex & 63));
    }
}