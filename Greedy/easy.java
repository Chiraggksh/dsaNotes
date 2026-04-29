package dsaNotes.Greedy;
import java.util.*;

//dp valee solve krr: valid paranthesis, jump game 2, min coins, 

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

/* valid paranthesis checker
bhaii terpee 3 characters h bss () and * ....ye * koi bhi jagah lee skta h either empty,( or ) your work is to tell ki valid h ya ni
jo bhi string hogii : lc 678

chal shuru se sochte h agar terko sirf () hi diee hotee no asterick toh kyaa krtaa vahi same approach ki ( aara h toh count++ and ) aara h count--
rightt and end me check krlege ki count=0 hona chahiee and ek edge case ki jse hi count<0 hojaega means ) agyaa h so fail hojaega kyuki iska opening one kch h hi nii

ab baat agyi ki * jb aega toh kse check kregaa maybee tryout all the combinations? ki 3 possible values hoskti h apna count ese tweak krr ki values vse hi ajae and then we can check ek ne bhi agar true dedia means bngya hmara to kaam no?

class Solution {

    public boolean checkValidString(String s) {
        return helper(s, 0, 0);
    }

    public boolean helper(String s, int idx, int balance) {

        // invalid case
        if (balance < 0) return false;

        // base case
        if (idx == s.length()) {
            return balance == 0;
        }

        char ch = s.charAt(idx);

        if (ch == '(') {
            return helper(s, idx + 1, balance + 1);
        } 
        else if (ch == ')') {
            return helper(s, idx + 1, balance - 1);
        } 
        else { // ch == '*'
            // 3 choices:
            // treat '*' as '(' OR ')' OR empty
            return helper(s, idx + 1, balance + 1) ||   // '* as ('
                   helper(s, idx + 1, balance - 1) ||   // '* as )'
                   helper(s, idx + 1, balance);         // '* as empty'
        }
    }
}

ye hoga bhaiii codee isska recursion agar lgaee tohh but ye brute force appraoch h

tc:0(3^n) and sc:0(n) hogaa

now this can be optimised with dp: to tc:0(n^2) and apna sc bhi 0(n^2) and further tabulation and everything but isme learn about thattt

okayy noww: stick to brute hme pta h vahi count vala method lgaegee but issue ye h ki bkc * me kse kregee humm 3 possible way honge rightt
bhaii good approach thisss iss max and min valuee leke chloo instead of having count i can have max and min

hum pta h brr brr min and max kyu rkhre h? dekhh meri btt one thing is pakki ( aegaa to add hi hogaa toh min me b add and max me b add and similarly ) ka bhi yahi scene h
but the main thing iss ki bkc agarrr * aata h toh either we can use for our advantage yaa kchh bhi aisa bhi hoskta h phlee ( bht agye ho toh close krnee ke lie -1 krdo and aisa bhi hoskta h aage ) bhttt ho toh +1 krdo dono cases lete chalo
iff in case min -1 hojata h means ) extra lgadiaa hmne toh 0 krdoo : 0 sirf isi case me hogaaa so sortedd baatcheett hmnee logic smjhaa ki mkccc yee min max krr hi kyu rhe h humm ab smjha? future ka bhi dkhte chl rhee h ki + krta rhaa and aage ))) zyada aegee toh 0 hojaegaaa hmara sherr orr min hmesha max se kam ya equal hi hoga toh bss hmne min==0 se check krliaa simplee

consider this eg: ()*)*() --> abb dekh ek hmne rkha h min and ek rkha h max
jse ( aya --> min and max dono 1 bngyeee
jse ) ayaa --> min and max dono 0 bngyee
jse * ayaa now 3 possible cases: -1 discard hojaegaa so bchta h 0 and 1 hmne kia vooo
jse ) aaya toh min bnjaegaa -1 discarded and max bnjaegaa 0 islie dono ko zero maan lenge
now again * toh range will be 0 and 1
then ( --> range will be 1 and 2
and then ) this so range will be 0 and 1 

as range is 0 and 1 : ek mein zero aaya h naa means this is possiblee
so eventually we are not maintaing count but rather range of count ki ittni possibilities me kitnaa jaa skta h if us range me 0 lie krta h mtlb mst baat butt ni krta toh hm

jse one more eg:
(**( --> min and max started 0
( --> min 1 max 1
 * --> min ki range 0 and max ki range 2
* --> min ki range 0 and max ki range 3 hojaegiii
and jse hi ( aegaaa : min+1 and max+1 hojaegii and if min==0 || max==0 hoga tbhi truee hoga vrnaa ni thats the approach bhaii

bss ek edge case dhyaan rkhnaa bhaii ki max kbhi -1 ni hona chahiee kyuki vo hgya meanss aage koi valuee h hi ni abhi tk hum min ko -1 se 0 me kyu krre the coz we knew ki aage max me kch to valuee h kch to kaam chl jaega but agar max hi -1 hojaegaa meanss holiaa kaam nikl aao thats it false

so converted recursive to linear so tc:0(n) and sc:0(1) thats itt
 */

