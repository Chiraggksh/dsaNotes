
/*
By the end, make sure you're comfortable with:

✅ SELECT
✅ WHERE
✅ ORDER BY
✅ GROUP BY
✅ HAVING
✅ LIMIT
✅ DISTINCT
✅ CRUD
✅ Constraints
✅ Primary Key
✅ Foreign Key
✅ Relationships
✅ INNER JOIN
✅ LEFT JOIN
✅ RIGHT JOIN
✅ SELF JOIN
✅ CROSS JOIN
✅ Aggregate Functions
✅ String Functions
✅ CASE
✅ Subqueries
✅ Views
✅ UNION
✅ INTERSECT
✅ EXCEPT/MINUS (depending on the SQL dialect)
✅ Procedures (basic understanding)
 */

/* basic understanding:

what is database?: collection of data jisko store, access, manage, delete, update eg notebook
stores data electronically, tables me store krlo....query lgate ho using sql to read, insert, update, deletee and db ensures realiable, consisteny and secure

then rdbms? relational mtlb schema, tables (related to each other columns)...software jo store krta h in tables, relate and perform operations in them using sql
            -> tables (relations)...excel me store kroge na lakhs to search krna msuhkil hence db use krte h....
            -> relationship bw tables

            why postgres?: open source, features, complex queries, joins, acid, nosql, entreprise grade, highly extensible 

            sql vs nosql...sql is strcutred,tables, fixed schema uske software jse(pgsql, mysql, sqlite, oracle etc) and nosql me mongodb mee object form me store

Installation: postgres download...latest version,  u can also use it from shell...just enter and do pass and then \l to get all dbs

all about pg admin ki kya kya imp h: database (big container to store data)..u can create multiple dbs and each is isolated
                                     schema: folder ki trh socho...ek public schema default hota h usme multiple tables store hoti h: db -> schema -> tables
                                     tables: main place jahaa data is stored...rows and cols
                                     eg linked db me multiple schema: public (schema,post, connection,message), analytics ka algs schema, admin schema me tables and billing etc

BASIC CRUD OPERATIONS:

create database: create database new_db;
\l krke check krlenaa

if u want ki psotgres se hi kruga to u do query tool me b likhskte ho create database <name>

jis db me table bnanii h usse connect krlena....(by opening its query tool) or \c new_db;


now creating table:
create table students(
student_id INT ,
name char(50),
age INT,
grade char(1)
) inke sath datatype bhiii

insert values in them: insert into students (name, age, grade) values (x,y,z),(x,y,z) etcc
orrr columns ki value naa bhjo to simple insert into students values(x,y,z)

dkhoge ksee?: select * from students;....or select name from students;
jo valuesss ni dali hogiii usme null hojataaa h (we will learn ki kse null na ho)

select * from table where age=23 basiccc yee h

update?: u do by update, set and where keyword

update students set age=24 where name='akash';

delete? delete from students where name='anjali' single code krlenaaa double codes ni chlege....

important concept:
on delete cascade vs on delete null

referential constraint naam ki cheez hoti h: 
insert (value cant be added in child if not in parent)
delete (value cant be deleted jb tk child me value h)

on delete cascade and on delete set null is used in delete concept overcome
on delete cascade: isse child value b deleted
null: isse vo foregin key set null hojaegiii






ye sb sahi krre the janaaab however there are some problems:
-> u saw null values bhi ai,
-> values repeat bhi hori h jo unique honi chahie
-> wrong data type valuesss

 */

