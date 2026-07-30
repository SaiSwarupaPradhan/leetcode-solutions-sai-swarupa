/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
double* convertTemperature(double c, int* returnSize) 
{
    double *ans=(double*)malloc(2*sizeof(double));
    double k=c+273.15;
    double f=c*1.80+32.00;
    *returnSize=2;
    ans[0]=k;
    ans[1]=f;
    return ans;

}