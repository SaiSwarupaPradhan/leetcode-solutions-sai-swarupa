int squareSum(int n)
{
    int sum=0,rem;
    while(n>0)
    {
        rem=n%10;
        sum=sum+(rem*rem);
        n=n/10;
    }
    return sum;
}
bool isHappy(int n) 
{
    int slow=n;
    int fast=n;
    do
    {
        slow=squareSum(slow);
        fast=squareSum(squareSum(fast));
    }while(slow!=fast);

    return slow==1;
}