/* appropriate data types and constraints

data types:

numeric -->  SMALLINT (2 bytes integer..-32,768 to 32,767) age SMALLINT
             INTEGER or INT (4 bytes integer...-2B to 2B) quantity INT
             BIGINT (8 bytes integer)...views BIGINT
             DECIMAL(p,s)/ NUMERIC(p,s)....(exact precision)...price numeric(8,2) means max 8 digit inc points and 2 decimal
             REAL (4 bytes floating point) eg..rating REAL
             DOUBLE PRECISION (8 byte floating point) accuracy DOUBLE PRECISION
             SERIAL (auto increment integer) id SERIAL PRIMARY KEY 
             blob: for audio/video file into bytes so that quality maintained
             if i do tinyint unsigned ...to vse to iski value (-128 to 128) hoti h butt now then iski value bdh jaegiii 256 tk hojaegiii

character/string --> CHAR (n)...fixed length string pads with space used when otp fixed hi ho aisa kchh eg code char(5)
                     VARCHAR(n)...variable length string (limit n chars) eg email varchar(100)
                     TEXT....unlimited length string eg> bio TEXT

         
boolean --> isme 3 values hoskti h bss true, false, null ....eg is_active BOOLEAN

date and time --> DATE ..(only date 2025-07-05) eg dob DATE
                  TIME...(only time 14:30:00) eg login_time TIME
                  TIMESTAMP (date + time) created_at TIMESTAMP
                  TIMESTAMPTZ (with timezone) event_at timestamptz
                  INTERVAL (time diff) duration INTERVAL
                  enum: one of fixed option
                  set: one or many of present values


NOW CONSTRAINTS:

PRIMARY KEY (not null + unique) --> uniquely identifies each row --> id SERIAL PRIMARY KEY
NOT NULL --> column must have a value --> name TEXT NOT NULL
UNIQUE --> no duplicate values allowed --> email TEXT UNIQUE
DEFAULT --> provides default value if none --> created_at TIMESTAMP default now()
CHECK--> validates values --> age INT CHECK(age>18)
FOREIGN KEY--> links one table to another --> user_id INT references user(id)


in table jb aap primarykey ya foreign key bnare ho tb aisa bhi krrskte ho ap ki id int primary key orr sb likhne k bdd end me primary key(id) or foreign key(id) something like that

u can also have 2 or more constraints in a column

assigment: flipkart_db bnaya and ye code likhaa

create table products(
product_id serial PRIMARY KEY,
name varchar(100) NOT NULL,
sku_code char(8) UNIQUE NOT NULL,
price numeric(10,2) check(price>=0),
stock_quantity INT default 0 check(stock_quantity>=0),
is_available BOOLEAN default TRUE,
category TEXT NOT NULL,
added_on DATE default CURRENT_DATE,
last_update TIMESTAMP default NOW()
);


INSERT INTO products (name, sku_code, price , stock_quantity, is_available, category)
VALUES
('Wireless Mouse', 'WM123456', 699.99, 50, TRUE, 'Electronics'),
('Bluetooth Speaker', 'BS234567', 1499.00, 30, TRUE, 'Electronics'),
('Laptop Stand', 'LS345678', 799.50, 20, TRUE, 'Accessories'),
('USB-C Hub', 'UC456789', 1299.99, 15, TRUE, 'Accessories'),
('Notebook', 'NB567890', 99.99, 100, TRUE, 'Stationery'),
('Pen Set', 'PS678901', 199.00, 200, TRUE, 'Stationery'),
('Coffee Mug', 'CM789012', 299.00, 75, TRUE, 'Home & Kitchen'),
('LED Desk Lamp', 'DL890123', 899.00, 40, TRUE, 'Home & Kitchen'),
('Yoga Mat', 'YM901234', 499.00, 25, TRUE, 'Fitness'),
('Water Bottle', 'WB012345', 349.00, 60, TRUE, 'Fitness');

select * from products;


however isse acha to hojata h db clean hojata h but some problems:
-> serial use krre ho to khudse value mtt dalna insert k time bht dikkate ati h, for eg ek brr insert krdia 1 khudse now agli brr serial ka use krke socho ki insert ni krta normal hojaega to vo 1 se hi shuru hoga hence dikkt
   
   or u could have done this --> serial counter ko 0 ki jagah last recent krdo tbhi solve ho paegaa
   select last_value from products_product_id_seq;
   select setval('products_producst_id_seq', (select max(product_id) from products));

-> skucode zruri nii hmara 8 codes kaa hoee  iske lie definition me check(char_length(sku_code)=8)

-> price me $ ya ruppees lgana ya comma lgana
-> providing wrong data typess

    
 */

