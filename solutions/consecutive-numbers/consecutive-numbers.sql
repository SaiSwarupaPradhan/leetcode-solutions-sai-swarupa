# Write your MySQL query statement below
-- select distinct l1.num as ConsecutiveNums
-- from Logs l1
-- JOIN Logs l2 on l2.id=l1.id+1
-- JOIN Logs l3 on l3.id=l2.id+1
-- where l1.num=l2.num and l2.num=l3.num;

WITH NeighborLogs AS (
    SELECT
        id,
        num,
        LAG(num) OVER (ORDER BY id) AS prev_num,
        LEAD(num) OVER (ORDER BY id) AS next_num
    FROM Logs
)
SELECT DISTINCT num AS ConsecutiveNums
FROM NeighborLogs
WHERE num = prev_num
  AND num = next_num;