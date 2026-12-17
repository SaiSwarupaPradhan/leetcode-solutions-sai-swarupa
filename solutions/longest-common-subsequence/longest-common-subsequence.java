class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        // Ensure text2 is the shorter string to minimize space to O(min(m, n))
        if (text1.length() < text2.length()) {
            String temp = text1;
            text1 = text2;
            text2 = temp;
        }

        int m = text1.length();
        int n = text2.length();
        int[] prev = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            char c1 = text1.charAt(i - 1);
            int diag = 0; // stores dp[i - 1][j - 1]

            for (int j = 1; j <= n; j++) {
                int above = prev[j]; // stores dp[i - 1][j] before overwrite
                if (c1 == text2.charAt(j - 1)) {
                    prev[j] = 1 + diag;
                } else {
                    prev[j] = Math.max(above, prev[j - 1]);
                }
                diag = above;
            }
        }

        return prev[n];
    }
}