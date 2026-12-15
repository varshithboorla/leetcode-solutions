# Write your MySQL query statement below
select employee_id,department_id from Employee
where (employee_id,department_id) in (
    select if(count(employee_id)=1,employee_id,null),if(count(employee_id)=1,department_id,null) from Employee
    group by employee_id 
) or (employee_id,department_id) in (
    select employee_id,department_id from Employee
    where primary_flag = 'Y'
);