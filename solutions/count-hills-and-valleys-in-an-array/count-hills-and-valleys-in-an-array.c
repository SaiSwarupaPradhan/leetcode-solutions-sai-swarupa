int countHillValley(int* nums, int numsSize) 
{
    int len=0,count=0;
    for(int i=0;i<numsSize;i++)
    {
        if(len==0 || nums[i]!=nums[len-1])
        {
            nums[len]=nums[i];
            len++;
        }
    }
    for(int i=1;i<len-1;i++)
    {
        if((nums[i]>nums[i-1]) && (nums[i]>nums[i+1]))
            count++;
        if((nums[i]<nums[i-1]) && (nums[i]<nums[i+1]))
            count++;
    }
    return count;
}