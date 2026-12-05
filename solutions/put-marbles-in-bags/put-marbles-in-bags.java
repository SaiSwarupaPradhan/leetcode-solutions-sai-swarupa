import java.util.Arrays;

class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        if (k == 1 || n <= 1) {
            return 0L;
        }

        long[] pairSums = new long[n - 1];
        for (int i = 0; i < n - 1; i++) {
            pairSums[i] = (long) weights[i] + weights[i + 1];
        }

        Arrays.sort(pairSums);

        long diff = 0L;
        int cuts = k - 1;
        for (int i = 0; i < cuts; i++) {
            diff += pairSums[n - 2 - i] - pairSums[i];
        }

        return diff;
    }
}