int totalMoney(int n) 
{
    int left=n%7,sum=0,i,j;
    for(i=1;i<=(int)n/7;i++)
    {
        for(j=0;j<7;j++)
        {
            sum=sum+i+j;
        }
    }
    for(int k=0;k<left;k++)
    {
        sum=sum+i+k;
    }
    return sum;
}