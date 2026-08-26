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

/* code help sql 51 q

-- =========================================
-- WORKER TABLE
-- =========================================

CREATE TABLE Worker (
    WORKER_ID INT NOT NULL PRIMARY KEY,
    FIRST_NAME VARCHAR(25),
    LAST_NAME VARCHAR(25),
    SALARY INT,
    JOINING_DATE TIMESTAMP,
    DEPARTMENT VARCHAR(25)
);

INSERT INTO Worker 
    (WORKER_ID, FIRST_NAME, LAST_NAME, SALARY, JOINING_DATE, DEPARTMENT) 
VALUES
    (1, 'Monika', 'Arora', 100000, '2014-02-20 09:00:00', 'HR'),
    (2, 'Niharika', 'Verma', 80000, '2014-06-11 09:00:00', 'Admin'),
    (3, 'Vishal', 'Singhal', 300000, '2014-02-20 09:00:00', 'HR'),
    (4, 'Amitabh', 'Singh', 500000, '2014-02-20 09:00:00', 'Admin'),
    (5, 'Vivek', 'Bhati', 500000, '2014-06-11 09:00:00', 'Admin'),
    (6, 'Vipul', 'Diwan', 200000, '2014-06-11 09:00:00', 'Account'),
    (7, 'Satish', 'Kumar', 75000, '2014-01-20 09:00:00', 'Account'),
    (8, 'Geetika', 'Chauhan', 90000, '2014-04-11 09:00:00', 'Admin');


-- =========================================
-- BONUS TABLE
-- =========================================

CREATE TABLE Bonus (
    WORKER_REF_ID INT,
    BONUS_AMOUNT INT,
    BONUS_DATE TIMESTAMP,

    FOREIGN KEY (WORKER_REF_ID)
        REFERENCES Worker(WORKER_ID)
        ON DELETE CASCADE
);

INSERT INTO Bonus 
    (WORKER_REF_ID, BONUS_AMOUNT, BONUS_DATE) 
VALUES
    (1, 5000, '2016-02-20'),
    (2, 3000, '2016-06-11'),
    (3, 4000, '2016-02-20'),
    (1, 4500, '2016-02-20'),
    (2, 3500, '2016-06-11');


-- =========================================
-- TITLE TABLE
-- =========================================

CREATE TABLE Title (
    WORKER_REF_ID INT,
    WORKER_TITLE VARCHAR(25),
    AFFECTED_FROM TIMESTAMP,

    FOREIGN KEY (WORKER_REF_ID)
        REFERENCES Worker(WORKER_ID)
        ON DELETE CASCADE
);

INSERT INTO Title 
    (WORKER_REF_ID, WORKER_TITLE, AFFECTED_FROM) 
VALUES
    (1, 'Manager', '2016-02-20 00:00:00'),
    (2, 'Executive', '2016-06-11 00:00:00'),
    (8, 'Executive', '2016-06-11 00:00:00'),
    (5, 'Manager', '2016-06-11 00:00:00'),
    (4, 'Asst. Manager', '2016-06-11 00:00:00'),
    (7, 'Executive', '2016-06-11 00:00:00'),
    (6, 'Lead', '2016-06-11 00:00:00'),
    (3, 'Lead', '2016-06-11 00:00:00'); 


 this is the table now questions

 select * from worker;

-- position of 'b' in first name col "Amitabh" from worker table
select POSITION('b' IN first_name) from worker where first_name='Amitabh';

--details of worker whose firstname contains 'a'
select * from worker where first_name like '%a%';

--details of worker joined in feb 2014
select * from worker where extract( year from joining_date)=2014 AND extract(month from joining_date)=02;

--query to show odd rows from table
select * from worker where worker_id%2<>0; --this also works as not equal to

-- to create copy from worker table
CREATE TABLE Worker_Copy AS
SELECT *
FROM Worker;

--if u want no data so
CREATE TABLE Worker_Copy AS
SELECT *
FROM Worker
WHERE 1 = 0;

--if u want ki sare constraint b aae, defaults etc

CREATE TABLE Worker_Copy (LIKE Worker INCLUDING ALL);
INSERT INTO Worker_Copy
SELECT *
FROM Worker;

-- current data and time?
select now();
select current_date;

-- 5th highest salary from table
select salary from worker w1 where 5=(select count(w2.salary) from worker w2 where w2.salary>=w1.salary);
--or
select * from worker order by salary desc limit 1 offset 4;

--select name who same same equal salary
select w1.first_name from worker w1 join worker w2 on w1.salary=w2.salary where w1.worker_id<>w2.worker_id;
--or
select first_name from worker where salary In (select salary from worker group by salary having count(salary)>1);
--or by correlated subqueries
SELECT *
FROM Worker w1
WHERE EXISTS (
    SELECT 1
    FROM Worker w2
    WHERE w2.SALARY = w1.SALARY
      AND w2.WORKER_ID <> w1.WORKER_ID
);


--second max salary
select max(salary) from worker where salary<(select max(salary) from worker);

--to show one row twice
select * from worker union all select * from worker;

--worker id jinko bonus ni milaa
select * from worker w1 left join bonus b2 on w1.worker_id=b2.worker_ref_id where b2.worker_ref_id is null;
--or
select w1.worker_id from worker w1 where w1.worker_id not in (select b.worker_ref_id from bonus b);
--or
select w1.worker_id from worker w1 except select w2.worker_ref_id from bonus w2;


--50% record
select * from worker where worker_id<=(select count(*)/2 from worker);
--or
select * from worker limit (select count(*)/2 from worker);

--select last record
select * from worker limit 1 offset (select count(*)-1 from worker);
--or
SELECT *
FROM Worker
ORDER BY WORKER_ID DESC
LIMIT 1;

--or
select * from worker where worker_id=(select max(worker_id) from worker);


--last 5 records from table
--either desc limit 5 or <=count(*)-5

--employees having highest salary each department
select w1.first_name, w2.maxi from worker w1 join (select department,max(salary) as maxi from worker group by department) w2 on w1.department=w2.department where w1.salary=w2.maxi;
--or
select w1.first_name,w1.salary from worker w1 where salary=(select max(salary) from worker w2 where w1.department=w2.department)


--3 max salary using correlated subquery:
select w1.first_name,w1.salary from worker w1 where 3>=(select count(w2.salary) from worker w2 where w2.salary>=w1.salary)

--3 min salary
select w1.first_name,w1.salary from worker w1 where 3>=(select count(w2.salary) from worker w2 where w2.salary<=w1.salary);

--last imp question
CREATE TABLE pairs (
    a INT,
    b INT
);

INSERT INTO pairs (a, b) VALUES
    (1, 2),
    (2, 4),
    (2, 1),
    (3, 2),
    (4, 2),
    (5, 6),
    (6, 5),
    (7, 8);

--return ki reverse pairs me ek pair gyb hojaeee
select * from pairs p except (select p1.a,p1.b from pairs p1 join pairs p2 on p1.a=p2.b where p1.a<p1.b AND p1.b=p2.a AND p1.a=p2.b);

--or
SELECT a, b
FROM pairs p1
where not EXISTS (
      SELECT 1
      FROM pairs p2
      WHERE p2.a = p1.b
        AND p2.b = p1.a
		AND a<b
  );

 */