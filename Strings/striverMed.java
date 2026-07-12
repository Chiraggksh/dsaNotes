

/* sort character by frequency lc 451

class Solution {
    class Pair{
        char character;
        int frequency;

        public Pair(char character, int frequency){
            this.character=character;
            this.frequency=frequency;
        }
    }
    public String frequencySort(String s) {
        int n=s.length();
        Pair arr[]=new Pair[256];

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(arr[ch]==null){
                arr[ch]=new Pair(ch,1);
            }
            else{
                arr[ch].frequency++;
                

            }

        }

        Arrays.sort(arr, (a, b) -> {
            if(a == null && b == null) return 0;
            if(a == null) return 1;
            if(b == null) return -1;

            return b.frequency - a.frequency;
});

        StringBuilder sb=new StringBuilder();
        int i=0;

        while(i<arr.length && arr[i]!=null){
            Pair p=arr[i];
            char foundch=p.character;
            int foundfreq=p.frequency;

            for(int j=0;j<foundfreq;j++){
                sb.append(foundch);
            }
        
            i++;
        }

        return sb.toString();

        
    }
}
 */

/* lc 1614: maximum learning depths of paranthesis

class Solution {
    public int maxDepth(String s) {
        int max=0;
        int count=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                count++;
                max=Math.max(max,count);
            }
            if(s.charAt(i)==')'){
                count--;
            }
        }

        return max;
        
    }
}
 */

/* roman numerals to integer: lc 13

class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int val=0;
        int i=0;
        int n=s.length();

        while(i<n-1){
            char ch=s.charAt(i);

            if(ch=='I'){
                if(s.charAt(i+1)!='V' && s.charAt(i+1)!='X'){
                    val+=map.get(ch);
                }else{
                    val+=map.get(s.charAt(i+1))-1;
                    i++;
                }
            }
            else if(ch=='X'){
                if(s.charAt(i+1)!='L' && s.charAt(i+1)!='C'){
                    val+=map.get(ch);
                }else{
                    val+=map.get(s.charAt(i+1))-map.get(s.charAt(i));
                    i++;
                }
            }

            else if(ch=='C'){
                if(s.charAt(i+1)!='D' && s.charAt(i+1)!='M'){
                    val+=map.get(ch);
                }else{
                    val+=map.get(s.charAt(i+1))-map.get(s.charAt(i));
                    i++;
                }
            }

            else{
                val+=map.get(ch);
            }

            i++;
        }

        if(i==n-1){
            val+=map.get(s.charAt(n-1));
        }

        return val;

        
    }
} 

this was my approach now
striver: bhai observer krr shanti see dkhegaa to pta lgega jb char chotu h after the big tbhi subtractive pair lgraa h.....andd why u are having loop excessive logicc simple si baat
us char pe value minnus krde and baad me add
simplee hoajegaa


class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int val=0;
        int n=s.length();

        for(int i=0;i<n-1;i++){
            char ch=s.charAt(i);
            char ch1=s.charAt(i+1);

            if(map.get(ch)<map.get(ch1)){
                val-=map.get(ch);
            }else{
                val+=map.get(ch);
            }
        }

        val+=map.get(s.charAt(n-1));
        return val;

        
    }
}
 */

/* String to integer

tu sochra tha for loop lgane ki but no bro isse cases handle krna tough hojata h rather choose normal while loop and jse jse question bolta jaara h vse vse complete krtaa chal 
orr m string builder ka bhi use krra tha but turns out mjhe external ds lene ki koi zrurt ni bhaii seedha number se buildd kroww and new approach rather than using built in function

////iterative approach

class Solution {
    public int myAtoi(String s) {
        int n=s.length();
        int i=0;

        while(i<n && s.charAt(i)==' '){
            i++;
        }
        int sign=1;
        if(i<n && (s.charAt(i)=='+' || s.charAt(i)=='-')){
            sign=(s.charAt(i)=='-') ? -1:1;
            i++;
        }

        long ans=0;

        while(i<n && Character.isDigit(s.charAt(i))){
            int num=s.charAt(i)-'0';
            ans=ans*10+num;

            if(sign*ans<Integer.MIN_VALUE) return Integer.MIN_VALUE;
            else if(sign*ans>Integer.MAX_VALUE) return Integer.MAX_VALUE;
            i++;

        }

        return (int) (sign*ans);
    }
}


///recursive appraoch
class Solution {

    public int helper(String s, int idx, int sign, long ans){
        if(idx>=s.length() || !Character.isDigit(s.charAt(idx))){
            return (int) (sign*ans);
        }

        int digit=s.charAt(idx)-'0';
        ans=ans*10+digit;

        if(ans*sign>Integer.MAX_VALUE) return Integer.MAX_VALUE;
        else if(ans*sign<Integer.MIN_VALUE) return Integer.MIN_VALUE;

        return helper(s,idx+1,sign,ans);


    }

    public int myAtoi(String s) {
        int n=s.length();
        int i=0;

        while(i<n && s.charAt(i)==' '){
            i++;
        }
        int sign=1;
        if(i<n && (s.charAt(i)=='+' || s.charAt(i)=='-')){
            sign=(s.charAt(i)=='-') ? -1:1;
            i++;
        }

        long ans=0;

        return helper(s,i,sign,ans);

    }
}
 */