/* types of commands in sql

ddl: create table, alter, drop table, truncaate (remove all tuples table structure but no data), rename
drl/dql (retrieval/query): select
dml: crud
dcl (data control language: authorisation provide krnaa) : grant -> access priviledge to db
                              revoke -> revoke user priviledge
tcl (transaction control language) : start transaction, commit (apply all changes and end transaction), rollback(discard changes and end transaction), savepoint (commit within steps)
 */

/* clauses, operators and aggregation functions --> most imp

bhai isime pooche jate h query extraction k questions  

clauses: mainly used for quering data and building blocks h 
    eg
    select -> choose which columns to display
    from -> konsi table
    where -> condition kya hogi
    group by-> group rows for aggregation
    having -> filter aggregated groups (after group by)
    order by -> sorting in ascending or descending
    limit-> limit number of rows returned
    as -> rename columns or tables temporary (aliasing)
    distinct -> return unique values

q1) show name and price of all products
select name,price from products;

q2) show all products where category is electronics
select * from products where category='Electronics';

3) group products by category show each category once
bhaii isme learning yee h ki if u are doing group wise to tu ese ni krrskta ki sb kch nikaal de..apna group by category krega and then 
u can just select what has been grouped by yaa fir koi aggregation function jse max,count etc lgaa skta h u cant retrieve all records

-> select category from products GROUP BY category;

4) show categories that have more than 1 product (after group by)
select category from products GROUP BY category having count(*)>=2;

5) show all sorted by price in ascending order
 select price from products order by  price; for ascending (can also be order by name)
select price from products order by  price desc;

6) show only first 3 products from table
select * from products limit 3;

7) show product name as "Item_name" and price as "Item_price"
select name as Item_name, price as item_price from products;

8) show all unique categories from products
 select distinct category from products;

CLAUSES WITh OPERATORS and aggregation functions:

some operators:

comparison(=,!=,<,>,<=,>=)
eg. sbhi where clause mee ya price ko compare krne mee bht kaam aara tha yee

range (between)
eg. select * from products where price BETWEEN 200 AND 500; yaa fir and operator and comparison se bhi

set (in)
eg. select * from products where category in ('Electronics', 'Fitness'); agar in naa hota na bhaii to OR operator brr br lgana pdtaa hence too long query

pattern (like)
eg. select * from products where sku_code LIKE 'W%'; 
// or %123%, %W if second letter b to _b%

logical (and, or, not)
eg. select * from products where price<1000 AND category='Electronics';


ALL AGGREGATION FUNCTIONS:
they are basically used to summarise data: to get all insights (major used in group by)

count(), sum, avg, min, max, round(avg(price),2)

assignment test 2:

1) display name, price of cheapest product in entire table

1st way-> select name,price from products order by price limit 1;

2nd way-> select name,price from products where price = (select min(price) from products);

3rd way-> select name,price from products order by price fetch first 1 row only;


2) avg price of products that belong to home and kitchen or fitness category

select round(avg(price),2) from products where category IN ('Home and Kitchen', 'Fitness');


3) show product name and stock quantity where product is available, stock more than 50, and price not 299
select name, stock_quantity from products where is_available='true' AND stock_quantity>50 AND price != 299;

4) find most expensive product(name and price)
SELECT category, name, price
FROM products 
WHERE price = (
    SELECT MAX(price)
    FROM products
);


or simply 
select name,category,price from products where price=(select max(price) from products);

5) show all unique categories in uppercase, sorted in descending order

SELECT DISTINCT UPPER(category) AS category
FROM products
ORDER BY category DESC;

6) to show all the tables in the db:
select table_name from information_schema.tables where table_schema='public';
*/

