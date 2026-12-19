-- Last updated: 19/12/2026, 22:11:59
# Write your MySQL query statement below
select product_name,year,price
from Sales
left join product
on sales.product_id = product.product_id;