bool isPowerOfTwo(int n) 
{
    if((n>INT_MAX)||(n<INT_MIN))
        return false;
    if((n>0)&&((n&(n-1))==0))
        return true;
    else 
        return false;
}