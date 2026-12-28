
class Solution {

    public void func(int[][] matrix, int[][] vis,
                     List<Integer> res,
                     int i, int j, int dir,
                     int m, int n) {

        if (i < 0 || i >= m || j < 0 || j >= n || vis[i][j] == 1) {
            return;
        }

        res.add(matrix[i][j]);
        vis[i][j] = 1;

        // Right, Down, Left, Up
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};

        int ni = i + dr[dir];
        int nj = j + dc[dir];

        // Change direction if next cell is invalid or visited
        if (ni < 0 || ni >= m || nj < 0 || nj >= n || vis[ni][nj] == 1) {
            dir = (dir + 1) % 4;
        }

        func(matrix, vis, res,
             i + dr[dir], j + dc[dir],
             dir, m, n);
    }

    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> res = new ArrayList<>();

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] vis = new int[m][n];

        func(matrix, vis, res, 0, 0, 0, m, n);

        return res;
    }
}
