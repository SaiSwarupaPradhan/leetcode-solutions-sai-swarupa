class Solution 
{
    public int findPeakElement(int[] nums) 
    {
        int elm=nums[nums.length-1];
        int index=nums.length-1;
        for(int i=nums.length-2;i>=0;i--)
        {
            if(nums[i]>nums[index])
            {
                index=i;
                elm=nums[i];
            }
        }
        return index;

    }
}