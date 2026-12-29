class Solution 
{
    public int smallestNumber(int n) 
    {
        int temp=n,i=0;
        while(n>0)
        {
            temp=temp|(1<<i);
            n=n>>1;
            i++;
        }
        return temp;
    }
}