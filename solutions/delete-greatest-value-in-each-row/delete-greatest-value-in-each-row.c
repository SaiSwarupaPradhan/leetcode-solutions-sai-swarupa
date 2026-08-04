int compare(const void* a, const void* b) 
{
    return *(int*)a - *(int*)b;
}
int deleteGreatestValue(int** grid, int gridSize, int* gridColSize) 
{
    int m = gridSize;
    int n = gridColSize[0];

    for (int i = 0; i < m; i++) {
        qsort(grid[i], n, sizeof(int), compare);
    }

    int ans = 0;
    for (int j = 0; j < n; j++) {
        int maxVal = 0;
        for (int i = 0; i < m; i++) {
            if (grid[i][j] > maxVal) {
                maxVal = grid[i][j];
            }
        }
        ans += maxVal;
    }

    return ans;
}