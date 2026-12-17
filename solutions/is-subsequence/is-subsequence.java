class Solution {
    public boolean isSubsequence(String s, String t) {
        int n = t.length();
        // nextPos[i][c] = earliest index >= i where char ('a' + c) occurs in t, or n if none
        int[][] nextPos = new int[n + 1][26];

        // Base case: at index n (past the end of t), no character can be found
        for (int c = 0; c < 26; c++) {
            nextPos[n][c] = n;
        }

        // Fill table backward from n - 1 down to 0
        for (int i = n - 1; i >= 0; i--) {
            for (int c = 0; c < 26; c++) {
                nextPos[i][c] = nextPos[i + 1][c];
            }
            nextPos[i][t.charAt(i) - 'a'] = i;
        }

        // Match characters of s greedily using the DP table
        int pos = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            pos = nextPos[pos][c];
            if (pos == n) {
                return false;
            }
            pos++; // Move past the matched character in t
        }

        return true;
    }
}