class ValidParanthesis {
    public boolean checkValidString(String s) {
        int min=0;
        int max=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                min=min+1;
                max=max+1;
            }else if(s.charAt(i)==')'){
                min=min-1;
                max=max-1;
            }else{
                min=min-1;
                max=max+1;
            }

            if(min<0){min=0;}
            if(max<0){return false;}
        }
        return min==0;
    }
}

/* Fractional Knapsack

bhaii terko array di hui h jisme ek toh bag h W weight kaa and your work iss to maximise its profit 
eg: 100,20 60,10 100,50 200,50 yee h value and uski weight and u can also take fraction of the items hence fractional knapsack and weight given is 90

bhaii vahi ratio lele so that ek ki real valuee pta lge and then we can sort descending one se and can keep on adding profits

class Item {
    int value, weight;

    Item(int value, int weight) {
        this.value = value;
        this.weight = weight;
    }
}

class Solution {

    public static double fractionalKnapsack(int capacity, Item[] items) {
        
        // Sort items based on value/weight ratio in descending order
        Arrays.sort(items, (a, b) -> 
            Double.compare((double)b.value / b.weight, (double)a.value / a.weight)
        );

        double totalValue = 0.0;

        for (Item item : items) {
            if (capacity >= item.weight) {
                // Take full item
                totalValue += item.value;
                capacity -= item.weight;
            } else {
                // Take fractional part
                totalValue += ((double)item.value / item.weight) * capacity;   //always take double    
                break; // knapsack is full
            }
        }

        return totalValue;
    }
    tc: 0(nlogn+n) and sc:0(1) or 0(n) depending on case 
 */

/* Minimum coins lc 322
bhai terko denominations di hui h coins ki ye ye chlege and amount de rkhi h your work iss ki kam se kam peso mee kaam bnjaeeee
and sare peseee hojaeee sort if ni hue toh -1 krdoo

eg: Example 1:

Input: coins = [1,2,5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1
Example 2:

Input: coins = [2], amount = 3
Output: -1
Example 3:

Input: coins = [1], amount = 0
Output: 0

how will u ? if u thinking ki mkc sort krleta hu and ye logic lgaduga ki max se jb tk hore h tb tk and modulus toh rukjaa eg deta hu 
Example:
coins = [1, 3, 4], amount = 6

Greedy picks:

4 → remaining 2
1 + 1 → total coins = 3 ❌

Optimal:

3 + 3 → total coins = 2 ✅

yee good edge case thaa 

now striver explanation?

yee mnee bina explanantion dkhheee code likha tha
class Solution {
    public int coinChange(int[] coins, int amount) {
        Arrays.sort(coins, (a,b)-> b-a);
        int count=0;

        for(int i=0;i<coins.length;i++){
            if(coins[i]<amount){
                count+=amount/coins[i];
                amount=amount%coins[i];
            }
            if(amount==0){return count;}
        }
        return -1;
    }
}

but the thing isss it will fail so dp lgegaaa ismeee bhiii 

 */

