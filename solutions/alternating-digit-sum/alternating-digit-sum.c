#include<math.h>
int alternateDigitSum(int n) 
{
    int i=0,sum=0,temp=n,rem,digits=(floor(log10(n))+1);
    if(digits%2==0)
    {
        i=0;
        while(n!=0)
        {
            if(i%2==0)
                rem=(n%10)*-1;
            else
                rem=n%10;
            sum+=rem;
            i++;
            n=n/10;
        }
    }
    if(digits%2!=0)
    {
        i=0;
        while(n!=0)
        {
            if(i%2==0)
                rem=(n%10);
            else
                rem=(n%10)*-1;
            sum+=rem;
            i++;
            n=n/10;
        }
    }
    return sum;
}