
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
