class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Count regular pyramids (apex at (r, c), expanding downward)
        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && grid[r + 1][c] == 1) {
                        int left = (c - 1 >= 0) ? down[r + 1][c - 1] : 0;
                        int right = (c + 1 < n) ? down[r + 1][c + 1] : 0;
                        down[r][c] = 1 + Math.min(left, right);
                    } else {
                        down[r][c] = 1;
                    }
                    total += down[r][c] - 1;
                }
            }
        }

        // 2. Count inverse pyramids (apex at (r, c), expanding upward)
        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && grid[r - 1][c] == 1) {
                        int left = (c - 1 >= 0) ? up[r - 1][c - 1] : 0;
                        int right = (c + 1 < n) ? up[r - 1][c + 1] : 0;
                        up[r][c] = 1 + Math.min(left, right);
                    } else {
                        up[r][c] = 1;
                    }
                    total += up[r][c] - 1;
                }
            }
        }

        return total;
    }
}
