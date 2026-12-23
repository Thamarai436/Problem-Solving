class Solution {
    public int islandPerimeter(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int sum = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int block = 4;
                    if(grid[i][j]==0) continue;
                    if (i - 1 >= 0) {
                        if (grid[i - 1][j] == 1)
                            block--;
                    }
                    if (i + 1 < grid.length) {
                        if (grid[i + 1][j] == 1)
                            block--;
                    }
                    if (j - 1 >= 0) {
                        if (grid[i][j - 1] == 1)
                            block--;
                    }
                    if (j + 1 < grid[i].length) {
                        if (grid[i][j + 1] == 1)
                            block--;
                    }
                    sum+=block;
                }
            }
        }
        return sum;
    }
}