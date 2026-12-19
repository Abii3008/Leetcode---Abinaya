-- Last updated: 19/12/2026, 22:11:44
# Write your MySQL query statement below
select player_id,min(event_date) as first_login 
from Activity 
group by player_id