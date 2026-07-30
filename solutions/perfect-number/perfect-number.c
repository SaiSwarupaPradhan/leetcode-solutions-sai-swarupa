bool checkPerfectNumber(int n) 
{
    int sum=1;
    if(n==1) return false;
    for(int i=2;i*i<=n;i++)
    {
        if(n%i==0 && i!=(n/i))
        {
            sum=sum+i+(n/i);
        }
    }   
    if(sum==n) return true;
    else return false;

}