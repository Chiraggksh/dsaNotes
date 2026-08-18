/* lc 570

select e.name from Employee e join(
    select managerId,count(*) from employee where managerId IS NOT NULL group by managerId having count(*)>=5
) m on e.id=m.managerId;

i wrote this but isse optimal phle join krloo and then do query thats it
select e1.name
from Employee e1
join Employee e2
on e1.id=e2.managerId group by e2.managerId having count(e2.managerId)>=5;
 */

