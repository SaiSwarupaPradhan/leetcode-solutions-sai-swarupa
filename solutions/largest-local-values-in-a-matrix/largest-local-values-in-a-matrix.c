/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** largestLocal(int** grid, int gridSize, int* gridColSize, int* returnSize, int** returnColumnSizes) 
{
    int size = gridSize - 2;
    *returnSize = size;
    *returnColumnSizes = (int*)malloc(size * sizeof(int));
    
    int** maxLocal = (int**)malloc(size * sizeof(int*));
    
    for (int i = 0; i < size; i++) {
        (*returnColumnSizes)[i] = size;
        maxLocal[i] = (int*)malloc(size * sizeof(int));
        
        for (int j = 0; j < size; j++) {
            int currentMax = 0;
            
            for (int r = i; r < i + 3; r++) {
                for (int c = j; c < j + 3; c++) {
                    if (grid[r][c] > currentMax) {
                        currentMax = grid[r][c];
                    }
                }
            }
            
            maxLocal[i][j] = currentMax;
        }
    }
    
    return maxLocal;
}