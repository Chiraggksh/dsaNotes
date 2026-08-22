/* SQL 50 brainstorm

lc 570

select e.name from Employee e join(
    select managerId,count(*) from employee where managerId IS NOT NULL group by managerId having count(*)>=5
) m on e.id=m.managerId;

i wrote this but isse optimal phle join krloo and then do query thats it
select e1.name
from Employee e1
join Employee e2
on e1.id=e2.managerId group by e2.managerId having count(e2.managerId)>=5;


lc 584:

sql usko return ni krta jisme null ho so explicitly btana pdegaa ki null hona chahieee

# Write your MySQL query statement below
select name from Customer where referee_id is null Or referee_id!=2;

approach 2 : # Write your MySQL query statement below
select name from Customer where IFNULL (referee_id,0) <> 2; //<> is !=

ifnull function hotaa h jo null ko replace krdetaa h 


lc 595:
---> select name, population, area from world where area>=3000000 or population>=25000000; isme orr ki jagah ap union bhi likhskte ho
 select name, population,area where area liaa UNION select again where population isse uska union lelegaaa.....

 --> length bhi hota h ek char_length bhi hota h ...length bytes me string length nikaalta h balki char_length returns length in character 
 */

