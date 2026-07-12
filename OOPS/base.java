
/* why oops?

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

/*  classes, objects, constructors, object lifecycle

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