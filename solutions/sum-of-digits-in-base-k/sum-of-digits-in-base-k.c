int sumBase(int n, int k) 
{
    int rev,temp=n,sum=0,rem,q;
    while(n!=0)
    {
        q=n/k;
        rem=n%k;
        sum=sum+rem;
        n=q;
    }
    return sum;
    
}