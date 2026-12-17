# Write your MySQL query statement below
select max(Num) as num
from
(select max(num) as num
from MyNumbers
group by num
having count(num)  = 1)
as Num;