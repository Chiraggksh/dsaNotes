
/* lec 1: what is dbms

jo b info h usko bytes/bits hence collection of bits/bytes is data , it is raw, unorganised
image is also collection of bytes.....2 types quantitative/qualitative

memory me bits/bytes me hooo uska khudka koi meaning ni hota, dbms ek meaning deta h: process krega, meaning nikaalega and hence converted to information
fir information leene k bdd stakeholders decision making krtee h
tbhi kehte h data is the new currency

data vs information
raw vs organised
context less vs context rich

database? electronic jaha data store, easy access, managed, updated
dbms? to use data to access data: all crud methods, set of programs, schema bnana, manage krnaa
                                  in sbhi methods ke set of programs dbms me hote h 
                                  primary goal: store/retrieve efficiently 

dbms is like interface bw db and user
haa mysql mee both hojate h data b bnjata h and access b hojata h

but doubt ata h why are we making complexx hmpe h to file system, aisa software kyu bnaeeee
complex isliee kyuki file system slow, sequential access inefficient

problems in file system:
1) data redundancy and inconsistency hoskti ki ek jagah change to dusri jagah outdated hojaegiii
2) accessing me problem
3) data isolation dikkt sb alg format mee hore h
4) data integrity: checks me hrktee new constraint aai to dikkt hojaegiii brr brr check kroww
5) atomicity: transactions like one shot hogi yaa ni hogi like pesee in bank
6) security problems
7) concurrent access anomalies (phone or debit card se maintain kisko cater kru)

isi vjhsee advantages of dbms
 */