/* Robin karp algo: lc 686 repeated string match

 yee algo string matching me kaam ati h: eg deta hu if string a="kunal" and string b="approv kunal rahul" isme se kunal check krna h how will u checkk
 brute approach ye ki kunal length slide krte krtee check kroww and then check like sliding window it willl be quadratic 0(n*m)

so can we optimise it? in linear time?
bhaii simple si baat h rather than m hr window ko check krta rhu character by character why not hashcode se check krlu...if hashcode same to chances are high ki hoskta h (as collisions bhi hoskte h different strings can have same code)
ab jse m hashcode dkhta rhugaa isse o(1) me hojaegaa and if same aae to character by character verify krlo bs thats itt it will be around 0(n+m)
rolling hash function implement krte h humm ismee

now hash code generate ksee krte h bhaii?: 
bhai ek base hota h 256 and ek prime number lelo jse hmne lia 101 isse to hum mod krtee h valuess kaa

ab jsee eg deta hu for eg if pattern is abcd-> to uski ascii valuee 97,98,99,100 to ab ese kroww bss 97*256^3 + 98*256^2 + 99*256^1 + 100*256^0 ese krkee jo value aegii uska mod krdoww simple
abcdc hoo to ksee krogee if pattern matching is abcd?: toh simple bhaii apnaa abcd

hoga a*256^3+b*256^2+c*256^1+d mod 101 tohh bsss a ki value htegi, 256 ek ek power bdhgyaa and c is new addition and new value ajaegii
so (prev hash-text[i-1]*h)%101 and then isse remove hojaegaaa
and then step 2-> 256 * prev hash  + text[i+m-1] %101
all this is called rolling hash function

so overall approach hash function bnao: n,m,base, mod, h value bnao 256^size ki
and wh and ph bnaalo

loop chalaalo o to i<m tk and ph=ph*base +s.charAt(i)

normal derivation ki iss formula se ksee huaaa
suppose abcd h to hme chahiee a*256^3 + b*256^2 + c*256^1 + d heinaa

so i took first wh=0
and then wh= 0* 256 + a.....iteration 2 = a*256+b....iteration 3= a*256^2 + b*256 + c and then so on and end iteration me mjhe miljaegaa jo mjhe chahie tha as simple as thatt
and then i=1 to n-m tk krloww check if first ni milta to with the idea jo rolling hash vala btayaa tha bhaiiji


q is lc 28: find the index of first occurence in string

all approaches

if function se kre to:
class Solution {
    public int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);  
    }
}

// now normal brute sliding one approach
class Solution {

    public boolean isEqual(String a, String b){
        int i=0;
        while(i<a.length()){
            if(a.charAt(i)!=b.charAt(i)) return false;
            i++;
        }
        return true;
    }

    public int strStr(String haystack, String needle) {
        int n=haystack.length();
        int m=needle.length();

        if(m>n) return -1;
        for(int i=0;i<n-m+1;i++){
            if(isEqual(haystack.substring(i,i+m),needle)) return i;
        }
        return -1;

         
    }
}

this will result in 0(n*m)

//now robin karp algo with 0(n+m)
class Solution {

    public boolean isEqual(String a, String b){
        int i=0;
        while(i<a.length()){
            if(a.charAt(i)!=b.charAt(i)) return false;
            i++;
        }
        return true;
    }

    public int strStr(String haystack, String needle) {
        int n=haystack.length();
        int m=needle.length();
        int mod=101;
        int base=256;

        if(m>n) return -1;

        int h=1;
        //calculating beforehand, aage kaam aegaa in rolling hash function
        for(int i=0;i<m-1;i++){
            h=(h*base)%mod;
        }

        //now calculating ph and wh
        int ph=0;
        int wh=0;
        for(int i=0;i<m;i++){
            ph=(ph*base+needle.charAt(i))%mod;
            wh=(wh*base+haystack.charAt(i))%mod;
        }

        if(ph==wh && isEqual(needle, haystack.substring(0,m))) return 0;

        for(int i=1;i<=n-m;i++){
            //rolling hash function
            wh=(wh-haystack.charAt(i-1)*h)%mod;
            wh=(256*wh+haystack.charAt(i+m-1))%mod;
            if(wh<0) wh+=mod;
            if(ph==wh && isEqual(needle,haystack.substring(i,i+m))) return i;
        }
        return -1;
    }
}

now lc 686: again similar to this jiske lie itna sb seekha h :

bss main logic iss jse hi tuu dkhleta h ki size tk to rkhni hi pdegi usme bs ye dkhle ki 0 se start hora ya mid se if mid se to ek or brr krna pdegaa elseee noo....normal utne me kaam chl jaegaa

class Solution {

    public boolean isEqual(String a, String b){
        int i=0;
        while(i<a.length()){
            if(a.charAt(i)!=b.charAt(i)) return false;
            i++;
        }
        return true;
    }

    public boolean includes(String a,String b){
        int n=a.length();
        int m=b.length();
        int base=256;
        int mod=101;

        int h=1;
        for(int i=0;i<m-1;i++){
            h=(h*base)%mod;
        }
        int wh=0;
        int ph=0;

        for(int i=0;i<m;i++){
            wh=(wh*base+a.charAt(i))%mod;
            ph=(ph*base+b.charAt(i))%mod;
        }

        if(ph==wh && isEqual(a.substring(0,m),b)) return true;

        for(int i=1;i<n-m+1;i++){
            wh=(wh-a.charAt(i-1)*h)%mod;
            wh=(wh*base+a.charAt(i+m-1))%mod;
            if(wh<0) wh+=mod;
            if(wh==ph && isEqual(a.substring(i,i+m),b)) return true;
        }
        return false;
    }

    public int repeatedStringMatch(String a, String b) {
        int n=a.length();
        String original=a;
        int m=b.length();
        int count=1;

        if(n<m){
            while(a.length()<b.length()){
                a+=original;
                count++;
            }
        }
        if(includes(a,b)) return count;
        else if(includes(a+original,b)) return count+1;
        else return -1;

    }
}
good appraoch janaab
 */

