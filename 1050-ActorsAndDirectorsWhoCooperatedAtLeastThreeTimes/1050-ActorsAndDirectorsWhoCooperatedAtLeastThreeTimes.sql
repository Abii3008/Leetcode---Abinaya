-- Last updated: 19/12/2026, 22:12:03
# Write your MySQL query statement below
select actor_id,director_id
from ActorDirector 
group by actor_id,director_id
having count(*) >= 3;