/* lec 2: architecture and role of dba

we know the concept of abstraction....heinaa ki bss main main cheez rkho underlying concept se mjhe koi lena dena nii h
same cheez dbms me hotii h

purpose: provide data ka abstract view bss 
         eg: hrr user ko alg alg view chahiee data ka: kisiko kch cols, kisiko kch orr columnss 

to simplify interaction.... abstraction hrr level p lgta h

main objective of 3 level architecture taki sbhi users ko personalised view milskee....db one time storedd

abstraction kia jata h 3 schema architecture:

1) physical level/internal level: data stored ksee h (picture is stored as collection of bytes, compression lgadii rle but mjhe kya)
                                  lowest level
                                  physical schema which describes physical storage structure jse kesi file lgegi, csv value hogi ya ksee store krogee etc etc
                                  eg: storage allocation, nary tree, data compression, encryption
                                  goal is algos jo efficiently daat ko access me help kreee


2) logical level/ conceptual level: what data, what cols (physical level p to yee sb string tha hence ni pta tha) and what relationship bw data....conceptual schema is used 
                                    user at logical level no need to know physical level 
                                    DBA (db administrator uses this) to decide what info to keep here....
                                    goal is ease to use
                                    fyda: physical data independence (store kse hogi change krdia tb b yeee change ni rhega same rhegaaa)

3) view level/ external level: highest level of abstraction...used by end users...diff for diff end users
                               view schema is used
                               subschema hote h for viewss isse security b miljati h from database
                               kis tarike ke user ko chahiee eg logistics, finance jisko jsa view chahiee vaisaa bhzdooo


WHAT IS DB INSTANCE?: at particular point of time, db mee kitne rows, kya cols, kya data h usko kehte h instance of db
schema generally change ni rehta, ha values change hoti rehti h

db schema (logical schema) me kya kya cheeze hoti h: attributes of table, consistency constraints (jse name not null aisa kchh), relationships kya h bw tables
                                                     logical schema most imp ki usi k basis p application bntii h aage  

data models: logical level p db design kse hoga, kya kyaa data hoga, conceptual tool for describing data, relationships, semantics, consistency constraints
             eg:: ER model, relational model, object oriented model, object relational model etccc


database language: dbms bnadia to use krogee uske lie chahiee language:
            2 tarike ki language: schema define krne ke liee: DDL ye check krega constraints
                                  data dalne k lie/ manipulate or crud sarii/ retreive: DML all query language
ye 2ono alg alg lang ni hoti same hi hogi jsee apni pyaruu language SQL


how application access db?: aapka software?
aapne javascript me likhi but apka db to sql smjhta h to js ka function kse interact krega?
hence btt ati h interface ki: API hoti h application programming interface

JDBC is in java....ODBC api is in c++, mongoose is in js apnaa yee package ki trh jaegi query and vahi kaam krri hohiii

DBA kon hota h fir: kon accesss krra h, central control kinda of the data and who accesss those data all programs
                    roles: schema define, storage structure, access methods, authorisation, scehama and physical organisation modification, routine maintenance: periodic backup, upgrades, security patches
                    logical level p kaam krta h 

DBMS Application architecture: kse krhogee appp if koi software bnaate ho

client machine hoti h dusri hoti h server machine jispe actual db run krra h

T1 architecture: client, server, db teeno same machine p hoti h ek hi pc me....
                 eg jo b applciation bnate ho jse local host aap hi usee krre ho hence yee sb aapke computer p h janaab
                 eg sql me db server , sql client, and db data is same pc

T2 architecture: client machine query bhjte h and over the network JDBC/odbc query bhjree ho server p and server p db stored h aapkaaa

t3 architecure: large applications hoti h: client machine, application server WWW application
                client application server pe bhjegi request, then application server apka req krega db me 
                udhr se kch data aegaa and then usko modify vgra krkee aapko bhjtaa h client ko
                hence application server middleman bnjataaa h 
                db ko frontend se call ni krteee ap....www application me application
                fyda: scalability bnjati h many clients, distributed applications, data integrity maintained....constraints lgaskte ho server me hi taki db corrupt naa hoeee
                      security maintained tooo 


 */

 /* lect 3: ER MODEL

data model that works on conceptual model/ logical view...data ko describe krna, relation, constraints
un sbko visualise / dikhane k liee  is called er model

real world objects: unko bolte h entities in sbke hote h attributes...entity box mee and attributes circle me
in sbke attributes b limited hote h based on kya data chahiee and kitna chahie, zyada bulky bnana koi ni chahta,...sb jitna zruri h utna hi chahte h

entity property: inko uniquely identify kia jaa sktaaa h.....eg student ki student_id....unique attribute is called primary key, 
entity set: student jiske bht attributes hote h, isme dher sari values ati h...ek student would be entity and collection of all is called entity set
            entity and entity set used interchangably


attributes pta h, entity pta h now relationship

how entities are related to each other? kyuki vse to entities disjoint h naaa....
banking system me : customer , loan, account entity
relationship:

-> customer borrow loan
-> customer deposit account
-> customer places order etcc
-> student enroll course 
eseee hi sbki relationship hotiii h : denoted by diamond....so diamond joins 2 rectangular boxes

this sumarrises er model....
graphical rep of er model is er diagram boltee h.....blueprint of db

types of attributes and properties:
hrr attribute ki permitted value hoti h jse not null, domain, unique etccc aisaa sb constraints hotee h
this helps in making data consistent, retrieve krne me helpful taki corrupted entry naa hoe

types:

1) simple: orr divide ni krskte, jse account, roll no [normal circle]
2) composite: name into first name+ middle name....addresss into street,location,zip etccc....[ek circle se 3-4 circles, composite nesting too]
3) single valued: only 1 jse student id, loan number [single circle]
4) multi valued: more than 1 value phone num, insurance no etcc...limit b lgaaskte ho upper bound total kitne hoskte h [double circle]
5) derived: eg AGE from dob, loan age, [dotted]

ER model me null ka mtlb: bht values jse not application (kisika middle name naa hi ho), name unknown missing..not known jse salary abhi kisiko ni pta....yee sb depends on constraints

types of relationship:

strong relationship
weak relationship

isse phle strong entity, weak entity:
strong entity voo jo independent h jisko m unique attribute jo ki primary key h usse recognise krrpara hu
weak entity iska ultaa jo ki independent ni h...no primary key, dependent on strong entity for eg: loan and payment ki kiska kitna loan h and kitni payments bchi h krni

ab ek btt bta if loan ni hoga, to kya payment hogi? niii naa depends on loan na? hence that weak entity is bounded with 2 square....
payment attribute: paymentno..weak primary key....cant be unique identify

hence isko bolte h weak relation...2 diamonds
strong relationship me 2 strong entities hotiii h aisaa kchhh

DEGREE OF RELATION:
1 particular relation me kitni entities part leri h?

1) unary relation: ek hi participant: employee manages themselves
2) binary relation: eg student takes course
3) ternary relation: 3 entities: employee(emp_id (pk),name)
                                 job(title,job_id(pk),role)
                                 branch(branch name, branch_id (pk)) yeee teeno entities judi hui h one doamond se that is works onn

more common is binary


RELATIONSHIP CONSTRAINTS:

1) mapping cardinality: no of entities to which another entity can be related via relationship
  
eg:
   one to one: ek se ek hi rleated hogaaa eg citizen has aadhar card
   one to many: ek seee many linkedd.....eg person has vehicle
   many to one: sbhi ek se connected....eg nationality indian
   many to many: students ke alg alg courses


2) participation constraint: also called min cardinality constraint

   type 1: total participation: sari entity ek relationship se judi hui (mtlb if student and courses h to sare students has all courses....if sare studets to students ki lining double hogiii or customer and loan h to each loan ek customer ne to lia hi hoga hence 2 lines)
   type 2: us relationship me sari entity zruri ni part lee....vo single linee....eg customer ka relation loan se partial but loan ka relation is total participation
 
NOTE: weak entity always has total participation but strong entity may orr may not


EXTENDED ER FEATURES:
jse jse bda system bnaogee, complex hota rhegaa to normal refined db naa bna pae hence more concepts janne ki zrurt h taki or refined bnaa pae hmara db

1) specialisation:
eg person ke attribute hoge: contact, address, name
   yahi person kahi customer hoga, isikaa salary, profile and all ab isse bht redundancy b hojaegiii

   to aapne socha kyunaa entity ko break kruuu (db design krte krte)...common attribute ko yahi rehnee doo....but jo kch specialisation h usko algg krlooo
   employee entity, customer entity....sub groups me baant diaa....ab hme customer me b name,address,contact chahiee thaaa customer and employee mee
   but agar dono me daldia to redundancy ajaegiii

   to aap dusra tarika lgaoo specialisation:
   is-a relationship in ulta triangle super class and sub class (something like inheritance)
   to parent k attribute inherit kie jaegeee tosub classs

   now employee me b more specialisaiton: is-a hota h isme developer, hr, manager etcc...inke alg alg attributes special but parent k attribute b hogee hi

   this wholee is TOP DOWN APPROACH

   kyuki person p salary attribute ati jo ki sense hi ni bnara, redundancy....as certain attribute are for only some people
   we may need some etity subgroups that are distinct in some way with other entity
   it is splitting up entity based on functionality, need, features, speciality 

   eg vehicle is a car, suv, truck
      engineer is a cd, civil, mechanical sbke alg alg attributes etc


2) generalisation:
eg reverse of specialisation....bottom to up approach 
   kya ptaa pehlee design mne car se start kiaa...uske bdd dkhaa ki common entities overlap krri h 2-3 entities me to bdhia generalisation lgadowww
   taki redundancy naa aae...jb common hi h tooo


basically dono same hi h, same relation, bs farq h sochnee kaa....

now in all these: attribute inheritance to hota hi hota but participation inheritance also happpens....
                  uske child b parent k jitne b relation h sbme bhaagidari hogee
 

AGGREGATION:

er model jo hmne ternary pdha usme ek dikkt h: employee, job, branch linked to works on now want manager with combination of all these ki manager in teeno ko manage kregii
inko aggregate krna h....to kse show kroge?

sbse besttt manages relation bnadia with manager and then manages diamond ko linked with 3 entity ek ek krkee....but issr relation aaraa h
time b bhtt jaegaa....redundancy also included

kyuki maanger entity ek person not just manage person but job particular and branch
so best tarikaa in teeno ko ek entity manlo and then that entity linked to manages diamond

basically abstraction apply krdi, higher level entity and aggregation bnaadiaa
to show relationship among relationship
hence avoid redundancyyy


eg student attends semester er model....so now u want subjects but subject to student and semester alg alg hote h so u make it whole and then show relationship

STEPS TO MAKE ER DIAGRAM:
-> identify entity sets
-> identify their attributes and their types
-> entity set me kse relationship, cardinationality, degree, constraints

aap requirement specification krtee ho: 
eg banking system: banking system: branches (pkey)
                   bank: customers
                   customer: account, and loan
                   customer associated with banker
                   bank has employess
                   account has saving acc and current acc
                   loan originated by branch with payment schedule, loan>=1 etccc

entity set bnao: branch, customer, employee, saving acc, current acc, loan, payment (weak entity) as total with loan
                 saving and curr generalise to account (bottom up)

then find their attributes
branch: name (pk), city, assets, liabilities
customer: cus_id (pk), name, address (composite), number (multivalues), dob, age(Derived)
employee: id (pk), name, no, dependent name, service years, start date
saving account: accno, balance, rate, withdrawal limit
current acc: no, balance, per transaction charge, overdraft amount etc etc
generalised account me acc no, balance to uprr htjaegaa so that no redundancy
loan: loan number, amount
weak entity payment: payment no, date, amount

basically apni vahi common sense bnanii h jsee jsee dimaag boltaa jaara h

now we will make relationship:
customer and loan me? m:n and loan side se total participation
loan originated by branch? m:1 and loan side se total participation
loan and payment: payment side weak relationship, 1:n
customer deposit account: m:n
customer banker employee: n:1,
employeee maanged by employee: n:1, managed by 1

make yourself: delivery, university, insta db

jb kbhi b er diagram bnana ho: always remember: entity, attribute (type), relation (type, degree,contraints), extended one

   */

