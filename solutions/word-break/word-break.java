import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int n = s.length();
        int maxLen = 0;

        for (String word : wordDict) {
            if (word.length() > maxLen) {
                maxLen = word.length();
            }
        }

        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // Empty prefix is trivially segmentable

        for (int i = 1; i <= n; i++) {
            int startBound = Math.max(0, i - maxLen);
            for (int j = i - 1; j >= startBound; j--) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}