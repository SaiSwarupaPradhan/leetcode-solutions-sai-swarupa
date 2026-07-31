/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* rowAndMaximumOnes(int** mat, int r, int* c, int* ret) 
{
    int max1=-1,row=0,i,j;
    *ret=2;
    int cols=c[0];
    int *arr=(int*)malloc(2*sizeof(int));
    for(i=0;i<r;i++)
    {
        int count=0;
        for(j=0;j<cols;j++)
        {
            if (mat[i][j]==1)
                count++;
        }
        if(count>max1)
        {
            max1=count;
            row=i;
            if(max1==cols) break;
        } 
    }
    arr[0]=row;
    arr[1]=max1;
    return arr;
}