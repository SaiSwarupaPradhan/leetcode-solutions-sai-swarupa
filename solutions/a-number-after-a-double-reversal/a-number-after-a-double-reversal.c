int reverse(int n)
{
    int rem,rev=0;
    while(n!=0)
    {
        rem=n%10;
        rev=rev*10+rem;
        n=n/10;
    }
    return rev;
}
bool isSameAfterReversals(int num) 
{
    int rev1=reverse(num);
    int rev2=reverse(rev1);
    // printf("%d",rev1);
    // printf("%d",rev2);
    // printf("%d",num);
    return rev2==num;
}