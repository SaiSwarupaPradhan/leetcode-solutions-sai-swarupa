bool isToeplitzMatrix(int** a, int row, int* col) 
{
    for(int i=1;i<row;i++)
    {
        for(int j=1;j<*col;j++)
        {
            if(a[i][j]!=a[i-1][j-1])
                return false;
        }
    }
    return true;
}