/* STRING functions

jb strings me manipulate krna ho replace, remove etc

-> upper(name), lower(name), length(name)

substring: select substring("Brother in arms", 1,7); //Brother aegaa and IN krna ho to 13,2
use where?:

-> if sku_code start 2 extract.....select name, substring(sku_code,1,2) from products;

-> left and right same as substring: select name, left(sku_code,2) //hmesha se left 1 se and same right(name,3);  last se 3

-> concat (category1,' ',category2,' ',sku_code) isme mjhe brr brr space declare krna pdraa h 
-> concat_ws(' ', name, category, sku_code) yee bhi same chlegaaa

-> trim and replace.....trim()
-> replace: if i want sare skucode ke 2 latters gg hojaee too u can replace them select name, replace(sku_code,left(sku_code,2),'GG') from products;

replace if data alr prsent to vo hojaega replace if not present to vo insert hoajegaaaa thatss itt 
ek orr hota h if u want to replace whole tuple then

replace into students values (pkey, value) isse vo sbb reaplce hojaegaa ismee
or replace into students set id=123,cname- ;

replace vs update? replace if not present it inserts, while update doesnt do anything
 */

/* ALTER and CASES

abhi tk we were working with existing data...but now we are working on DDL
to change constraints? to add column yaa column name new or remove a constraint, change datatype or rename table everythinggg
rename, datatype etcc sbbb

(to get description of table in shell u can do \d students;)

1) to add new column:
 alter table students add column email varchar(20);

2) to delete column
alter table students drop column email

3) rename column: alter table student rename column name to full_name;

4) to change datatype: alter table student alter column age type smallint;

5) set a default value: alter table students alter column age set default 18;

6) if remove a default value: alter table students alter column age drop default;

7) add a constraint: alter table student add constraint age_check check(age>=0); 
more eg:

ALTER TABLE student
ADD CONSTRAINT pk_student PRIMARY KEY (age);

ALTER TABLE student
ADD CONSTRAINT unique_age
UNIQUE (age);

//constraint kaa naam khud rkhnaa pdtaa h
note here that here mne alter column ni use kiaa kyuki vo sirf column ki property change krne k kaam aata h,
if i want ki normal usee ho cheezo kaa constraint aae to constraint ka naam dalo and define kro as simple as that 

8) drop constraint: alter table students drop constraint age_check;

9) rename table: alter table students rename to school_students;


CASES:

useee in query...conditional expresssion like if-else alg alg condition p query
use case: custom column, categorise data, replace values, handle nulls / missing values, to simplify complex logic

basic syntax

select
 column1,
 CASE
  when condition1 then result1
  when condition2 then result2
  else default_result
 END AS new_column_name;
from table_name

thats itt: first and last line as always same 

qs: price_tag custom column bnaoo jo 1000 se zyada price huaa to expensive btae, 500-1000 to moderate and else cheap

code:
select name,price,
CASE when (price>1000) then 'Expensive'
     when (price between 500 AND 1000) then 'Moderate'
	 else 'Cheap'
END AS price_tag
from products;

bhaii yee na table ka hissa ni hotaa bss ek snapshot hotaa h
what iff table mee add krni ho? to alter lgao, null values and then add it in that

name new column by alter --> update that column using case scenario

alter table products add column price_tag TEXT;

update products set price_tag=
CASE when (price>1000) then 'Expensive'
     when(price between 500 AND 1000) then 'Moderate'
	 when (price<500) then 'Cheap'
END;


 */

