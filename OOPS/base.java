
/* why oops?

SHORT NOTES FOR PARA: functional prog: what, why bad, other way: benefit (4 pillars), overall idea of class and object

bhaiii sbse phle chlti thi functional programming ki veriables and functions declare kie and then u just pass it to other functions and so on
but lemme give u a scenario for eg u need to make a system jisme 100 ya lakhs of students ho sbki id, subjects, properties, behaviour and something to hide

agar tu functional programming se chlega to 100 students ki 100 id ke variables declare krega and same goes for other subjects variables and functions as well hence code is becoming messier

isse better class bnalo na... ek container ki tarhh ki bss sari important cheeze usme by this way u will be able to hide, show properties and behaviour as well no?
 
so problems: real world prob model ni ho pari, if new student add hua to  yaa new property add hui to sare function b change hoge, eg girlfriend 1,2 and so on and then function me changes krow and bht bakaiti hogii, global data accessible to all functions ek school variable aceessible to other function jisme m ni chahta vo pta chlee,
no clear boundaries no good code and no modularity-- kisi ki bhi alg entity ni h abhiiii iss me

toh fir oops kyaa h?
real world entities hoti h life mee, sbke apne behaviour, sbke functions etc, sbke properties etc
oops ek tarika h code ko likhnee kaa ki messy code na aae, ache se model krdoww

basically real world entities me baantdo modularity bdh jaegiii sb entity ke apne functions, sbke apne attributes
isse codee apnaa modular bnjataa h so reuseability and maintainability increases and different parts of program me bhi use hojati h
so basically hmne encapsulate krdiaa properties(data) and behaviour ko ek jagah krdiaa

 toh 2 cheeeze hoti h objects and classes: real world entities are called objects jse apna car, rahul ek student vo ek object h in sb objects ka jo blurprint hota h usko bolte h hum class
 hence object is an instance of class
 to hum hrr class me dalte h attributes(properties) and behaviour(functionss)
 
Integer a to Integer datatype h....Student bhi ek class h ek datatypee h isliee kaam ata h
 */

/* classes, objects, constructors, object lifecycle

SHORT NOTES FOR PARA: implementation of class, objects, constructor, types 3, lifecycle

 class define krni ati h easyy h just public int variable name...and functions bhi bnaaskte
 constructor bnana naa bhuljanaa janaab class me normal tune variables bnae, functions bnae and then constructor bhi bnaya so that u can put values and use it anywhere

 constructor tb call hota h jb hum class ka object bnate h ...
 types: default constructor (by default values garbage set krdeta h) if default use kroge to phle object bnaoo and thenn bdd me values bhroo majorly tb used hota h jb apko pta h ki class bnne k bdd ye ye values aegii koi user se chahie hi ni
 a.id, a.age, a.name etccc
 yee thoda lmba tarika hota h hence u can use parametrised constructor instead of default constructor

 new class a=new class(value1, value2, value3) etc based on constructor definition

 jse humne pdha default constructor, parameterised constructor ek orr hota h copy constructor:
 suppose apne student class ka object bnaya a and u want sari values b me ajae all attributes 
 copy kesee krege fir?

 Student b=new Student(a); aisa krrskte h butt isme define krna pdegaa phle hi class me similar like other function
 toh class me ek or constructor bnaoge Student s1 toh bss....this.id=s1.id, this.age=s1.age aise aise krtaaa jaa as simple as thatt bhaiii

 u can have multiple constructors in a class:

 class Student {
    String name;
    int age;

    // 1. Default constructor
    Student() {
        name = "Unknown";
        age = 0;
    }

    // 2. Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 3. Copy constructor
    Student(Student s) {
        this.name = s.name;
        this.age = s.age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();                  // Default
        Student s2 = new Student("Chirag", 21);      // Parameterized
        Student s3 = new Student(s2);                // Copy

        s1.display(); //Unknown 0
        s2.display(); //Chirag 21
        s3.display(); //Chirag 21
    }
}

also u can have multiple parametrised constructors: jse jo jo alg alg values leraa ho jsee 
class Student {
    String name;
    int age;

    Student() {
    }

    Student(String name) {
        this.name = name;
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Student(Student s) {
        this.name = s.name;
        this.age = s.age;
    }
}

noww object lifecycle:
iski bhi lifecycle hoti h new, create, then used, and then after code endds it is dead
 */

