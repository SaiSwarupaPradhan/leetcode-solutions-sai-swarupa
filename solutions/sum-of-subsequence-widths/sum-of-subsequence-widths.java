import java.util.Arrays;

class Solution {
    private static final long MOD = 1_000_000_007L;

    public int sumSubseqWidths(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        long[] pow2 = new long[n];
        pow2[0] = 1L;
        for (int i = 1; i < n; i++) {
            pow2[i] = (pow2[i - 1] * 2L) % MOD;
        }

        long ans = 0L;
        for (int i = 0; i < n; i++) {
            long diff = (pow2[i] - pow2[n - 1 - i] + MOD) % MOD;
            ans = (ans + ((long) nums[i] * diff) % MOD) % MOD;
        }

        return (int) ans;
    }
}