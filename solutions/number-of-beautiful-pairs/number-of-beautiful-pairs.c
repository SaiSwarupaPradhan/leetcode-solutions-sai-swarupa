int gcd(int x, int y)
{
    int a=(x>y)?x:y;
    int b=(x>y)?y:x;
    if(a%b==0)
        return b;
    else
        return gcd(b,a%b);

}
int firstDigit(int n)
{
    while(n>=10)
    {
        n=n/10;
    }
    return n;
}
int countBeautifulPairs(int* nums, int n) 
{
    int count=0;
    for(int i=0;i<n-1;i++)
    {
        for(int j=i+1;j<n;j++)
        {
            if(i<j && gcd(firstDigit(nums[i]),nums[j]%10)==1)
                count++;
        }

    }
    return count;
}