/* relational model:

esa model jisme entity ko table form me bnadete h, attributes are cols, 
hrr ek tuple represent one customer (set of all cols)

degree of table: kitne cols
cardinality: no of rows

jo b design hota h db: 2 steps hote h er model and then relational model (conceptual schema esa bnta h)...relational model then rdbms implement krta h 
jse sql, oracle,

to relation kse define hota h? vo hota h foreign key

table jo bnaii uski properties:
1) table ka unique name hona chahie
2) value atomic, cant be break further (single valued column)
3) name of each attribute shd be unique
4) tuple shd be unique also : taki redundancy naa ae
5) sequence of attribute no significance
6) sbhi table must follow integrity constraints: will talk later

keys in table: (attributes)
primary key: uniquely identify
super key: any permutation/combination of attributes jo each tuple ko uniquely identify krdeee.....can be null
candidate key: min subset jo ki uniqely bnadee, ki jo brr brr ara h usko htaa hi do, jse contact, customerid+contact, esee sari candidate.....cant be null keys hogi
primary key: out of candidate key, that has least no of attributes and one if same
alternate key: ck that is not pk
foregin key: ek foreign key dusri table ki primary key hoti h, used in relation
             jisme foreign key hoti h : usko bolte child/ referecning relation
             pk vali: parent/ referenced relation
             helps in cross reference
composite key: atleast 2 attributes milake pk bnri ho
compound key: pk formed using 2 fk
surrogate key: maanlo 2,3 tables h sbka alg alg way of showing primary key but jb aap mergee krre ho to system khrb hota dikhrha h,
               2 students might have same pk but u knww they are unique hence aap khudse new key bnate ho to uniquely identify them that is surrogate key

 
INTEGRITY CONSTRAINTS:?
CRUD operations to db me andrr integrity checks follow hote h taki database corrupt/ inconsistent naa hojaeee

jse: domain constraint: create krte time name me daldia integer, roll no me string aisa kch too aap phle hi constraints daalre ho...domain column ki ki bhaii ye domain h sirf int daal skteho taki integrity bni rhee this is called domain constraint, age check, business logic
     entity constraint: primary key can never be null, or pk hmesha honi hi chahiee
     referential constraint: insert constraint: ki value cant be inserted in child table, if not present in parent table
                             delete constraint: value cant be deleted if child me present h alr
                             isko tum dlete krrskte ho when deleting, delete fromm child table tooo
                             on delete cascade: jb aap table create krtee ho tbb define krteee ho iskooo
                             on delete null: yesss qosan foreign key can have null value....

KEY CONSTRAINTS:
1) not null: by default null hoskti thi, but ye dalne k bdd null ni rhegii bhaijiii....we enforce column
2) unique: ki value unique rheeee...other than primary key alsoo (jse username ko unique krnaa etc)
3) default: kchh default value if naa daali hoo kchh
4) check constraint: ki check krne k liee (domain constraint, limit value range)
5) primary key constraint: uniquely identify krana each tuple ko, pk not null and unique
6) foreign key constraint: ki keep relation bw 2 tables ...ye ek common attributeee hotaaa h cheezoo kaaa 2 table ko join krta h jooo


converting er to relational:

1) strong entity: individual tables, and individual attributes become column, same pk, foreign key assignment if any relationship
2) weak entity: 3 attributes to hoge hi hoge, but uske corresponding strong fk b honi chahiee jisko milane k bdd ek strong primary key bnskti h eg loan no+ payment no
3) single vale attribute: column ki trh
4) composite attribute : bnjaeegee multiple attributes, separate attribute: eg add_state, add_street, add_house etc etc
5) multi valued: 1 primary key......dependent col bbnalo, ye dimaag bolra hogaa but tu khud btaa agar same cheez ek bnde kee 3-4 dependent ho, ya 3-4 phone number ho....to tjhe values dobara brr brr likhni pdegiiii
               redundancy bdh jaegiii hence think in more logical terms kya best krega?
               sbhi multilvalued attribute ki new table bnalo: emp id_ dependent name....emp_id is foreign key isse fya ye hoga reference b hojaegaa and apnaa kaam b hojaegaa..... iski primary key hogii combination of foreign key and value
6) derived attribute: not considered in table, ye to khud hi nikaal doge
7) generalisation kse dikhaoge: 
    METHOD 1: higher entry table, and niche table and all jse jse sochaa....higher me account_id primary key, and uske child ke jo attributes hogee table me vo to aeyegee hi but sath sath unki primary key bhi parent ki primary key jo h vo rhegi hence one more column
    
    METHOD 2: parent table kyu bnauuu, seedha primary key aa to rahi hi h child me to parent ke baki bche jo attribute h vo b htakee seedha apna child me daaldeta hu jitne b h.....dono child me primary key ki zrurt b ni pdegii....
              problem in method 2: 1) overlapping generalisation.....bhaii agar soch savings and current dono account ho kisike to kse? aapko dono table child vali me phli btt values daalte rehna pdegaa and also values k sath sath and ek me update kri to dusre me b krni pdegi hence redundancy bdh jaegiii
              islie method 1 applicable moreeee
                                 2) if saving b ni h account, or current b ni h to kse daaloge? to vo b 2nd method se ni daal paogeee

8) aggregation kse dikhaoge: table kaa naam dedo aggregated entity and other entity ke beech jo relation h then sare entities h jo aggregated entity me sbki primary key and manager ki primary key....yee sb bnegee attributes
                             in sbko milake bnegii composite primary keyy us table ki

9) unary relationship kse dikhaoge: simple si btt: employee table me foreign key ki trhh join hojaegiii, ek orr attribute emp_mgr_id...jo ki usi table ki primary key h
   1 to 1: vahi new id jse partner married to married
   m to m: alg alg separate table course (id, table)....prereq(id, course_id) student id and course id ye dono milke bnegii primary key and dono key hi hogi foreign keyyy so that can be linked
 */

