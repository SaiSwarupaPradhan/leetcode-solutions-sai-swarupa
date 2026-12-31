class Solution 
{
    public boolean hasAlternatingBits(int n) 
    {
        while(n>0)
        {
            int x=n&1;
            int y=(n>>1)&1;
            if((x^y)==0)
                return false;
            n=n>>1;
        }
        return true;
    }
}