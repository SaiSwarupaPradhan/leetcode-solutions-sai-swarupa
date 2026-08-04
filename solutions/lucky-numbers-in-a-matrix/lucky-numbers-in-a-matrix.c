/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* luckyNumbers(int** matrix, int matrixSize, int* matrixColSize, int* returnSize) 
{
    int m = matrixSize;
    int n = matrixColSize[0];

    int min_row[m];
    int max_col[n];

    for (int i = 0; i < m; i++) {
        int min_val = matrix[i][0];
        for (int j = 1; j < n; j++) {
            if (matrix[i][j] < min_val) {
                min_val = matrix[i][j];
            }
        }
        min_row[i] = min_val;
    }

    for (int j = 0; j < n; j++) {
        int max_val = matrix[0][j];
        for (int i = 1; i < m; i++) {
            if (matrix[i][j] > max_val) {
                max_val = matrix[i][j];
            }
        }
        max_col[j] = max_val;
    }

    int max_possible = m < n ? m : n;
    int* ans = (int*)malloc(sizeof(int) * max_possible);
    int count = 0;

    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (matrix[i][j] == min_row[i] && matrix[i][j] == max_col[j]) {
                ans[count++] = matrix[i][j];
            }
        }
    }

    *returnSize = count;
    return ans;
}