/* normalisation

taki redundancy naa hoee
ek cheez hoti h functional dependency: a->b a attribute determines b.....a ki value dedii to baaki attribute ki determine something like primary key
                                       a can be single attribute or set of attribute
                                       a is called determinant and b is called dependent
                                       basically mathematical dependency

eg emp_id-> name emp_id-> department aisaa kchh, primary key b hoskta h A orr candidate keyy also

types:
1) trivial fd: if a-> determine b...where b is subset of A......eg emp_id,name -> emp_id
               this is called trivial (obvious) ....more a->a, so b->b

2) non trivial fd: emp_id,name --> address btaaparee h....hence this b is not subset of a so this is non trivial FD

rules of FD: armstrongs axioms

1) reflexive: if y is subset of x so x can determine y....eg x=(a,b,c,d,e) and y=(a,b,c) so yesss x can determine y
2) augmentation: x->y h if....xz->yz to koi b attribute ko add krkeee b valid functional dependency hogiii
3) transitivity: if a->b, and b-> c then a->c alsooo


q: r(a,b,c,d,e) and a->b, a->c, cd->e, b->d, e->a 
then tell
bc->cd yesss valid
ec-> ac yess valid augmentaion
bd-> cd noooo validdd


q: r(a,b,c,d,e) and a->b, a->c, cd->e, b->d, e->a
can cd-> ac? yess valid transitivity....
    cd->a and cd-> c as subset soo cd-> ac

why normalisation:
to avoid redundancy in db, to not store redundant value
optimise krnaa taki km se kam 

what happen if redundant data:

) 3 anomalies introduce krtaa h : insertion : when certain data cant be added without other data, baaki values null set kregaa phle and then bdd me update krni pdegiii ...
                                              eg student table ho orr uska dept abhi setni hua to usko null kro orr bd me daalo
                                                         if new dept setup horaa h to, tb b ni krr paoge kyuki koi studenttt ni hogaa
                                   deletion : if mechanical ka student ek h sirf, usko htadiaa to puri branch hi htgyii....holiaa naas ...delete krne se imp info hi delete hogyiii
                                   updation/modification : maanlo hod change hgyeee cs dept kaa...to sari values me jake column me jake change krtee rho and all, multiple jagah changes krowww

to rectify, we optimise data and the way is normalisation: db ka size bdh jata h, optimisee ni ho pata, slow hojataa h

iska basic sol kya hota student table me ek table : id, name, age, brcode and other table me brcode, brname, hod name

what we do: hum table ko decompose krte h into multiple table, tb tk jb tk SRP achieve na hojae: single responsibility principle
            jb ek table ek single cheeez ko naa btadee


types of normal forms: dheere dheere iterative jate h 

1) 1NF: atomic value hoti h, multivalued attribute ni hone chahiee, further divide ni hona chahieee
        jseee  phone no: 88,89 h to isko 2 rows me baant do ik redundancy to aegii hi, but abhi k liee ye maano 1nf bs itna kehta h ki multivalue naa hori hoo

2) 2nf: 1 nf to honi hi chahieee, bss partial dependency ni honi chaiee....
        all non prime attributes must be fully dependent on pk
        non prime attribute cant be dependent on part of pk
        eg r(a,b,c,d) amd a,b are primarykey collective....so a,b prime attributes, and cd non prime attributes
        b->c h to yee partial dependency h.....here b can easily tell c to mjhe a ki to koi b zrurt ni h 
        dependent fully determine hona chahieeee tbhi partial dependency ni hogiii

        problem kya hogi: a,b primary key h collective heinaa means one of them can be null, or both some value but dono milaake null ni hoskti h oky got itt
        partial dependecy islie ni honi chahiee kyuki this means if b->c means agar b null hua to b c derive horaa h which is impossible hence all non prime shd be derived from collective all prime attributes, not part of them
        
        to iska solution kya h simple si btt h tu decompose krra h naa so bsss a,b,d krlee where ab->d and new table jisme bc where b->c isse partial dependency ni rhegii

        real life eG: student project table h jisme student: sid,pid,sname,pname and pkey h sid,pid but fd di hui h ki sid-> sname and pid-> pname
        means partial dependency h to iska sol h ki new table sid,pid,sname where sid is pk and other table pid, pname where pid is primary key...project id isliee taki linkagee dikhaa paaeee

3) 3nf: 2nf hona chahieeeeee
        no transitivity dependency shd be theree...non prime attribute shd not find a non prime attribute
        
        r(a,b,c) and pk is a and fd given is a->b and b->c clear cut transitivity h....
        to eg: A B C
               a 1 x
               b 1 x
               c 1 x
               d 2 y
               e 2 y
               f 3 z
               g 3 z

         ab jsee maanlee ye h to jb ek krr hi rhaa h to brr brr kyuu kreee repeated dataaa hojaegaaa....iska solution kyaa hoga: 
         r1(a,b) and r2(b,c) where a and b both primary key

4) bcnf:  boyce coddd : 3nf to hogaa hi, if a->b then a must be super key....we must not derive prime attributes from any prime or non prime attribute
          primee jo ki phle se hi prime h usko kse determinee krra hu

    
GPT LEARNINGSSS:

Suppose the data is:

student_id	student_name	course_id	course_name	professor_name
1	Chirag	C101	DBMS	Amit
2	Rahul	C101	DBMS	Amit
3	Priya	C102	OS	Neha

Notice:

C101 → DBMS → Amit

is repeated for every student.

This causes redundancy.

Normalization splits the table into logically related tables.

candidate key nikaalte h phle: that can uniquely identify all other attributes: by closure method

Example:

R(A, B, C)

A → B

Can A be a key?

Let's find:

A⁺ = {A, B}

We cannot get C.

Therefore:

A is NOT a key.

Try:

AC⁺

Start:

{A, C}

Using:

A → B

we get:

{A, B, C}

Therefore:

AC is a candidate key.


closure method: 
Suppose:

R(A, B, C, D)

FDs:
A → B
B → C
AC → D

Find A⁺.

Start:

A⁺ = {A}

Using:

A → B

Add B:

A⁺ = {A, B}

Using:

B → C

Add C:

A⁺ = {A, B, C}

Now we have A and C.

Using:

AC → D

Add D.

Therefore:

A⁺ = {A, B, C, D}

So:

A is a candidate key.

1nf agyaa smjh: 
student_id	name	phone_numbers
1	Chirag	9999, 8888

converted to;

STUDENT
id	name
1	Chirag
STUDENT_PHONE
id	phone
1	9999
1	8888

Now every cell contains one atomic value.

2nf mee tb hogi jb composite key ho tmhari primary key, single key hoti h to dikkt ni ati, jb b composite ho to bss check krloo ki uska koi part to niii derive krr para naa non prime attribute, if krra h to not in 2nf
solve kse kroge: simple si btt, jo part krra h usko alg table me primary key bnaoo and linkage k liee dkhoww bsss

3nf: 2nf + transitive dependency ni honi chahie, hori h means i can further decompose the table, into multiple tables taki redundancy naa hoee 
Example
EMPLOYEE(
    emp_id,
    emp_name,
    dept_id,
    dept_name
)

Functional dependencies:

emp_id → emp_name, dept_id

dept_id → dept_name

Therefore:

emp_id → dept_id → dept_name

dept_name indirectly depends on emp_id.

This is a transitive dependency.

❌ Not in 3NF.

Solution

Decompose:

EMPLOYEE(
    emp_id,
    emp_name,
    dept_id
)

and:

DEPARTMENT(
    dept_id,
    dept_name
)

Now:

emp_id → dept_id

and:

dept_id → dept_name

are stored separately.

✅ 3NF.

normal rule bss ye kehta h: x-> a, x shd be super key, or a shd be primee

bcnf: prime attribute cant be determined from non prime/ prime...more strictier ki bsss a shd be super key

Example
R(Student, Course, Professor)

FDs:

(Student, Course) → Professor

Professor → Course

Suppose every professor teaches exactly one course.

Candidate key:

(Student, Course)

Now check:

Professor → Course

Is Professor a superkey?

No.

Therefore:

❌ Not BCNF.

Decomposition

Split:

PROFESSOR_COURSE(
    Professor,
    Course
)

and:

STUDENT_PROFESSOR(
    Student,
    Professor
)

Now the problematic dependency:

Professor → Course

exists in its own relation.


Difference Between 3NF and BCNF
3NF	BCNF
Allows some dependencies where determinant isn't a superkey	Doesn't allow them
RHS can be a prime attribute	RHS being prime doesn't matter
Less strict	More strict
Usually dependency preserving	May not preserve all dependencies


4nf: works on multivalued dependency....chirag ki 2 hobby h and 2 language h to name, hobby, lang me bht rows aaegii something like this 

   Student	Hobby	Language
Chirag	Singing	Java
Chirag	Singing	Python
Chirag	Coding	Java
Chirag	Coding	Python

unnecessary behtrr id, hobby table and id, language table

5nf: decompose utna kroo ki info loss naa hori ho, join dependency ati h, if joining these can create a table without losing info then vo join dependency h

interview question:
R(A, B, C, D, E)

FDs:

A → B
B → C
AC → D
D → E

1) candidate key: a
2) check 2nf...obv as one key candidate
3) 3nf...no not 3nf....

   decompose: r1(a,b) r2(b,c)..r3(a,c,d) r4(d,e)

1NF → Atomic values

2NF → No partial dependency

3NF → No transitive dependency
       (formal: determinant superkey OR RHS prime)

BCNF → Every determinant must be a superkey

4NF → No non-trivial multivalued dependency

5NF → No unnecessary join dependency
*/

