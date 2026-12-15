# Write your MySQL query statement below
select e1.employee_id,e1.name,count(case when e.reports_to=e1.employee_id then 1 end) as reports_count,Round(avg(case when e.reports_to=e1.employee_id then e.age end)) as average_age from Employees e
join Employees e1 on e.reports_to=e1.employee_id
group by e1.employee_id
order by e1.employee_id;