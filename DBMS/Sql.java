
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

character/string --> CHAR (n)...fixed length string pads with space used when otp fixed hi ho aisa kchh eg code char(5)
                     VARCHAR(n)...variable length string (limit n chars) eg email varchar(100)
                     TEXT....unlimited length string eg> bio TEXT

         
boolean --> isme 3 values hoskti h bss true, false, null ....eg is_active BOOLEAN

date and time --> DATE ..(only date 2025-07-05) eg dob DATE
                  TIME...(only time 14:30:00) eg login_time TIME
                  TIMESTAMP (date + time) created_at TIMESTAMP
                  TIMESTAMPTZ (with timezone) event_at timestamptz
                  INTERVAL (time diff) duration INTERVAL


NOW CONSTRAINTS:

PRIMARY KEY (not null + unique) --> uniquely identifies each row --> id SERIAL PRIMARY KEY
NOT NULL --> column must have a value --> name TEXT NOT NULL
UNIQUE --> no duplicate values allowed --> email TEXT UNIQUE
DEFAULT --> provides default value if none --> created_at TIMESTAMP default now()
CHECK--> validates values --> age INT CHECK(age>18)
FOREIGN KEY--> links one table to another --> user_id INT references user(id)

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
FROM products p
WHERE price = (
    SELECT MAX(price)
    FROM products
    WHERE category = p.category
);


or simply 
select name,category,price from products where price=(select max(price) from products);

5) show all unique categories in uppercase, sorted in descending order

SELECT DISTINCT UPPER(category) AS category
FROM products
ORDER BY category DESC;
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

7) add a constraint: alter table student add constraint age_check check(age>=0); //constraint kaa naam khud rkhnaa pdtaa h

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


NOW AB LGTEE H JOINS BHAI
 */

