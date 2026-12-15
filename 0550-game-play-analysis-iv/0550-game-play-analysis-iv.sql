# Write your MySQL query statement below
select round(count(player_id)/(select Count(distinct player_id) from Activity),2) as fraction
from Activity
where (player_id,Date_sub(event_date,Interval 1 day)) in (
    select player_id,min(event_date) from Activity
    group by player_id
)