/* acid properties:

transaction hota kyaaa h:
suppose banking system h 2 account h u and your frnd....pese transfer krne h but internally bht kaam hote h multiple steps...
read(a)
a=a-50
write(a)
read(b)
b=b+50
write (b)

means 6 operations krne pdree h this combine to form 1 transaction....all these steps in transaction shd be atomic, single task hone chahiee.....ek b dikkt ni aai to pura ni aegaa
transaction: unit of work contains more than 1 steps ya complete hogi yaaa dikkt aai to ni hogiii rollback hojaegiii

ab taki integrity rhee transaction me, transaction ki properties hoti h
ACID:

jb read krtee ho to buffer me jata h db se, write me local buffer se db me daalte ho valuee
normally aajkl advanced jb commit op hogaa....main memory me commit call krke actual db me store hotiii h

1) atomicity: ek maanke chalo, either all or nonee yaa fir rollbackkk...hence it maintains old state and previous states 
2) consistency: integrity constraint maintain honaa chahiee, before and after ek se debit to credit b hone chahie, kahi lost ni hona chahieee
3) isolation: sare transactions work in isolation and are not dependent on each other...system ki zimmedari ki concurrently hoee ye processses jb tk t1 ni hojati tb tk t2 start ni hoegiii bhamiyaaa
4) durability: jse hi transaction hojati h, changes shd persist even after system fails...phle copy hota h naa db mee bdd me store hota h to recover krlee even if system fails

hrr system kaa recovery mechanism hota h like in terms of log management hota rhega


transaction state: (lifecycle)
jb b shuru hogi: active state p aegii (read/write) if yee hgyaa to partilly commited state else failed state
                 read dono side see.....
                 chages are saved in main memory.....jse hi sara hojata h to commit state and permanently store hojaegaa.....if partially me dikkt to fail state againnn 
                 commited state se to terminated state now no rollback done....sare changes store hojate h db me
                 failed state me kahi se b aee vo rollback hoga aborted state me (vahi atomicity concept) and then terminated state me hojaegii.....
                 transaction completed if commited or abort

how to implement atomicity?: RECOVERY MECHANISM 

shadow copy scheme....old db copy before update.....or ek db pointer hota h, uski copy bnali and all operations on new copy (on ram) complete bnti h
after transaction complete, then yee write krta h db me...lkin abhi commit state p ni bolege, bolege tb jb db pointer new location p point kregaa
jb db pointer updated to new disk location, then notify transaction committeed
if fail hogyiii to copy delete hojatii h, thats itt
durability b maintain rhegi jb tk db me jaa ni jaata, new copy save hogyi but db pointer update ni huaa to original copy hi rhegaa...

jb hardware disk system hota h vo pura ek block ko lekee chlte h, 
inefficient, kyuki hrr transaction db ki copy bnaegiiii

isse better tarika:

LOGS BASED RECOVERY:
log likhtee jaree ho, stable storage me store kraree ho all write atomic and recover
db vali jagh niii kyuki db udgya to log b to udjaegaaaa.....log phle likha jaega and then actual operation hoga....

types: 

deferred db modification: sare transaction k log likhegee taalegeeee modification, jb aap end me commit likhdogee then aap actual modification krogee
                          phle too bss log ki modification krre the, bss likhre theee
                          aap late likhte ho (deferred)
                          faaydaa: if koi transaction abort hogyi commit se phle, to logs ignore hojaegee hence atomicity and durability b rhegii
                                   if completes hojaegiii to commit krdo and then start deferred writing start krdooo if likhte huee system fail hgya to? to bhaii logs me commit likha h means changes to db me hone chahiee to redo kro
                                   and changes krdoo simpleeee


immediate db modificaiton: active state me likhteee jao, phle log log krtee just baad hi db me updation
                           to aap log me old value and new value bhi likhtee ho taki system fail huaa to old value revert krsktee hooo app....
                           failure handling: failure system abort hgya to undo operation with old value.... if completed to aap beech me fail hgya tha to redo krogee app

ek orr enhancement: checkpoint...lakhs of transactions 1000 of logs hoskte h, hence u make checkpoint isse phle jitni b transaction would be commit state
                    recover to previouss position

 */

