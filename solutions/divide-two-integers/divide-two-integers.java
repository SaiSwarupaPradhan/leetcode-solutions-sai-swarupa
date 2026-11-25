class Solution {
    public int divide(int dividend, int divisor) 
    {
        long a=Math.abs((long)dividend);
        long b=Math.abs((long)divisor);
        long quotient=0L;
        int i=31;
        while(i>=0)
        {
            if((b<<i)<=a)
            {
                a-=b<<i;
                quotient+=1L<<i;
            }
            i--;             
        }
        if((dividend<0)^(divisor<0))
            quotient=-quotient;
        if(quotient>Integer.MAX_VALUE)
            quotient=Integer.MAX_VALUE;
        if(quotient<Integer.MIN_VALUE)
            quotient=Integer.MIN_VALUE;
        return (int)quotient;

    }
}