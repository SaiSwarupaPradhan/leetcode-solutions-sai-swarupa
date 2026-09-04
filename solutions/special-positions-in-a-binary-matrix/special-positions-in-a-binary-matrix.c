int numSpecial(int** mat, int matSize, int* matColSize) 
{
    int rowsum[matSize],colsum[*matColSize],i,j,count=0;
    for(j=0;j<*matColSize;j++)
    {
        colsum[j]=0;
    }
    for(i=0;i<matSize;i++)
    {
        int sumr=0;
        for(j=0;j<*matColSize;j++)
        {
            colsum[j]+=mat[i][j];
            sumr+=mat[i][j];
        }
        rowsum[i]=sumr;
    }
    for(i=0;i<matSize;i++)
    {
        for(j=0;j<*matColSize;j++)
        {
            if(mat[i][j]==1 && rowsum[i]==1 && colsum[j]==1)
            {
                count++;
            }
        }
    }
    return count;
}