/* indexingg

performance optimisation technique: ki ksee faster optimisee and accesss krr skte ho
usse better tarikaa hota h indexingg kaa....

index filee jahaaa roll no k pss base pointer, so that linear search ki zrurt ni hotii...something like book ka index pagee
if 10k records and disk mee block me stored and each block 10 records so 1k blocksssss if query aai 11, 15 dedoo sorted hogiii too aap 
ek kaam ki linear/ binary search lgaaskte ho

so u use index data structure....saerch key and base pointer 
phleeee puri area p binary search lgaarhe thee but noww hm sirf ek block p lgaareee h .....

1-> bp1
11-> bp2
21-> bp3 aisaaa kchhh

suppose u need 843 if index table ni hota to sare usme linear / binary search lgateee
to aap index p search lgaadiaaa and miljaegaaa (choti hoti h yee searchhh as 1,11,21,31, etc) 843 miljaegaaa and then u find 841 and then u get block pointer uspe jaoge and then binary search in that block
to its better indexing me cheeze sorted hoti h hmesha ydd rkhnaaaa

disk access search kmm and faster hojaegaaa....speed up operation in search and wheree clauses
indexing is optional but increases access speed.....secondary method h yee primary methodd ni h itnaa....and yess always sorteddd

types of indexingg::

1) primary indexing/ clustering indexing: un jagah p jahaa data file is sequentially ordered on basis of key.
                     aisaa mtt smjhlena ki primary idx is primary key, its just ki jis key se data sortedd h

dense indexing: agarr sbki entries rkhogee jse 1 to 1000 numbers ho to 1,2,3,4,5,6,7 sbhi kiii sari search key index file me ho
sparse indexing: when index appears only on some of the search keys not all, jse hmne uprr kia 10-10 ke gap me....

better depends on case to case
 if ordering based on key attribute eg roll no: then data file ka roll no p sorted h to isi k base pe index file bnaadi, too sari entries dalne ki zrurt ni h kch kch leloo kyuki aap binary search lgaa skte ho
                                                range b ptaa lggjaegiii simpleee hence sparse indexing wouldd work well hereee
                                                entries in idx: total number of blocks
 if non key attribute: non key meaens not primary key hence vo duplicate b hoskti h, aap sirf distinct values ki bp lgate h
                                   as alr sorted to 1 agya to aage aage aap krr sktee ho.....eg 1-> block 1, 2-> block 1, 3-> block1, 4-> block 2
                                   iske andrr aap clusteringg krre hooo
                                   henceee ismee hoti h dense indexinggg
                                   isme hrrr ek unique value=entries in idx



2) multi level indexing is alsoo primary indexing type: if filee bht bdi ho, then ek type ki indexxing and then us indexing prr bhi ekk orr indexingg inner indexing....jseeee 100,200,300 ke pointer h and further 100,110,120,130 etc k bp h usme and jake block ko point krra h if more levelll
   first indx is in ram and second indx is in hard diskk me stored

# SECONDARY INDEXING:
 un data files jo ki unsorted h....isme binary search ni lgaa paegeee
 if ek key p sorted h to baaki k base p unsorted hojaegiii if unsorted p indexing krni ho.....secondary key tb hoti h primary p lgi hui aage or lgani h

 secondary key: key or non key: farq ni pdtaa sorted ni h to kch ni ptaa kitna hoga kitna ni

 hrr search key ka bp store rkhna hoga hence dense indexing.....
 no of entries: unique values in table


 if key me unique naa ho to ksee krogee:
 too aap indexing kse krogee: either make linked list or make further indexing......1 stored in b1-> b19 stored like linked list to phle b1 p store hoga and then b19 p store hoga


 secondary indexing ka fyda kya h? aap vrna itnee bdee p linear search lgateee......nowww aap indexing krogeee indexing bnai to vo to sorted h na janaab hencee hgyaaa kaam aapkaa besttt
 vse usme linear search lgtaaa but now index se binary search lgaa skte ho
 secondary indx ko hi non clustering indxx bolteee h
*/

