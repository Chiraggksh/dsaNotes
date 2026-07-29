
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

data and time --> DATE ..(only date 2025-07-05) eg dob DATE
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
 */