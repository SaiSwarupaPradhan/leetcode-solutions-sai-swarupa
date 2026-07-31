int smallestEqual(int* nums, int numsSize) 
{
    int i=0;
    while(i<numsSize)
    {
        if(i%10==nums[i])
            return i;
        i++;
    }
    return -1;
}