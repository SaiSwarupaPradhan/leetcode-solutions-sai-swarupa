class Solution {
    private static final int MOD = 1_000_000_007;

    public int waysToReachTarget(int target, int[][] types) {
        long[] dp = new long[target + 1];
        dp[0] = 1;

        for (int[] type : types) {
            int count = type[0];
            int marks = type[1];

            // Traverse points backward so current-type choices don't overlap in one step
            for (int p = target; p >= marks; p--) {
                int maxTake = Math.min(count, p / marks);
                long ways = dp[p];

                for (int k = 1; k <= maxTake; k++) {
                    ways += dp[p - k * marks];
                }

                dp[p] = ways % MOD;
            }
        }

        return (int) dp[target];
    }
}