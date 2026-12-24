class Solution 
{
    public String toHex(int n) 
    {
        if(n==0)
            return "0";
        long num=n;
        if(n<0)
            num=(1L<<32)+n;
        char[] a={'a','b','c','d','e','f'};
        String result="";
        int rem;
        while(num>0)
        {
            rem=(int)(num%16);
            if(rem<10)
                result=rem+result;
            else
                result=a[rem-10]+result;
            num=num/16;
        }
        return result;
        
    }
}