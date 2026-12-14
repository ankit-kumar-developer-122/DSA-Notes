class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                        int subHeight = Math.min(
                            down[r + 1][c - 1],
                            Math.min(down[r + 1][c], down[r + 1][c + 1])
                        );
                        down[r][c] = 1 + subHeight;
                    } else {
                        down[r][c] = 1;
                    }
                    if (down[r][c] > 1) {
                        total += down[r][c] - 1;
                    }
                }
            }
        }

        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                        int subHeight = Math.min(
                            up[r - 1][c - 1],
                            Math.min(up[r - 1][c], up[r - 1][c + 1])
                        );
                        up[r][c] = 1 + subHeight;
                    } else {
                        up[r][c] = 1;
                    }
                    if (up[r][c] > 1) {
                        total += up[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}