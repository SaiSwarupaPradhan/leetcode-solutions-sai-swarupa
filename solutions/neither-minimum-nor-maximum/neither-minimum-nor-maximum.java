class Solution 
{
    public int findNonMinOrMax(int[] nums) 
    {
        if(nums.length==1 || nums.length==2)
            return -1;
        int a=nums[0];
        int b=nums[1];
        int c=nums[2];
        if((a>b && a<c)||(a<b && a>c))
            return a;
        else if((a<b && b<c)||(a>b && b>c))
            return b;
        else
            return c;
    }
}