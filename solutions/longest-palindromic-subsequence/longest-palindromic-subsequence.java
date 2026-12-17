class Solution {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        // dp[i] holds the answer for the current ending index j
        int[] dp = new int[n];

        // Iterate j (right endpoint) from 0 to n - 1
        for (int j = 0; j < n; j++) {
            dp[j] = 1; // Base case: single character s[j..j] has length 1
            int prevDiag = 0; // Stores dp[i + 1][j - 1] before dp[i] is overwritten

            // Iterate i (left endpoint) from j - 1 down to 0
            for (int i = j - 1; i >= 0; i--) {
                int temp = dp[i]; // Save old dp[i][j - 1] to become next prevDiag

                if (s.charAt(i) == s.charAt(j)) {
                    dp[i] = 2 + prevDiag;
                } else {
                    // dp[i] is currently dp[i][j - 1], and dp[i + 1] is dp[i + 1][j]
                    dp[i] = Math.max(dp[i], dp[i + 1]);
                }

                prevDiag = temp;
            }
        }

        return dp[0];
    }
}