/* RElationships and JOINS

rdbms me tabless linked hoti h, bht sari tables hotii h so u join
instead of repeating same data hum split krlete h taki messy naa hoee.....

3 types: 1-1, 1-many, many-many

1 to 1 :jse 2 table h students (student_id,name) and student profile(student_id,address,pno) so student me u can join and can use it

1 to many...ki same primary key kee dusri table me multiple things (rows) aari hoo...duplicate elements ki ek student is connected to many rows in other table

many to many: u dont directly connect 2 - u make juntion table u just break into conjuctions and usse two 1 to many bnatee hoo


ONE TO ONE MAIN EG
create 2 tables in new db -> ek me sirf rollno and name and dusri me apna student profile (id,age,address,phone)

now u can easily connect....them
relationship setup hota h hmesha primary key and foregin key ke sathhh so usko alter krke foreign key bnadooo

alter table student_profile add constraint fk_student_id foreign key (student_id) references students(student_id);
then aapko joins usee krna hotaa h

basic join eg:

select 
  s.student_id,
  s.name,
  sp.adress,
  sp.age,
  sp.phone

From student s 
JOIN student_profile sp
ON s.student_id=sp.student_id;

zyaadatrr used in one to many

one to many:
student table(id,name) and marks (markid,student_id,subject,marks,) and foreign key bnadi foreign key (student_id) references student(student_id)

CREATE TABLE students (
  student_id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL
);

CREATE TABLE marks (
  mark_id SERIAL PRIMARY KEY,
  student_id INT,
  subject VARCHAR(50),
  marks INT,
  FOREIGN KEY (student_id) REFERENCES students(student_id)
);

INSERT INTO students (name)
VALUES ('Akarsh Vyas'), ('Simran Mehta'), ('Rohan Gupta');

INSERT INTO marks (student_id, subject, marks)
VALUES
(1, 'English', 85), (1, 'Math', 89), (1, 'Science', 92),
(2, 'English', 80), (2, 'Math', 75), (2, 'Science', 78),
(3, 'English', 72), (3, 'Math', 70), (3, 'Science', 74);


NOW AB LGTEE H JOINS BHAI

helps in joining..eg student table has id,name and marks table has id,subject, marks to aap isse btaskte ho ki chirag ne is subject me itne marks liee
why? to merge related data, and get info from all

inner join: returns only matching rows in both tables
left join: returns all rows in left table even if no match in right
right join: returns all rows from right table even if no match in left table
full join: returns all rows from both, fills null...in mysql it is done with left join union right join
cross join: returns cartesian product (every combination) every possible combination
self join: joining table with itself....jb same table ki rows usi ke table ke rows ko connect krtii hoo....
natural join: automatically finds column having same name and joins using them (not used that often)


inner join syntax:
select columns from table1 join table2 on table1.common_column=table2.common_column;
select s.name,m.subject,m.marks from students s join marks m on s.student_id=m.student_id where name='Simran Mehta;


left join: socho kisi student nee ppr hi ni diaa and u want to see that as well...inner join sirf matching degaa but what if u want ki left join chahieee
left table ko jodd do puree bss uski values null hojaeee.....

note: agar ap marks table me kch new valuee add krnee jaoge na chahe vo students me h bhi yaa ni to vo error degaa ki bhaii primary key mee to kchni h how u are putting values islie thoda dkh daakh kee krna hota h 
      as fk ki value pk me exist ni krtii.....

      same full join

and now u can do cross join usme on k aagee vala maal paani ni lgtaaa bss all possible rows 



self join:

suppose table kch esi hotii

emp_id	name	manager_id
1	Rahul	NULL
2	Priya	1
3	Aman	1
4	Neha	2

Rahul
├── Priya
│   └── Neha
└── Aman

manager id points to other emplyeee

code: 

SELECT
    e.name AS employee,
    m.name AS manager
FROM employees e
LEFT JOIN employees m
ON e.manager_id = m.emp_id;

more eg:
INSERT INTO employees (emp_id, emp_name, job_role, salary, manager_id)
VALUES
(1, 'Rahul', 'CEO', 150000, NULL),
(2, 'Amit', 'Manager', 100000, 1),
(3, 'Priya', 'Manager', 100000, 1),
(4, 'Rohan', 'Developer', 70000, 2),
(5, 'Neha', 'Developer', 75000, 2),
(6, 'Arjun', 'Developer', 65000, 3),
(7, 'Simran', 'Tester', 60000, 3);


to get employee and manager name: select e.emp_name as Employee_Name, m.emp_name as Manager_Name from employees e join employees m on e.emp_id=m.manager_id;

on zruri ni ki = hi ho u can have <,>,<> etcc
= means equi join


eg of non equi join

Example:

employees
name	salary
Rahul	50000
Priya	70000

salary_grades
grade	min_salary	max_salary
A	60000	100000
B	40000	59999

SELECT e.name, e.salary, s.grade
FROM employees e
JOIN salary_grades s
ON e.salary BETWEEN s.min_salary AND s.max_salary; 
this will be code

u can also have multiple joins + 

 */