/* sql vs no sql

not only sql: sql b chlta h but non tabular form structure, aisa koi structured schema ni hota, structure b krlo, unstructured (text files, email etc) semi structured teeno data store krlegaa
basically flexible schemaa hotaa h.....scaling hojatiii h

sql me vertical hoti h
nosql me vertical + horizontal dono krloo

nosql ki history: phle disk ki space high thi, space bdhaa doge to costt zyada hojaegii to km se kam data store kro, sql se normalisation lgadoo, redundancy htadoo
but problem iss dheere dheere cost to ght gyi but now speed ki zrurt pdi, fast chahiee esee requirements bdhiiii
so vahi aavashyakati hi aavishkaar ki janni h huihuihui

so nosql data store kse krta h:

data modelling in sql vs nosql--> sql me tables wise store krte h nosql me json me store krte h hobbies hoti to new table bnti but hobbies kee alg algg
                                  problem ye h choti info b chahiee hogi to b sara data lena pdegaaaa
 
advantages of nosql:
1) flexible schema, no predefined schema: no need to store null
2) horizontal scaling jb data ko store krre ho, limit jb jati h
   vertical scaling/scale up mtlb ram upgrade, storage upgrade, system upgrade....esi hoti h sql me more costlier
   horizontal/scale out means additional node add,ek ek krke data store hojaegaa hence load sharee hojatiii h, it is more cost efficient

   sql me horizontal scale kyu ni krr skte: ki kch idhrr krdo kch udhr krdooo
   possible to h but practical ni h....sql is tables ka collection alg alg tables alg alg db me h, alg alg joins lgaoogee and t1,t2,t3 uthke t4 me hogaa jb join apply hogaa
   so network ke thorugh slow, data retrieval extremely slow, join lgaoo to or slowww hojaegaa
   bht costly hogaaa
   horizontal scaling done with sharding/replica set: ek down to dusraa store see laa skte ho

3) high availability: vahi replicated data hoga so data miljaegaa even if one server down
4) insert read and insert operations: naa mne joins apply kia, same loc p store krna h hence jldi jldi hojaegaa
   deletion thoda easy hota h relational me....idhr kyuki sb data mngana pdegaa hence vo slow
   no need for joinsss
5) caching mechanism
6) more cloud applicationss


when to use nosql?: jb fast pace chahiee development (na er model bnana, na schema nothing coz no redundancy problem)
                    storage of structured, semi, unstructured data 
                    huge vol of data
                    req of scale out architecture
                    micro services/ real time streaming chahiee ho jb

nosql misconceptions: acid properties hoti h bhamiya monogdb me
                      relational data hi relations support krta h: aisa ni h, diff way me store krte h usi json object mee hum store krskte h
                                           ek hi document file can be related with key:value value is other object aisa kchhh hoskta h
                                           orr asaan hota h nosql mee tooo

types of nosql:
1) key value: ek key ek value, multiple values ni hotii, sirf pair me store krrskte ho...value kch bhi hoskti h  eg redis
2) wide column/ c store: ab tk hum row wise store krre the, but kch ese cases like real time jisme wide column wise store krre ho ...
                         column wise store krnaaa h tb use krtee h,
                         insertion slow hota h, read fast hotaa h write is slowww
                         fyda kya h ese: analytics me faster, sql me avg krnaa easy hoga kyuki row wise kamm hi chahiee hote h eg cassandra

3) document based: document object ki form me storee hota h....json ka object bna hota h....fields, values, nested objects
                   use case: ecom, acid prop, trading etc mongodb, couch db
4) graph based stores: jb complex relationship, nodes and edges
                       eg facebook: friends of friends of friends
                       kch hi jagahh useee hotaa h yeeeee
                       direct relations taki joins kaa overhead naa rkhnaa pdeeee...complex joinss ni lgtee h
                       fraud detection, social networks etc
                       eg gremlin, neo4j

disadvantages of nosql:
1) data redundancy: zyada memory khaate h
2) update and delete operations costly
3) nosql not used in all applications....
4) no khudke consistency constraints
5) no acid in general


sql vs nosql
fixed row/col vs types documents
history....data duplication reduce vs sclaing more
exmaples
primary purpose gerneal vs faster access
schemas: fixed vs flxible
scaling: vertical vs both
joins: req vs not req
data to object mapping: req object relational mapping vs no require orm, directly data structure se map hojataa h

 */

