import java.util.Arrays;

class Solution {
    public int lengthOfLIS(int[] nums) {
        // tails[i] stores the smallest tail element of all increasing
        // subsequences of length (i + 1) found so far.
        int[] tails = new int[nums.length];
        int size = 0;

        for (int num : nums) {
            // Binary search in tails[0 .. size - 1] for the first element >= num
            int idx = Arrays.binarySearch(tails, 0, size, num);

            // If num is not found, binarySearch returns (-(insertionPoint) - 1)
            if (idx < 0) {
                idx = -(idx + 1);
            }

            // Place/replace num to keep the tail as small as possible
            tails[idx] = num;

            // If num extended past all current subsequences, increase length
            if (idx == size) {
                size++;
            }
        }

        return size;
    }
}