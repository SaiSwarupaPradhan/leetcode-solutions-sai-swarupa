int differenceOfSums(int n, int m) 
{
    int total=n*(n+1)/2;
    int div=(n)/m;
    int num2=m*(div)*(div+1)/2;
    int num1=total-num2;
    return num1-num2;
}