/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* constructRectangle(int area, int* returnSize) 
{
    int *arr=(int*)malloc(2*sizeof(int));
    *returnSize=2;
    int w=1;
    while((long long)(w+1)*(w+1)<=area) w++;
    while(area%w!=0) w--;
    arr[0]=area/w;
    arr[1]=w;
    return arr; 
}