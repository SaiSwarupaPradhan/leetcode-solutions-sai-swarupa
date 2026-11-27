class Solution 
{
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) 
    {
        int maxConsecH = longestConsecutive(hBars);
        int maxConsecV = longestConsecutive(vBars);

        int side = Math.min(maxConsecH + 1, maxConsecV + 1);
        return side * side;
    }

    private int longestConsecutive(int[] bars) {
        Arrays.sort(bars);
        int best = 1;
        int current = 1;

        for (int i = 1; i < bars.length; i++) {
            if (bars[i] == bars[i - 1] + 1) {
                current++;
                best = Math.max(best, current);
            } else {
                current = 1;
            }
        }
        return best;
    }
}