/* Encapsulation in java

SHORT NOTES FOR PARA: encapsulation, need, access modifiers, getters and setters

4 pillars hote h encapsulation, inheritance, polymorphism and abstraction

first is encapsulation: binds data and methods in a class...alg alg honge to no significance, sath milte hi ek identity bnjate h ek bnjatee h yee
function:
-> provides security
-> hides internal implementation of code and data
-> expose only necessary info

by public, private and all

ab some good learnings here on encapsulation:

ye security provide kse krta h jse manlo tumnee sb kch public krdiaa to anyone can modify, anyone can change....jse balance public krdiaa account kaa to bank account me balance koi -500 krdega ya 100000 krdegaa hence no check
so better seedha class me hi check lgaadoo balance ko private krdo and setBalance(num) ka function bnake (ye to public hogaa ziii) ap isme authorisation check lgaskte ho ki authorise h tbhi bnde ka balance dikhao vrna ni one such good example u can add logic in this and also getBalance rkhskte ho kii hrr koi access naa krr paee sirf kchh hi functions access krrsktee h so getBalance nikaaldegaaa thats itt if u want to see the balance
private basically means not anyone can modify and change 

ese hi marks me validation lgaskte ho ki 0 to 100 hi hoo kch bhi naa daalrhe ho....so ek validation function hmne seedha class me hi daldia ek jagah rather than brr brr function hrr code me dalna isse code good and apna kch bhi value ni jaegii abb
 
so all this is done with access modifiers:
public: can be called with anyone
private: only accessible within class bhr me ni jaegaa
protected: accessible within same class and derived class (inheritance se) thats itt

perfect encapsulation: sb kch hidden h everything is private but it is difficult to hold convo then 
private are used only with getter and setter that are publicc --> fyda yee hua ki ek aur layer add krdii either auth, yaa kch bhi jo krna ho
 */

/* all about static knowledge: 

SHORT NOTES FOR PARA: static meaning, need, access, methods, inner class etc

static basically mtlb ye h bhaiii jahaa bhi static lggya na now the member belongs to class itself not to individual objects
are basically abhi tk tu new new individual objects bnara tha na? Student a =new Student (a,b,c) agar mne class me static string d krr rkhi hoo toh d ki new copy ni bnti 
memory me it is just refereennced everywheree so yes there is d but onlyy once hence it belongs to class and not objects

fyda:
change krdia to?: now yahi to fydaaa h bhaiji ek value change krni h bss baki khud sort hojaegiii if u do Student.college="" to hrr object ki change hojaegiii yee

where it is used:
variables, methods, nested class, blocks
not allowed on top level class, constructors, local variables

1) USING STATIC VARIABLES

class Student{

    String name;
    static String college = "VIPS";
}

Student s1 = new Student();
Student s2 = new Student();

s1.name = "Rahul";
s2.name = "Aman";

System.out.println(s1.college); //VIPS
System.out.println(s2.college); //VIPS

output hmesha yee aegaa
variables me kch use cases h : jseee eg 10 crore users h mjhe pta h company name same hi hoga sbka: to seedha static bnado usey
okay one more ek counter bhi bnaskte jb jb object bnare h constructor me counter++ hora h by that way, jb jb object bnega same counter use hoga and we can get its value ki total kitne vo bngyeee
hence again it doesnot belong to object rather class

best way access krna ho to Student.college not s1.college tho java allow krdeta h so no issuess

2) STATIC METHOD:
bhaii methods bhi static hoskte h : just example du too jo bhi abtk tuu Arrays.sort, math.sqrt, normal krra h naa yee sare static h kyuki tjhee koi object bnane ki zrurt ni pdi seedha class se hi krlia
kyuki koi alg data to lee ni rhaa simple si btt h ek hi cheez h jisko lkee kam krre h hum...

jb object ka data chahie hi ni to waste hi heina, seedha static bnado function ko bhi

can static methods access static variables?: hell yeah kyuki dono class ko hi belong krte h
can static methods access non static variables? noooo bhaiii tjhe kse pta hoga ki jo name h vo kis student ka h hence u cant

class Student{

    String name;

    static void display(){
        System.out.println(name);
    }
}

ye h na compile error dedegaa kyuki how would u knoww name kis object ka h 

iska solution ye h ki object argument me bhjdo like this
static void display(Student s){
    System.out.println(s.name);
}

can static methods call non static methods? no again same btt konsa object call kre?

can non static methods access static members? yess bhaii vo to class ke hi h vo chal jaegaa

one question: why main is static: jvm jb run krta h no object exists, it just don Main.main() that itt agar yee static ni hota to ese krta jvm

Main m = new Main();
m.main();

but create kaun krega object internally? aap to kroge ni heina islie main must be static 


3) ek STATIC BLOCK naam ki cheez bhi hotii h
it is a block that runs only once.....

class Test{

    static{

        System.out.println("Static Block");
    }

    public static void main(String[] args){

        System.out.println("Main");
    }
}

why: static block tb execute hota h jb class load hori hoti h
practical use: load configuration, db driver, initialise static variables, read files,

4) static nested class


class Outer{

    static class Inner{

    }
}

toh ab isko tu ese bnaega:
Outer.Inner obj = new Outer.Inner();

no need to Outer.Inner obj = new Outer.Inner();

agar dono classes static ni hoti toh tu kch ese likhta

Outer o = new Outer();
Outer.Inner i = o.new Inner();

can also be used in static imports ki Math.sqrt ki jagah sqrt krdu

some counter qs: can constructors be static? no kyuki vo to object bnate h na bhaii vo ksee hoskte h
can top level class be static? nooo konsi classs ko belong kraega?
can local variable be static? noo kyuki unka scope locally hi hota h not for whole class islie fydaa ni
can static method use this and super? no kyuki ye to object ko uska reference batate h na ki ye parent h ye object h how would u know

Scanner sc = new Scanner(System.in);

sc.nextInt(); one more eg

static polymorphism: u cant override a static method kyuki unka reference class a hi hoga nd not class b

A simple rule that works almost every time

Ask yourself this question:

"Does this piece of data or behavior belong to each individual object, or is it common to the entire class?"

If it belongs to each object, don't use static.
If it's shared by every object or can work without an object, use static.
*/