/* types of data bases:

relational hote h....explain yourself (scalability,joins,columns, commuity support, integrity, data normal, acid, schema etc)....relational mee dikkt ye h ki scalability thodi less h

object oriented data modelling: oops similar concepts hote h, classes me attributes (characteristics) and methods (behaviour)
                                sb kch object ki form me define, encapsulate, object directly stored in disk 
                                objects communicate via methods
                                handles object id
                                all info can be stored as an object and retrieved as object as well

                                isme inheritance, encapsulation, object identity can be used

                                used when data complex hojaee, in realtion to ap shift hoskte ho iss db p
                                object me hi needed info store

                                adv: easy, quick, no need complex joins, real world, works with oops fundamentals, 
                                dis: no community support, no views, performance issues

                                object db, gemstone

nosql: explain yourself

hierarchiacl databases: eg family tree, usi way me data store, eg file system
                        parent child relation hotaa h ismee
                        organisation me management...treelike root,
                        disk storage structure bhi esehi stored rehta h ye b tree like to easily store hojataa h aapkaaa
                        advantage: ease of use, 1 to many easierr, ek root delete to sare subtrees delete
                        disadvantage: inflexible, siblings k beech me kse rkhoge, 1 to many not that, when each child multiple parent node, traverse mushkil as shuru se traverse krna pdegaaa

                        egL ibm ka ims: info management systems

network system: multiple parents, graph structure,complex relation handle,m:n links,mgmt tedius, no community
                eg: ids (integrated data store etc)




 */

/* clustering/ replica set in dbms + partition and sharding

1) ek hi db h millions req aati h, but if one fails beshakh kitna vertically scale kiaa hua ho to dikkt ati h
set of servers bnaee....ek hi data p replica bnaya so that if one fails to dusre ko usee kiaa jara h in sets of replica ko cluster bolte h

iska fyda h ki redundancy....so that data can be retrieved
server down when hacked, maintenance,
ek layer of abstraction daal deti h: ki kaha se aara h hmara data

2) load balancing: multiple req ati h ek hi server hota to sari req sequentialdkhte to load balance krrskte ho...
to ek layer bnani pdegii load balancer hence sari cheeze availability ki trff jara h 

so 3) high availability: kahi se b ho data zroor aajaegaa...

CDN: geographically divide krdete h servers ko, so that info can be sent faster
 Content Delivery Network (CDN) is a group of connected servers spread across the world that work together to deliver internet content faster

 How a CDN WorksOrigin Server: The main computer where your website lives and stores its official files.Edge Servers: Smaller local computers placed in different cities and countries around the world.Caching: Edge servers save temporary copies of your website files (like images, videos, and text).Routing: When a user opens a website, the CDN finds the edge server closest to that user and sends the data from there instead of the main origin server

 used for speed, less strain, security eg cloudflare etc

PARTITION AND SHARDING:

hm data store krte h dbms me what if large amount of data h humpe, millions of users, req
if all in single database me store to exhaust hojaegaa, cpu ram khtm, 

data bht zyada
request bht zyadaa

to managability ka issue and response time bht bdh jaegaaa

hencee we distribute data: hence distributed database

we use database optimisation technique:

1) scale up krlo: hardware bdhalo, storage cpu bdhaalo....dikkt yee hota h ki scale up to krdiaa
                  practically aadha ni hota, cost bdh jati h hence expensive bet

2) replica set bna skte ho/ clustering: isme same db ki copy bnaa dete ho
                         but problem iss updates master p aate h and updates propagate krte h hence delay bhi hojataaa h ismeee

3) partitioning ek or tarikaa h: it is scale out tarikaaa horizontal scaling
                    new nodes are added
                    range based vs hash based
                    isme b columnar/vertical partitioning jisme kch cols alg, kch cols alg
                    orr horizontal partitioning: rows ko divide krteee ho

                    idhr data is being divided

advantqges: parallelsim, availability, performance, faster, managebility, reduce cost
            apko bird eye miljataaa h cheezoo kaa

hence this is called distributed db : single logical jo ki ek db me divide hojata h done by clustering, partitioning, sharding

SHARDING:
it is horizontal partitioning ko apply krne ki technique h:
aapke pss tuple wise divide krdiaa apne...now s1 and s2 both are independent
but here we introduce a routing layer......

ye req konse shard k liee h, ek lookup dalna pdegaaa 

pros:scalability, availability

cons: complexity introduce with routing layer,
      non uniformity aajati h ki 2 id mee zyadaa horii h so problem to hti hi niii

      handle krnee k lie: reshard krrskte ho

      not well suited for analytical queries: aap pure columns ko ek sath ni lgaa skte ho
 */

/* CAP THEOREM + master slave architecture

distributed dbs me kaam ati h: consistency, availability and partition tolerance

c:data across nodes consistency dikhate rehna chahiee
a: available hona chahie even if delay
p: system shd work, even if network fails

any 2 of 3 hona chahieee

ca dbs: jo single node architecture hote h such as mysql, postgresql etc
cp dbs: relational model zyada hote h, nodes off hojate h, availability lost and consistent hojata h eg mongodb eg...banking me consistency moree important
ap dbs: these are eventually consistent hotee h...eg cassandra...eg facebook me availability more

BASE PROPERTIES: used for nosql systems
basically available
soft state : data can change dynamically, over time and updates keep propagating
eventual consistency

master slave architecture:
used when scale out krre hote ho....

normal architecture: load balancer layer hoti h and multiple req ko divide krke multiple servers me bhjdeta h
                     single poit of failure hota h main db vo hi dikkt agyiii to failure hojaegaaa if one db, if multiple db ni hotee to


solution: master slave architecture basically replica set ko hi btaraa hota h....master db does all writes operation
          master is original db, latest, owner etc....and then its slaves replicates the dataaa
          oplog hota h keep on getting latest changes

          slaves handle only read operations

how replication happens:
1) asynchronous: time to time, alg alg time p updates dete jaegeee....t=0 p hua kch server p t=10 p and kch p t=12 p
2) synchronous:  faster timee me hojata h kyuki isme consistency zyada matter krti h, jse hi change hota h to cater krooo...success tb tk ni jb tk replicate naa krdooo

slave p update query agyi to: never allow, slave is used for read only
                              if allow krdia, to master p propagate kroww

advantages: backup hmesha hota h, even if write operations delay...read to chlre hotee h bhaijiii
            scale out read operationss
            latency
            parallelism
            
 */