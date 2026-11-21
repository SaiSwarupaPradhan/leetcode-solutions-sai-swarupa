class Solution:
    def resultGrid(self, image: List[List[int]], threshold: int) -> List[List[int]]:
        m, n = len(image), len(image[0])
        region_sum = [[0] * n for _ in range(m)]
        region_count = [[0] * n for _ in range(m)]

        def get_region_avg(r: int, c: int) -> int:
            total = 0
            for i in range(r, r + 3):
                for j in range(c, c + 3):
                    # Check right neighbor within the 3x3 subgrid
                    if j + 1 < c + 3 and abs(image[i][j] - image[i][j + 1]) > threshold:
                        return -1
                    # Check bottom neighbor within the 3x3 subgrid
                    if i + 1 < r + 3 and abs(image[i][j] - image[i + 1][j]) > threshold:
                        return -1
                    # Add each cell to total exactly once
                    total += image[i][j]
            return total // 9

        # Slide the 3x3 window across every valid top-left corner (r, c)
        for r in range(m - 2):
            for c in range(n - 2):
                avg = get_region_avg(r, c)
                if avg != -1:
                    for i in range(r, r + 3):
                        for j in range(c, c + 3):
                            region_sum[i][j] += avg
                            region_count[i][j] += 1

        # Build the final result grid
        result = [[0] * n for _ in range(m)]
        for i in range(m):
            for j in range(n):
                if region_count[i][j] > 0:
                    result[i][j] = region_sum[i][j] // region_count[i][j]
                else:
                    result[i][j] = image[i][j]

        return result
        