/* joins practice test 1

CREATE TABLE employees (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50),
    dept_id INT,
    salary INT
);

INSERT INTO employees (emp_id, emp_name, dept_id, salary) VALUES
(1, 'Rahul', 101, 50000),
(2, 'Priya', 102, 60000),
(3, 'Aman', 101, 55000),
(4, 'Neha', 103, 70000),
(5, 'Rohit', NULL, 45000),
(6, 'Sneha', 104, 65000);


CREATE TABLE departments (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50),
    location VARCHAR(50)
);

INSERT INTO departments (dept_id, dept_name, location) VALUES
(101, 'Engineering', 'Delhi'),
(102, 'HR', 'Mumbai'),
(103, 'Finance', 'Bangalore'),
(105, 'Marketing', 'Pune'),
(106, 'Sales', 'Chennai');


now qs:

1) select name and department
select e.emp_name, d.dept_name from employees e JOIN departments d on e.dept_id=d.dept_id;

2) Employees earning more than their department average

select e.emp_name, e.salary, e.dept_id from employees e JOIN (
       select dept_id, avg(salary) as avg_salary from employees
	   group by dept_id
) d 
on e.dept_id=d.dept_id
where e.salary>d.avg_salary;

another option: correlated subquery
SELECT e.emp_id, e.emp_name, e.dept_id, e.salary
FROM employees e
WHERE e.salary > (
    SELECT AVG(e2.salary)
    FROM employees e2
    WHERE e2.dept_id = e.dept_id
);

3) majorly used when group by krke bht sari cheeze nikaalni ho
for eg: if asked normally find duplicate department assignments to hotaa

SELECT dept_id, COUNT(*) AS employee_count
FROM employees
WHERE dept_id IS NOT NULL
GROUP BY dept_id
HAVING COUNT(*) > 1;

if qs: show actual employees who share a department

then

select e.emp_name, e.salary from employees e
JOIN (
 select dept_id, count(*) from employees
 group by dept_id
 having count(*)>1
) d 
on e.dept_id=d.dept_id;

4) employeed who belong to same department as rahull

SELECT e.emp_id, e.emp_name, e.dept_id
FROM employees e
WHERE e.dept_id = (
    SELECT dept_id
    FROM employees
    WHERE emp_name = 'Rahul'
);

 */

