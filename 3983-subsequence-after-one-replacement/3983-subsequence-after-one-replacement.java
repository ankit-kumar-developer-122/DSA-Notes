class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // Precompute next occurrence of each char 'a'..'z' at or after index idx in t
        int[][] nextPos = new int[m + 1][26];
        for (int c = 0; c < 26; c++) {
            nextPos[m][c] = m;
        }
        for (int idx = m - 1; idx >= 0; idx--) {
            for (int c = 0; c < 26; c++) {
                nextPos[idx][c] = nextPos[idx + 1][c];
            }
            nextPos[idx][t.charAt(idx) - 'a'] = idx;
        }

        // dp0: earliest next index in t (0..m) after matching s[0..i-1] with 0 replacements
        // dp1: earliest next index in t (0..m) after matching s[0..i-1] with at most 1 replacement
        int dp0 = 0;
        int dp1 = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            // Option A: use 1 replacement on s[i] (can only come from 0-replacement state dp0 < m)
            int useReplacementHere = (dp0 < m) ? dp0 + 1 : m + 1;

            // Option B: carry forward existing 1-replacement match without replacing s[i]
            int matchInDp1 = (dp1 < m && nextPos[dp1][c] < m) ? nextPos[dp1][c] + 1 : m + 1;

            int nextDp1 = Math.min(useReplacementHere, matchInDp1);

            // Advance 0-replacement state by matching s[i] in t
            int nextDp0 = (dp0 < m && nextPos[dp0][c] < m) ? nextPos[dp0][c] + 1 : m + 1;

            dp0 = nextDp0;
            dp1 = nextDp1;
        }

        return dp0 <= m || dp1 <= m;
    }
}