/* KMP algo
yee bhi search algo hi h bhaijii normal brute we knoww kse lgtiii h and tc 0(n*m)

thought process behind this: 
text jsee h -> abababd and pattern is-> ababd now our work iss ki bhaii ye dkho  jse jse hum i and j check krtee rhee and end me jake character mismatch agya to brute me hum dobara i and j ko shuru see krre the heinaa
aisa mtt kroww...just findd aisi konsi length h jisme pattern ka prefix and suffix same hojaegaa : so it will help you in finding ki if suffix same h utna to utna to ho hi jaegaa and then check characters again

isi ko lps pattern btatee h humm lps[j]=0 to j me longest prefix and suffix equal length h jiski
now how to calculate lps? yee lps pattern me hi nikaalna h hmee bhaiji

eg aba ka lps hoga 1 kyuki ab nd ba fully theek ni h
ab iska fydaa kyaa hua bhaii bht sahi ni hgya ki i ko piche jana hi ni pdaa and j ko bhi bss pattern se piche ni jaana pdaa it went so smooth
 
lps code ksee likhoge? 
code se phle intuition dkhoww bhaii very clever approach h iss algo ki:

assume pattern is aaacaaaa --> now lps[0] to 0 hi hogi and max too 0...then 1 p aae abhi tk max 0 pattern[max]==pattern[i] so max+1 krdow and add krdow
then itna to h hi prefix suffix m +1 krke check kruga so pattern [1]==pattern[2] so max=2 hojaegaa 
now pattern [2]!= pattern [3] so m abb lps[2-1] check kruga 

pseudo code: len=0 lps[0]=0 then i=1 to n tk jaoo and then if(pattern[i]==pattern[len]) to len++, lps[i]=len and then i++ and if not to length ko update krow if(len!=0)length=lps[len-1] else lps[i]=0, i++ krdoww and thats itt janaab
bss yehi chahiee jeewan me

lps donee ab bss hme kmp algo krnaa h heinaa:
if(j==m) means pattern milgya h and first idx? normal apna i-m krdooo if 1 based to +1 krdenaaa ji
if sare occurences nikaalne h to simple apna lps[j-1] jo value h vahaa bhjdowww....

i=0 and j=0 while(i<n)-> to if(a.i==b.j) to i++ and j++ and if j==m to found result me daldo...j=lps[j-1] else if pattern[j]!=text[i] then j=lps[j-1] if j!=0 else i++

just one doubt: why cant we do len-- and len=lps[len-1] aisa kyu krre h humin lps function?
We cannot use len--, we have to do len=lps[len-1].
The logic behind this is that let's say upto some
index i, len is 10, that means that prefix of length 10 characters is equal to the suffix (upto i) of 10 characters,
Now let's say at the index 9(i.e length 10) if the Ips[9] is let's say 3, that means that the prefix of the length 3 is equal to suffix of length 3 (upto index 9), which in turn would mean that those same three characters will be present in the suffix of length 10 (upto i) as the whole string of length 10 (from 0) is repeated at the end as the suffix till index i, this is the most important part of this logic (remember this)
With all this in mind if we want to find lps[i+1] and s[i+1]!=s[len], since we know that the last three characters(ie. i,i-1,i-2) are equal to the first three characters from O and also equal to the last three characters upto index 9 (from the above point marked as remember this), so if we check at index 3(i.e length 4) and it matches with s[i+1], we can have the lps[i+1]=4. This will be achieved if we set the len to lps[len-1], i.e set the length to the length of the longest prefix suffix pair, at the index len-1, then apply the basic idea of kmp.
Also with doing len--, with duplicates present
we can incorrectly match s[i]=s[len] at some higher len value, where prefix might not be equal to suffix.


there fore code for this: tc : 0(m+n) hogiie

class Solution {
    int lps[];
    
    public void findLps(String pat){
        lps[0]=0;
        int n=pat.length();
        int len=0;
        int i=1;
        while(i<n){
            if(pat.charAt(i)==pat.charAt(len)){
                len++;
                lps[i]=len;
                i++;
            }else{
                if(len!=0){
                    len=lps[len-1];
                }else{
                    lps[i]=0;
                    i++;
                }
            }
        }
    }
    
    ArrayList<Integer> search(String pat, String txt) {
        // code here
        int i=0;
        int n=txt.length();
        int j=0;
        int m=pat.length();
        lps=new int[m];
        
        findLps(pat);
        ArrayList<Integer> ans=new ArrayList<>();
        
        while(i<n){
            if(txt.charAt(i)==pat.charAt(j)){
                i++;
                j++;
            }
            
            if(j==m){
                ans.add(i-j);
                j=lps[j-1];
            }else if(i<n && txt.charAt(i)!=pat.charAt(j)){
                if(j!=0){
                    j=lps[j-1];
                }else{
                    i++;
                }
            }
        }
        
        return ans;
    }
}

 */

