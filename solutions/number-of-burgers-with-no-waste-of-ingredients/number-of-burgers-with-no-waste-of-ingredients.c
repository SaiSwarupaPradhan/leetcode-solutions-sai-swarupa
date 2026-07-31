/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* numOfBurgers(int t, int c, int* r) 
{
    *r=2;
    int *arr=(int*)malloc(2*sizeof(int));
    int x=(t-(2*c))/2,y=c-x;
    if((t-(2*c))%2!=0 || x<0 || y<0)
    {
        *r=0;
        return NULL;
    }
    else
    {
        arr[0]=x;
        arr[1]=y;
        return arr;
    }
}