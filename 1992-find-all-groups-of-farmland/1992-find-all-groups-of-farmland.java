class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    int r2 = i;
                    int c2 = j;

                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    for (int r = i; r <= r2; r++) {
                        for (int c = j; c <= c2; c++) {
                            visited[r][c] = true;
                        }
                    }

                    result.add(new int[]{i, j, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}