# Write your MySQL query statement below
select employee_id,department_id from Employee
where primary_flag = 'Y'
or employee_id in (
    select if(count(employee_id)=1,employee_id,null) from Employee
    group by employee_id 
);