

int countOdds(int l, int h)
{
    // if(l%2!=0 || h%2!=0)
    // {
    //     return ((h-l)/2)+1;
    // }
    // else
    // {
    //     return (h-l)/2;
    // }
    int num=h-l+1;
    if(l%2!=0 && h%2!=0)
    {
        return (num/2)+1;
    }
    else
    {
        return (num)/2;
    }
}