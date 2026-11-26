import java.util.*;

class Solution {
    public int maxBuilding(int n, int[][] restrictions) {
        List<int[]> list = new ArrayList<>();
        list.add(new int[]{1, 0});
        for (int[] r : restrictions) {
            list.add(new int[]{r[0], r[1]});
        }
        list.sort((a, b) -> Integer.compare(a[0], b[0]));

        if (list.get(list.size() - 1)[0] != n) {
            list.add(new int[]{n, n - 1});
        }

        int m = list.size();

        // Left-to-right pass
        for (int i = 1; i < m; i++) {
            int dist = list.get(i)[0] - list.get(i - 1)[0];
            list.get(i)[1] = Math.min(list.get(i)[1], list.get(i - 1)[1] + dist);
        }

        // Right-to-left pass
        for (int i = m - 2; i >= 0; i--) {
            int dist = list.get(i + 1)[0] - list.get(i)[0];
            list.get(i)[1] = Math.min(list.get(i)[1], list.get(i + 1)[1] + dist);
        }

        // Max height across each segment
        int ans = 0;
        for (int i = 1; i < m; i++) {
            int id1 = list.get(i - 1)[0], h1 = list.get(i - 1)[1];
            int id2 = list.get(i)[0], h2 = list.get(i)[1];
            int dist = id2 - id1;
            int peak = Math.max(h1, h2) + (dist - Math.abs(h1 - h2)) / 2;
            ans = Math.max(ans, peak);
        }

        return ans;
    }
}