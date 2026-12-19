-- Last updated: 19/12/2026, 22:09:38
# Write your MySQL query statement below
select u.name,sum(t.amount) AS balance
FROM users u
LEFT JOIN transactions t
ON u.account = t.account
group by u.name
having sum(t.amount)>10000