package dsaNotes.Greedy;
import java.util.*;


/* Basics of greedy

as in questions me tjhe compare krna pdega sort krna pdega elements ko toh better u knw about comparator things: abb ksee krr skte h?
comparator logic can be put in list, array, treeset everywhere 

comparator basically means adding and having custom sorting logic 

Collections.sort(list, (a, b) -> a - b); // ascending
ye hgyaa list kaa ese hi 

Arrays.sort(arr); : ascending
Arrays.sort(arr2, (a, b) -> b - a); // descending

priority queue:
PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a); // max heap

(a, b) -> a - b inko hum lambda functions bolte h janaab

in classes too i can use them 
for eg student class
class Student {
    int marks;
    String name;

    Student(int marks, String name) {
        this.marks = marks;
        this.name = name;
    }
}

Collections.sort(list, (a, b) -> a.marks - b.marks); ascending
Collections.sort(list, (a, b) -> b.marks - a.marks); descending

multiple conditions
Collections.sort(list, (a, b) -> {
    if (a.marks != b.marks) {
        return Integer.compare(a.marks, b.marks);
    } else {
        return a.name.compareTo(b.name);
    }
});

classes me iski alternative approach hoti h ekk:
ki comparable use krloww jsee

class Student implements Comparable<Student> {
    int marks;
    String name;

    Student(int marks, String name) {
        this.marks = marks;
        this.name = name;
    }

    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }
}

this is all about comparator bhaiii

 */

/* Assign cookies
okayy bhaii toh u are a parent and u have 2 arrays: ek toh children ki with their greed factor = [1,5,3,3,4] and cookies size=[4,2,1,2,1,3]
tera kaam h ki max bccho ko satisfy krna and bccha satisfy tbhi hoga jab usko cookie >= hunger milegaa thats

bhaii dekh good approach iss ki ya to ek ek cookie le and check krr ki vo bcha lelega then aage bdhta jaa but isme na zroori ni h ki hoga hi hogaa jwb
better iss hme kya chahiee ki jis bcche ki kam bhukh h usko chota dedo naa, taki bda vala bda khaa ske and dono ka pet bhrjaee hme maximum krna tha naa yee
toh sort krdo dono ko and ek ek krke chlte jaoo --> isse tera 2 ptr bhi lggjaega and concept bhi hojaegaa

tc: 0(nlogn+mlogm+min(l,m))
sc:0(1)

 */

class Cookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i=0;
        int j=0;

        while(i<g.length && j<s.length){
            if(g[i]<=s[j]){
                i++;
            }
            j++;
        }

        return i;
    }
}

/* Lemonade Change
bhaii good question tera nimbu soda 5$ ka pdtaa h terko array di gyi h jo ki btati h ki itne itne pese denge log : terko unke khulle bhi dene h if terpss pde h toh (jo tu kmaegaa logo se) if tu sbko pila skta h 
toh true h vrna false h

approach kyaa hoskti h simplee h bhaiii notes ke variable bnale 5,10,20 ke 20 ki bhi zrurt ni h as tjhe vaapis ni dene h so simple 5,10 ke bnale orr bss normal logic add and subtract krta rehh agar ni krr paegaa to false return krdio vrna true hi h itna simple approach h yee
 */

class Lemonade {
    public boolean lemonadeChange(int[] bills) {
        int count5=0;
        int count10=0;

        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                count5++;
            }else if(bills[i]==10){
                if(count5>0){
                    count5--;
                    count10++;
                }else{
                    return false;
                }
            }
            else{
                if(count5>0 && count10>0){
                    count10--;
                    count5--;
                }else if(count5>=3){
                    count5-=3;
                }else{
                    return false;
                }
            }
        }

        return true;
        
    }
}

/* shortest job first 
are bhaii bht lullu burst time diaa h if policy kehti h ki shortest job pehle lgegi and chlegi toh mjhe average waiting time btado of all the processes so how can we ?
sort krdo burst time ki array ko and apna usi array me timer ++ krte krte chalo with elements and then average nikaal do
eg arr: [4,3,7,1,2] --> wt: 4 h

tc: 0(n+nlogn)
public static int avgTime(int arr[]){
        Arrays.sort(arr);
        int timer=0;
        int waitingTime=0;
        int n=arr.length;
        
        for(int i=0;i<n;i++){
            waitingTime+=timer;
            timer+=arr[i];
        }
        
        return waitingTime/n;
        
    }
 */

