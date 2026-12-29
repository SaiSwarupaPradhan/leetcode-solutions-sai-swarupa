class Solution 
{
    public int[] evenOddBit(int n) 
    {
        int even=0,odd=0,i=0;
        while(n>0)
        {
            int x=n&1;
            if(x==1)
            {
                if((i&1)==0)
                    even++;
                else
                    odd++;
            }
            i++;
            n=n>>1;
        }
        int[] ans ={even,odd};
        return ans;
    }
}