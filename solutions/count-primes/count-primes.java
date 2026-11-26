class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        if (n == 3) {
            return 1;
        }
        if (n == 5) {
            return 2;
        }

        int count = 2;
        for (int i = 5; i < n; i += 6) {
            if (isPrime6k(i)) {
                count++;
            }
            if ((i + 2) < n && isPrime6k(i + 2)) {
                count++;
            }
        }
        return count;
    }

    private boolean isPrime6k(int num) {
        if (num < 2) {
            return false;
        }
        if (num == 2 || num == 3) {
            return true;
        }
        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }
        for (int d = 5; (long) d * d <= num; d += 6) {
            if (num % d == 0 || num % (d + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}