# Write your MySQL query statement below
select e.name from Employee e
inner join Employee e2 on e.id = e2.managerId
group by e.id,e.name
having count(*)>=5;