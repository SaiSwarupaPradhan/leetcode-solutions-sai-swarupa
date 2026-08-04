#include<string.h>
int countSymmetricIntegers(int low, int high) 
{
    int totalCount = 0;

    for (int num = low; num <= high; num++) {
        if (num >= 10 && num <= 99) {
            int d1 = num / 10;
            int d2 = num % 10;
            if (d1 == d2) {
                totalCount++;
            }
        } 
        else if (num >= 1000 && num <= 9999) {
            int firstHalfSum = (num / 1000) + ((num / 100) % 10);
            int secondHalfSum = ((num / 10) % 10) + (num % 10);
            if (firstHalfSum == secondHalfSum) {
                totalCount++;
            }
        }
    }

    return totalCount;
}