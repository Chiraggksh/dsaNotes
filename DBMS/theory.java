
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