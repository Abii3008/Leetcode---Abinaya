-- Last updated: 19/12/2026, 22:10:17
# Write your MySQL query statement below
SELECT euni.unique_id,e.name
FROM Employees e
LEFT JOIN EmployeeUNI euni
ON e.id = euni.id;