/* Inheritance full

SHORT NOTES FOR PARA: what, why, generalisation, specialisation, need, modes of inheritance (c++ and how in java), types of inheritance, implementation (extends),
                      super in constructor, 

meaning u inherit properties and behaviour from parents
inheritance mtlb kch properties inherit andd kchh khudki bhi extra properties hoti h called child class, sub class

when inheritance? bookish "is a relationship" jb koi family tree ki trh hierarchy hori ho then you can use inheritance

ab kch tagde example deta hu when can inheritance be used?
1) agar jse employee maangement system h jisme name, age, id h sb employee ki ab emplyee developer bhi hoskta , manager bhi and ceo bhi and unke orr bhi properties and functions hosktaa
toh rather than duplicating of info ki brr brr same cheez isse behtrr aisa krloo naa....ki ek base parent class employee bnalo and then extend krre ho developer, manager , ceo class and unke apne new functions and properties bhi ho
fydaa acha hojaegaa

2) eg account ki basic parent class and uske more savings account ke alg functions, current ke algg and so on

jahaa ap generalise krr pare ho means vo parent class h hence overall GENERALISATION and SPECIALISATION term ajatii h
generalisation bhi abstraction hi h basically

need mjhe pta h kyu h kyuki: duplication brr brr ni krni pdegi... 
hum define bhi krr skte h kitne attributes and functions child me jane chahiee kitne ni...

MODE of inheritance:
in class diagram: + public, - private, #protected aisaa bnaskte h

private variables and private sb inherit ni hotii, protected mee yes subchild leeskti h and public bhi hrr jagah used
protected main me use ni hogaa....private ki trh hi use hogaa 

protected apko encapsulation (security) bhi dedega and then inheritance bhi dedegaa....

c++ specific mode of inheritance:
base me if pvt h and mode is pvt to no, protect no, public no
base public to pvt me pvt scope, protected, public
protected base class me pvt, protected, protected aisa hojaegaa

yeee sb the mode of inheritance....now seekhte h types of inheritance:

1) single level: a->b bnrraa ho
2) multi level: a->b->c aisa kch bnra ho
3) hierarchial : class a se class b and class c bnra ho a->b and a->c
4) multiple : class c made from class a and class b both (java me khudse ni hoti toh hm akkal lgake bnatee h)
5) hybrid : multiple bhi ho and hierarchical bhi ho mixture ho ki a se bnra ho b and c and b and c se milke bnra ho d aisa kchh

advantage kya huaa in sbka: reusable, code modification (changes localise hoga....normal ek cheez kro baaki dikkt ni aegi), extensibility, data hiding bhi krr skte h ki inherit hi naa ho

now implementing inheritance in java:
java doesnot provide specifiers for mode of inheritance and no multiple inheritance

class A extends B{} aisaa kch codeee --> keyword is "extends"

java kaa hrr ek folder package hojata h -> usme alg alg classes hojate h so class bnaliaa Vehicle.java and class bnaiii
now new class public class Car extends Vehicle{} aisa kchh bss isme new new properties rkhdoww bhaijiii
constructor b class me bhi bnegaa bhaijiii car(name,model,tyres,doors) etcc isme kch arguments vehicle class bhi h....

ab car ka constructor likhree h...(jisme new cheeze sirf no of doors, and transmission type thi) toh jo baaki values bhjre h to parent class vo kse bhjege?
by super keyword: (refers to the instance of its immediate parent, invoke constructor of parent (method))

toh constructor me super(name,model,noOfTyres); yee hochuka h constructor and then next line me this.doors and this.transmission type
NOTE: super hmesha pehli line honi chahieee hierarchy ways mee daldoo

toh super(a,b,c) aisa kch krra hu means m base class ka constructor call krra hu...nd if i do super.startEngine() means mne method invoke kia h as simple as that

# java me access specifiers ka usee krrskte h hum : it is used

public : if koi bhi method/ variable h to same(same class, sub class, non sub class (jse main me b to hota hi h puddu)) and diff package(sub class, non sub class) me use hoga
private: sirf khudki class me baaki me no
protected: sirf same package ke(class, sub class, non class me) and diff package ke (sub class me)
default: sirff same package me use hoga (class, subclass, non class) thatss itt diff package me noo wayy

dusre package me jana h to import Transport.*; aisa krna pdegaa 

esehi aap types of inheritance bhi implement krskte ho using extends
bsss multiple inheritance is doing using interface method kyuki suppose 2 func h fun, fun a and b class ke dono hi public, to c child class kiska fun uthaee...a ka ya b kaa hence vo natively jhanjhat me pdta hi ni h

multiple inheritance ka workaround kch aisa h ki: class A extends B implements C, D{} extend sirf ek hi class ko krra h chupke se baaki b usee krlega huihuihui
interface basically methods without body

interface Project{
   void TeamLead(); //bsss ese hi implemented hota h yeee sirf function dalte h interface me  
}
   
one more eg new file bnao and 
interface Scholar{
    public void research();
    public void toppingexam();
}

variable D me dalskte h  and function body bhi same child class me dalskte ho

baaki ek brr check krkeee bhi dkhlegee msttt

 */