/* joins practice test 2

have both tables: and these are questions

CREATE TABLE products (
  product_id INT PRIMARY KEY,
  product_name VARCHAR(100),
  category TEXT,
  price NUMERIC(10,2),
  stock_quantity INT,
  is_available BOOLEAN,
  added_on DATE
);

CREATE TABLE orders (
  order_id INT PRIMARY KEY,
  product_id INT,
  quantity INT,
  order_date DATE,
  customer_name VARCHAR(50),
  payment_method VARCHAR(50),
  CONSTRAINT fk_product FOREIGN KEY (product_id)
  REFERENCES products(product_id) ON DELETE   
);


Q1. Show each order along with the product name and price.
select o.*,p.product_name,p.price from orders o left join products p on o.product_id=p.product_id;

Q2. Show all products even if they were never ordered.
select p.product_name,p.price,o.product_id from orders o right join products p on o.product_id=p.product_id;

Q3. Show orders for only ‘Electronics’ category.
select p.category,p.product_name,p.price,o.product_id,o.order_date,o.customer_name from products p join orders o on o.product_id=p.product_id where p.category='Electronics';

Q4. List all orders sorted by product price (high to low).
select p.category,p.product_name,p.price,o.* from products p join orders o on o.product_id=p.product_id order by p.price desc;

Q5. Show number of orders placed for each product.
select p.product_name, o.quantity from products p join orders o on o.product_id=p.product_id;

Q6. Show total revenue earned per product.
select p.product_name, (o.quantity*p.price) as total from products p join orders o on o.product_id=p.product_id;

Q7. Show products where total order revenue > ₹2000.
select p.product_name, (o.quantity*p.price) as total from products p join orders o on o.product_id=p.product_id where (o.quantity*p.price)>2000;

Q8. Show unique customers who ordered ‘Fitness’ products.
select distinct o.customer_name from orders o join products p on o.product_id=p.product_id where p.category='Fitness';
 */

/* many to many relationship

isme koi concept ni hota primary key and foreign key ka: one row in table a can be linked to many rows in table b, and one row in table b can be linked to many rows in table a
so we create junction....bnate h 

table bnaiii 2 : names of student with id (pk) and 2nd table....
                 courses ki with id and name
now ab koiii relation ni h in sbmee.....
so we will make junction table.....usme student_id and course id and primary key(s_id,c_id) //composite pk, foreign key dono bnadooo.... foreign key(s_id) references....

values daalogee (1,101) (2,101) etc....
aap simple si btt h bhaii aap teeno ko join krtee ho...and then apnaa 

CREATE TABLE students (
  student_id INT PRIMARY KEY,
  student_name VARCHAR(100)
);

CREATE TABLE courses (
  course_id INT PRIMARY KEY,
  course_name VARCHAR(100)
);

suppose yee tables bnai hui and u have to find every student with its course name lets tryyy but waitt bhaii isme too naa tooo koi course _id linked h ya na foreign key h so how
now we will make junction table 

create table junction(
student_id int,
course_id int,
primary key(student_id,course_id),
foreign key(course_id) references courses(course_id),
foreign key(student_id) references students(student_id)
)

insert into junction values(101,1),(101,3),(101,6),(102,1),(102,2),(102,3),(103,4),(103,5),(103,6),(104,1),(104,2),(104,3),(105,4),(105,6);

now junction table bngyii now we can execute query

select s.student_name, c.course_name from junction j join students s on j.student_id=s.student_id join courses c on j.course_id=c.course_id;
 
this will be our query huihuihui gooood mainly multiple joinss leeskte hoooo
 */

/* views and procedures -- last thinggg

if big data, u dont want to share everything so it acts as saved query typeee
virtual table bnate ho based on sql query...can be shared

save long queries, reuse logic, no need brr br joins, abstraction

syntax:

create view view_name AS
and then select from where puri cheezeee.....

postgres ke views me store hoskta h..virtual tablee hojata h 

now u can do select * from fitness_items;
thats itt fitness_item is a view


alter view view_name as select ....... aage same code

drop view if exists view_name

drop view bhi krskte ho

replace view view_name as ...new name


now procedures:
block of sql code: jo series of operations krta h...select, insert, update...and stored in db....
something like functions in programming....brr brr call bhi krrskte ho without rewriting logic

reusability, security, faster execution, encapsulation done, multistep operations

syntax:

create procedure <procedure_name>(param1 datatype, param2 datatype)
language plpgsql
as $$
begin
  ---your logic
end;
$$;


CALL procedure_name(value1,value2);



Q create procedure for adding new products in db

CREATE PROCEDURE add_product(
    p_name VARCHAR,
    p_sku CHAR(8),
    p_price NUMERIC,
    p_qty INT,
    p_category TEXT
)
LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO products(name, sku_code, price, stock_quantity, category)
    VALUES (p_name, p_sku, p_price, p_qty, p_category);

    RAISE NOTICE 'Product added successfully!';
END;
$$;

 */

