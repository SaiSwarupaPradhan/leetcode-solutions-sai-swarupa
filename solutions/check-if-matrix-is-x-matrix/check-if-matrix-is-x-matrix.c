bool checkXMatrix(int** mat, int gridSize, int* gridColSize) 
{
    for(int i=0;i<gridSize;i++)
    {
        for(int j=0;j<*gridColSize;j++)
        {
            if(i==j || (i+j)==gridSize-1)
            {
                if(mat[i][j]==0)
                    return false;
            }
            else
            {
                if(mat[i][j]!=0)
                    return false;
            }
        }
    }
    return true;
}