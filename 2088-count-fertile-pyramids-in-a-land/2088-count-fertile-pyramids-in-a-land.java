class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        int[][] pyr = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1) {
                        pyr[r][c] = 1;
                    } else {
                        int left = (c - 1 >= 0) ? pyr[r + 1][c - 1] : 0;
                        int mid = pyr[r + 1][c];
                        int right = (c + 1 < n) ? pyr[r + 1][c + 1] : 0;
                        pyr[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    }
                    if (pyr[r][c] > 1) {
                        total += pyr[r][c] - 1;
                    }
                }
            }
        }

        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0) {
                        inv[r][c] = 1;
                    } else {
                        int left = (c - 1 >= 0) ? inv[r - 1][c - 1] : 0;
                        int mid = inv[r - 1][c];
                        int right = (c + 1 < n) ? inv[r - 1][c + 1] : 0;
                        inv[r][c] = 1 + Math.min(left, Math.min(mid, right));
                    }
                    if (inv[r][c] > 1) {
                        total += inv[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}