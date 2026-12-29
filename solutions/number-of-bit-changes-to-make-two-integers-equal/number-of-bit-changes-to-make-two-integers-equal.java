class Solution 
{
    public int minChanges(int n, int k) 
    {
        if(n==k)
            return 0;
        int count=0;
        while(n>0 || k>0)
        {
           int x=n&1;
           int y=k&1;
            if(x!=y)
            {
                if(x==1 && y==0)
                    count++;
                else
                    return -1;
            }
            n=n>>1;
            k=k>>1;        
        }
        return count;
    }
}