/* min insertion to make string palindrome
 see on dp on strings
 */

/* lc 165: compare version numbers:

isme bhaijii ek cheez h sikhne ki: whenever u do split(".") iska ek alg meaning hota h regex me it means match every single character takes all so how can i use it for my code?
so sbko ek separator ki trh manleta h all characters in a string so at the end u get an empty array paiji

regex ke many special symbols hote h for eg: 
.
*
+
?
[
]
(
)

how to escape them?: for dot we do \. but isse phle \\. krna hota h kyuki java ko lgega separator hmara \. h jbki i want ki separator sirf . hoe so u send as string \\. java converts it into \. agar \\ krtaa to bhi \ ki trhh araa hotaa
yee kaam hota h mainly  

another approach: jb bhi baantna hoe to tokens mee baantdo
import krdo import java.util.StringTokenizer;

and then function me StringTokenizer=new StringTokenizer(version,"."); and isme function hota h hasMoreTokens() and tokenizer.nextToken()

import java.util.StringTokenizer;
class Solution {
    public int compareVersion(String version1, String version2) {
        List<String> v1 = getTokens(version1);
        List<String> v2 = getTokens(version2);
        
        int m = v1.size();
        int n = v2.size();
        
        int i = 0;
        while (i < m || i < n) {
            int a = i < m ? Integer.parseInt(v1.get(i)) : 0;
            int b = i < n ? Integer.parseInt(v2.get(i)) : 0;
            
            if (a > b)
                return 1;
            else if (b > a)
                return -1;
            else
                i++;
        }
        return 0;
    }
    
    private List<String> getTokens(String version) {
        StringTokenizer tokenizer = new StringTokenizer(version, ".");
        List<String> versionTokens = new ArrayList<>();
        while (tokenizer.hasMoreTokens()) {
            versionTokens.add(tokenizer.nextToken());
        }
        return versionTokens;
    }
}

code for another approach
 */

/* count and say function lc 38

class Solution {

    public String rle(String s){
        StringBuilder sb=new StringBuilder();
        char ch=s.charAt(0);
        int count=1;

        int n=s.length();
        int i=1;

        while(i<n){
            if(s.charAt(i)==ch){
                count++;
                i++;
            }else{
                sb.append(Integer.toString(count));
                sb.append(ch);
                ch=s.charAt(i);
                count=1;
                i++;

            }
        }
        sb.append(Integer.toString(count));
        sb.append(ch);

        return sb.toString();
    }



    public String countAndSay(int n) {
        if(n==1){
            return "1";
        }
        String s=countAndSay(n-1);
        return rle(s);
    }
}

tc: 0(2^n) and sc 0(2^n)
 */