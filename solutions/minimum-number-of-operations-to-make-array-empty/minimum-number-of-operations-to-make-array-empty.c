int compare(const void* a, const void* b) 
{
    return (*(int*)a - *(int*)b);
}
int minOperations(int* nums, int numsSize) 
{
    qsort(nums, numsSize, sizeof(int), compare);
    
    int totalOperations = 0;
    int i = 0;
    
    while (i < numsSize) {
        int j = i;
        while (j < numsSize && nums[j] == nums[i]) {
            j++;
        }
        
        int count = j - i;
        
        if (count == 1) {
            return -1;
        }
        
        totalOperations += (count + 2) / 3;
        i = j;
    }
    
    return totalOperations;
}