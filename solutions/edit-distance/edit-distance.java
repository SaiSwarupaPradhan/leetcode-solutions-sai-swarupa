class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // Keep dp array sized to the shorter string to minimize space
        if (m < n) {
            return minDistance(word2, word1);
        }

        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            int prevDiag = dp[0]; // Stores dp[i - 1][j - 1]
            dp[0] = i;          // Converting word1[0..i-1] to "" takes i deletions

            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // Save dp[i - 1][j] before overwriting

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[j] = prevDiag;
                } else {
                    int insertOp = dp[j - 1];
                    int deleteOp = dp[j];
                    int replaceOp = prevDiag;
                    dp[j] = 1 + Math.min(insertOp, Math.min(deleteOp, replaceOp));
                }

                prevDiag = temp;
            }
        }

        return dp[n];
    }
}