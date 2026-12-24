class Solution 
{
    public int findComplement(int num) 
    {
        int i=0,temp=num;
        while(temp>0)
        {
            num=(1<<i)^num;
            temp=temp>>1;
            i++;
        }
        return num;
    }
}