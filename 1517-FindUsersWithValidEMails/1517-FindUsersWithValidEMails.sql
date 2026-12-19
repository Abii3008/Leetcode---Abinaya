-- Last updated: 19/12/2026, 22:09:44
# Write your MySQL query statement below
SELECT user_id,name,mail
FROM users Where mail REGEXP '^[a-z A-Z][a-z A-Z 0-9 _.-]*@leetcode\\.com$'
AND mail like BINARY '%@leetcode.com';