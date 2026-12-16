# Write your MySQL query statement below
select score, Dense_Rank() over(Order By score desc) as 'rank'
from Scores
Order By score desc;