/* Polymorphism

basically mtlb many forms, koi bndaa husband h, beta bhi h, bccha bhi h diff forms, diff behaviour 
naam vahi h forms alg h

function that work in diff ways based on object it is acting upon ya fir actual need: ki mtlb overall work kse kregaaa
or in other terms phenomenon that allows objects to have diff forms and behaviour

2 types: run time (dynamic) and compile time (static)

compile time : 2 types: method overloading, operator overloading

method overloading: mtlb ek class me multiple methods but naam same h but argument count alg, argument type algg aisa hoskta h -- tb kehte h function overloading

operator overloading: (c++ me user defined operator overloading allowed hoti h)...java doesnot provide this but yess internally overloads certain operator: jse + (str b concatenate krdega, int bhi , double bhi and so on)

static valaa compile time pe (jb byte code bnare hoge) tbhi pta chlgya hoga ki polymorphic h
now lets talk about run time polymorphism: (jb actual code run hora h tb ka decision)

1) function overriding: jb koi subclass inherit krti h to same function hoee to @Override krkee hum krrskte h apna kaam new function lgaa skte h uski definition algg rkhskte h bss function se phle @Override krdena
   basically function same hi h, bss body (definition) alg alggg hogyii h hence this is also a polymorphic behaviour 

2) isse orr bdi cheez is dynamic method dispatch (upcasting too) jo bht jagah usee hoti h
   suppose method bnaya doDrawing bhaii ek generic function h yee like jo lega argument me shape s and then defintion me krdega s.draw();
   now m main function me jake call krta hu isey with c toh kyaa ye chelga? are ofc chlega yrrr subclas bhi to parent ka hi signature flw krti h so no error but function ko pta lgjaegaa bhai yee to circle draw krne ko bolraa h
   to circle draww hoga 

   to mtlb aapne upcast krdiaa basically toh function ka polymorphism hojata
   superclass reference variable can refer to subclass object and dynamic dispatch is used to resolve the called method at runtime
   this is called upcast kyuki circle c ab shape s me badal chuka h

   toh kya hum downcast bhi krrskte h? means child ka reference is pointing to parent?
   hoskta h but kmm use hotaaa h

   code appraoch: consider shape has child circle and rectangle

   genericFunction(shape s){   //if i call with genericFunction(c) to bhi chlega but circle draw hogaaa
    s.draw();
    Circle c=(Circle)s;
    c.draw(); --> to bhi chljaega in downcasting but yee generic ni rhega tbbb
   }


 */

