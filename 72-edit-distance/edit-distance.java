
import java.util.*;

class Solution {

    public int minDistance(String word1, String word2) {

        int[][] dp = new int[word1.length() + 1][word2.length() + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(word1, word2, 0, 0, dp);
    }

    public int solve(String w1, String w2, int i, int j, int[][] dp) {

        // Base cases
        if (i == w1.length())
            return w2.length() - j;

        if (j == w2.length())
            return w1.length() - i;

        // Check previously calculated result
        if (dp[i][j] != -1)
            return dp[i][j];

        // If characters match
        if (w1.charAt(i) == w2.charAt(j)) {
            return dp[i][j] = solve(w1, w2, i + 1, j + 1, dp);
        }

        // Three possible operations
        int replace = 1 + solve(w1, w2, i + 1, j + 1, dp);

        int delete = 1 + solve(w1, w2, i + 1, j, dp);

        int insert = 1 + solve(w1, w2, i, j + 1, dp);

        return dp[i][j] = Math.min(replace,
                          Math.min(delete, insert));
    }
}
