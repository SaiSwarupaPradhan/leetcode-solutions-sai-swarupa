bool threeConsecutiveOdds(int* a, int n) 
{
    for(int i=0;i<n;i++)
    {
        if(i<n-2)
            if(a[i]%2!=0 && a[(i+1)]%2!=0 && a[(i+2)]%2!=0)
                return true;
    }
    return false;
}