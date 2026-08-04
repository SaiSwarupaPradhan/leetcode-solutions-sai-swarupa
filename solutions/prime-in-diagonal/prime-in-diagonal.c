#include <stdbool.h>
bool isPrime(int n) 
{
    if (n <= 1) return false;
    if (n == 2 || n == 3) return true;
    if (n % 2 == 0 || n % 3 == 0) return false;
    for (int i = 5; i * i <= n; i += 6) 
    {
        if (n % i == 0 || n % (i + 2) == 0) return false;
    }
    return true;
}
int diagonalPrime(int** nums, int numsSize, int* numsColSize)
{
    int maxPrime = 0;

    for (int i = 0; i < numsSize; i++) {
        int val1 = nums[i][i];
        int val2 = nums[i][numsSize - 1 - i];

        if (val1 > maxPrime && isPrime(val1)) {
            maxPrime = val1;
        }
        if (val2 > maxPrime && isPrime(val2)) {
            maxPrime = val2;
        }
    }

    return maxPrime;
}