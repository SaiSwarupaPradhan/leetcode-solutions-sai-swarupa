class Solution {
    public void sortColors(int[] nums) 
    {
        int n=nums.length,temp;
        for(int i=0;i<n;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(nums[min]>nums[j])
                    min=j;
            }
            temp=nums[min];
            nums[min]=nums[i];
            nums[i]=temp;
        }
    }
}