/* Abstraction concept

the only pillar in oops: sare concept isse aya h
iska mtlb essential details: bg details ni dikhaugaaa..... design and prog method that separated interface from implementation (Acts as a bridge)

implementation change krdeetee hoo...interface same rehtaa h vsee
egg Collections.sort(arr) bhaii isme simple si baat tu konsi algo lgara h kyaa hora h u dont need to knw...tjhe bss interface ka kaam h baaki behind the scenes detail ni chahhiee apkoo

abstraction using class: encapsulation bhi ek tarikaa h (koi private data visible hoga and get and set kaisee kaam kregaa)
                         inheritance me b parent ke behaviour apne khudd assume krliaa baaki kaam kia to ek level yaha b h

what is abstract class?: class in java that cant be instanciated but designed to be subclassed....it can serve as superclass for other classes that share common structure or behaviour
                        delivers abstraction by serving as a template for subclasses, allowing for defn of common interface without any implementation details
                        
                        It basically provides a common blueprint for other classes, but it is not complete enough to create objects directly.

                        good eg: maanlee bhaii tu software bnara h zoo ke lie ab terko ye to pta h tiger ki sound kya h, bird ki sound kya h and all toh agar tu animal class bnara h parent so what will you write in that? sound function
                        koi generic sound thodi hoti h heina...so it doesnt makes sense to fill that hence abstract class bnalo jisse bss template ki trh serve kree subclasses me
                        and abstract class me hum abstract functions dalte h jse abstract void sound(); thats it it has declaration and no body

                        abstract class Animal {

                            abstract void sound();

                        } --> this means every animal should have sound function but dont know which function

                        class Dog extends Animal {

                            void sound() { // can also write override
                                System.out.println("Bark");
                            }

                        }

                        abstract class can have normal methods too as well bhaiii: definition daal skta h (used when all subclasses have implementation same to ek brr daldo and bss khtm)
                        abstract class can have variables
                        its constructor still runs if used by child
                        it can have final, static, private, no abstract (if u dont want to create instance)

                        what if child doesnt implement abstract method: to yaa to class ko abstract bnao yaa fir apna bhaiii implement kroww

                        abstract class Dog extends Animal {}

                        soo kaam aaskta h isme b
                        you can also make object by Animal a=new Dog(); //bs new ke baad actual class aani chahieee


                        bht bdhia qs: why not just use interfaces? aap abstract class kyu use krre ho
                        abstract class used when classes share: common variables, implementation, constructors, methods are same some diff
                        interface used when you are defining a capability thats itt ki unrelated jo jo implement krega usko vo use krna h thats it and need not be inheritance

                        eg: for abstract class
                        Example

abstract class Employee {

    String name;

    void login() {
        System.out.println("Login");
    }

    abstract double calculateSalary();

}

Manager

class Manager extends Employee {

    double calculateSalary() {
        return 90000;
    }

}

Developer

class Developer extends Employee {

    double calculateSalary() {
        return 70000;
    }

}

Here, every employee has a name and logs in the same way, but salary calculation differs.

INTEFFACE EG:
interface Flyable {
    void fly();
}
class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird flies");
    }
}
class Airplane implements Flyable {
    public void fly() {
        System.out.println("Airplane flies");
    }
}

A bird and an airplane are not related by inheritance, but both can fly.

eg abstract class bird with abstract function fly and eat and uski sub class me uski definition likhdi and u did Bird b=new Sparrow(); to bhi function chlegaa butt apko to pta ni thaaa how?
this is the core of abstraction and thoda polymorphism bhi horaa h

design strategy: 2 me baantdo abstraction krna h to --> apna interface and implementation bnao and separate kroww...taki kch change krna ho to ek hi baar me alg se hojaee interface me dikkt na ae...
                 modular rehtaa codee

yee vse purana tarikaa tha fir new ayaa : abstraction ka concept laaya interface taki inherit krne ki b zrurt naa hoo

interface Bird{
   void fly(); //ye sare functions public hote h interface mee
   void eat();
}

class B implements Bird{} aisaa kchh fir function definition so override krte timee public krdena function


diff bw abstract class and interface

no instance, no instance
cam be abstract and non abstract methods, phle ni tha ab java8 k baad hone lge interface me b (default void sleep()) aisa kchh
yes constructor, no 
can have many access modifiers (public, private etc), all are implicit public but vo interface me hona chahie even if using
can extend only 1 class, can implement multiple interface
fields can be non static and non final, ismee final and static and public hoti h
ideal when common base of properties and methods, jb dif class implement krni ho supporting multiple inheritance


adv of abstraction:
-> reduce complexity
-> security
-> reuseable
-> no duplication
-> loose coupling (ek change me brr brr change ni krnaa janaab)
 */