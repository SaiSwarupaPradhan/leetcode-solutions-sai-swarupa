bool isMonotonic(int* a, int n) 
{
    bool inc=true,dec=true;
    for(int i=1;i<n;i++)
    {
            if(a[i]<a[i-1])
                inc=false;
            if(a[i]>a[i-1])
                dec=false;
    }
    if(inc==true || dec==true)
        return true;
    else
        return false;

}