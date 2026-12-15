class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int[] currRow = land[i];
            int[] prevRow = i > 0 ? land[i - 1] : null;

            for (int j = 0; j < n; j++) {
                if (currRow[j] == 1
                        && (prevRow == null || prevRow[j] == 0)
                        && (j == 0 || currRow[j - 1] == 0)) {
                    int r2 = i;
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    int c2 = j;
                    while (c2 + 1 < n && currRow[c2 + 1] == 1) {
                        c2++;
                    }

                    result.add(new int[]{i, j, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}