/* set operations in sql

set me unique values hoti h so union (duplicate ek brr), intersection, minus

joins horizontally use hote h but sets are used vertically....suppose 2 tables h with same columns so u will retrive them 
select * from table 1 union select * from table 2;

set operations combine 2 or more select statements

join vs union?: 
full join mee colms bdh jaegeee.....vs union me vertically add hojaegee
matching col p btt krteee h .....vs select p work
diff datatype vss same datatype honaa chahiee
combines result hor vs vertically 


intersect: 2 tables me select statement but usme intersection ana chahieee bss and it chcks common row fully not ki sirf ek column hora h aisa kch
           intersect ni chlta so we will emulate
           select distinct id from t1 inner join t2 using (id)


except: t1-(t1 intersect t2) slect id from t1 left join t2 using (id) where t2.id is null


gpt learning: set operations helps to combine result set

main:
union : combine results and remove duplicates
union all : combine results and keep duplicates
intersect : common
except: in first but not in second ko return


some rules: both select queries shd have same type and name of column tbhi to add krrpaoge,
 */

/* subqueries in sql

subqueries are alternate way to joinss bhaiii....query k andrr queryyyy outer and inner outer depends on inner

jse eg deta hu :
if u write
select * from students where age>30 
iska alternate hogaa

select * from students where age in (select age from students where age>30) aisa kchhh

aap from k bd bhi daalskte ho new:select max(age) from (select * from table where name like "%a") as temp; as temp islie kiaaa kyuki derived table h yeee

correlated subquery: jb inner query b outer query see data leri ho, corealted ho
eg: select 3rd oldest employeee then
bhaii besttt cheezzz h

select * from students e1 where 3=(select count(e2.age) from students e2 where e2.age>=e1.age)

joins vs subqueries
faster vs slower
dbms p calculation vs aap kroge aapke code p develop
complex vs easy to understand
diff when more tables vs easy


gpt gyaaan:

scaler subquery: same vahi jo ek value dee bss jse
SELECT name, salary
FROM employees
WHERE salary = (
    SELECT MAX(salary)
    FROM employees
);

Q find second highest salary
SELECT MAX(salary)
FROM employees
WHERE salary < (
    SELECT MAX(salary)
    FROM employees
);

SELECT ...
FROM table
WHERE column IN (
    SELECT column
    FROM another_table
    WHERE condition
); most common syntax and u can also have not in 


Q Find employees earning more than the average salary of their own department.
haa group by ki subquery b lgaaskte h but one more 
SELECT e.name, e.salary, e.department
FROM employees e
WHERE e.salary > (
    SELECT AVG(e2.salary)
    FROM employees e2
    WHERE e2.department = e.department
);


subquery can also be used in from:


subqyery vs join
if q find employees belong to it department

SELECT name
FROM employees
WHERE department_id IN (
    SELECT id
    FROM departments
    WHERE department_name = 'IT'
);

or 

SELECT e.name
FROM employees e
JOIN departments d
ON e.department_id = d.id
WHERE d.department_name = 'IT';

 */

/* some interview questions learning:

--> order of execution right to left
 --> kya select krr skte without from? : yes dual table use krrskte h without refering userdefined table
     eg select 55+11, select now(), select ucase('Chirag')

--> can we use inner join without join keyword? yess select * from left table, right table where lefttable.id=righttable.id aisa bhi krrskte hoo

 */