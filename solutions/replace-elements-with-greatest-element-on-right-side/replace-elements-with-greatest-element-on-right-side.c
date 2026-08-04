/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* replaceElements(int* arr, int arrSize, int* returnSize) 
{
    *returnSize = arrSize;
    int maxVal = -1;

    for (int i = arrSize - 1; i >= 0; i--) {
        int temp = arr[i];
        arr[i] = maxVal;
        if (temp > maxVal) {
            maxVal = temp;
        }
    }

    return arr;
}