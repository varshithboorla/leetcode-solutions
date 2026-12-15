# Write your MySQL query statement below
select e1.employee_id,e1.name,count(e1.employee_id) as reports_count,Round(avg(e.age)) as average_age from Employees e
join Employees e1 on e.reports_to=e1.employee_id
group by e1.employee_id
order by e1.employee_id;