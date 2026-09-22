/* lc 2452 : words within 2 edits of dictionary

bhai iske constraint bht chotee h sooo aram se apnaa ek ek krkee checkk krrr brute force se question solve krr that would be besthht
trie ni lgaegeee hum -- tb use krte jb prefix matching hotiii 

class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> result = new ArrayList<>();

        for (String query : queries) {

            for (String s : dictionary) {
                int diff = 0;

                for (int i = 0; i < query.length(); i++) {
                    if (query.charAt(i) != s.charAt(i)) {
                        diff++;
                    }

                    if (diff > 2)
                        break;
                }

                if (diff <= 2) {
                    result.add(query);
                    break;
                }
            }
        }

        return result;
    }
}

normal brute approach tc:0(n*q*d)
 */

/* lc 3838: weighted word mapping

class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder sb=new StringBuilder();

        for(String word:words){
            int sum=0;
            for(int i=0;i<word.length();i++){
                char ch=word.charAt(i);
                sum+=weights[ch-'a'];

            }
            sum=sum%26;
            sum=25-sum;
            sb.append((char)(sum+'a'));
        }

        return sb.toString();
    }
}

bhaii isme learning kaa yee tha ki jb bhi mjhe character milta h and if i need to find its index i generally do ch-'a' isse array me index and baaki jagah bhi miljata h 
now what if i have to convert into character so i can just do (char) num+'a' isse vo convert krdeta h letter mee good learning

 */

/* lc 3612: process strings with special operations 1 

bhaii simple easy marked h yee to jo jo bolaa h bss vo krdoww simple implementation based h bss yee dkhna h delete and reverse ksee krte h and whats its time and space complexity?
dekhhh main thing here iss time complexity: 

baaki sabme 0(1) h tc but ab dkhh and soch if a#### aisa kch hota to hmari value phle a hoti then aa then aaa then aaaa....means 1,2,4,8,16 aisa kchh right--> 2^5 hoga sum ismee means n hote to 2^n thats itt
or agar mathematically b dkhega to sum of gp so we can say -> 2^0+2^1+2^2+2^3 ese eseee to formulaa: a* r^(n-1) r -1 soooo 2*2(n-1)/1 so overall 2^n thats itt 
and vse hiii sc: 0(2^n)

class Solution {
    public String processStr(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(ch=='*'){
                if(sb.length()>0)  sb.deleteCharAt(sb.length()-1);
            }
            else if(ch=='#') sb.append(sb.toString()); //this will result in 2^n kyuki it is somehow forming GP 2->4->8->16 etc
            else if(ch=='%') sb.reverse();
            else sb.append(ch);
        }

        return sb.toString();
    }
}
 */

/* lc 3756 concatenate-non-zero-digits-and-multiply-by-sum-ii

brute approach bhaii tle dedegaa:

class Solution {

    int mod=(int)1e9+7;

    public int func(String s){
        StringBuilder sb=new StringBuilder();
        long sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            sum+=ch-'0';

            if(ch!='0'){
                sb.append(ch);
            }
        }
        long x=sb.length()==0? 0: Integer.valueOf(sb.toString());
        

        return (int) ((x*sum)%mod);
    }

    public int[] sumAndMultiply(String s, int[][] queries) {
        int n=queries.length;
        int ans[]=new int[n];

        for(int i=0;i<n;i++){
            String newS=s.substring(queries[i][0],queries[i][1]+1);
            ans[i]=func(newS);
        }
        return ans;  
    }
}

this was my approach

but optimal: i just need sum of non zero and digits chahie heina? sum to pta h easy constant time me nikal skta h array bnalo of cumulative sum and then minus krlegaa tumhe substring ka sum miljaegaa bhaiiji
ab btt krte h ki digit kse bnaegee (means x) but in constant approach me sochskte h?
ki brr brr range na lgani pdeee? hmmmm.....

bhaii simple si btt int arr bnao orr usme num*10+digit bnate jao if 0 ni h too ye bhi array bnaliii now if 1240 h right tk and left-1 me h 12 to hme chahie 40....we can do so by 1240-1200 (1240-12*10^2)
ab bt ati h 10^k chahiee k means non zero numbers so bhaii ye bhi hojaegaa simplee apna isi loop me kya yee store ni krrskte iss particular idx tk kitne non zero elements h haa?
yes we cann bhaiiii so bss vahi krna h

and then apna pow 10 ki array bhi bnaloo so that easier hojaee apna kaam...constant time me nikaal paao anss uska thats itt
kyuki pow(10,k) bhi timee legaa h better phle se stored rkho

dhyaan rkhnaa bs mod bnaee rkhna thats itt
class Solution {
    long mod=(long) 1e9+7;
    public int[] sumAndMultiply(String s, int[][] queries) {
        int n=s.length();
        long sum[]=new long[n];
        long numbersBuild[]=new long[n];
        int nonZeroCount[]=new int[n];
        long pow10[]=new long[n+1];

        sum[0]=s.charAt(0)-'0';
        numbersBuild[0]=s.charAt(0)-'0';
        nonZeroCount[0]=s.charAt(0)=='0'? 0: 1;
        pow10[0]=1;

        for(int i=1;i<n;i++){
            char ch=s.charAt(i);
            sum[i]=(sum[i-1]+ch-'0')%mod;
            if(ch=='0'){
                numbersBuild[i]=numbersBuild[i-1];
                nonZeroCount[i]=nonZeroCount[i-1];
            }else{
                numbersBuild[i]=(numbersBuild[i-1]*10+(ch-'0'))%mod;
                nonZeroCount[i]=nonZeroCount[i-1]+1;
            }
            pow10[i]=(pow10[i-1]*10)%mod;
        }
        pow10[n]=(pow10[n-1]*10)%mod;

        int m=queries.length;
        int ans[]=new int[m];

        for(int i=0;i<m;i++){
            int l=queries[i][0];
            int r=queries[i][1];

            long sumInterval=(sum[r]-(l==0? 0: sum[l-1])+mod)%mod;
            int sizeNonZero=nonZeroCount[r]-(l==0? 0: nonZeroCount[l-1]);
            long left=(l==0)?0:(numbersBuild[l-1]*pow10[sizeNonZero])%mod;
            long x=(numbersBuild[r]-left+mod)%mod;

            ans[i]=(int)((x*sumInterval)%mod);
        }

        return ans;   
    }
}

tricky part was implementation bhaii isme mod ko kse kya krna h: dhyaan rkhna jb negative hone lge value to add with mod and then do %mod thats itt




 */

/* lc 1392: hard question on kmp algo (just implement lps function)

class Solution {
    public String longestPrefix(String s) {
        int n=s.length();
        int lps[]=new int[n];

        lps[0]=0;
        int len=0;
        int i=1;
        while(i<n){
            if(s.charAt(i)==s.charAt(len)){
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


        return s.substring(0,lps[n-1]);
    }
}
 */

/* lc 49: group anagrams:

bro i did this approach sb pass bhi hgyaa but tle agya end me

class Solution {
    public boolean check(String a, String b){
        int arr[]=new int[26];
        for(int i=0;i<a.length();i++){
            char ch=a.charAt(i);
            arr[ch-'a']++;
        }
        for(int i=0;i<b.length();i++){
            char ch=b.charAt(i);
            arr[ch-'a']--;
        }

        boolean allZeroes=Arrays.stream(arr).allMatch(el-> el==0);
        return allZeroes;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        int n=strs.length;
        int vis[]=new int[n];

        for(int i=0;i<n;i++){
            if(vis[i]==1) continue;
            List<String> temp=new ArrayList<>();
            for(int j=0;j<n;j++){
                if(vis[j]!=1 && check(strs[i],strs[j])){
                    vis[j]=1;
                    temp.add(strs[j]);

                }
            }
            ans.add(temp);
        }

        return ans;
    }
}

now :
another approach

with sorting: jitni bhi string words h unkoo sort krlow...normal map leleo....string mapping to vector of strings and bss answer me dalte rhoo
but iski tc bdh jaegi if n elements to sorting n*mlogm hojaega....and

//T.C : O(n*klog(k))  (n = size of input, k = maximum length of a string in the input vector)
//S.C : O(n*k)
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr = new String(charArray);

            if (!map.containsKey(sortedStr)) {
                map.put(sortedStr, new ArrayList<>());
            }

            map.get(sortedStr).add(str);
        }

        return new ArrayList<>(map.values());
    }
}

//without sorting: tc will be n*k(max size of word)
bhai simple si btt main sorting me hi dikkt hori h naa to apna 26 size ka array populate kro and then traverse from beginning to sort thats it no?

class Solution {
    public String getSorted(String s){
        int arr[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<26;i++){
            for(int j=0;j<arr[i];j++){
                sb.append((char)(i+'a'));
            }
        }

        return sb.toString();

    }

    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map=new HashMap<>();

        for(String s: strs){
            String s1=getSorted(s);
            if(!map.containsKey(s1)){
                map.put(s1,new ArrayList<>());
            }
            map.get(s1).add(s);
        }

        return new ArrayList<>(map.values());

    }
}

//one more thing aap ye last loop ese bhi likhskte thee
for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                newS.append(String.valueOf((char) (i + 'a')).repeat(count[i]));
            }
        }

 */

/* lc 3517 & 3518 : smallest palindromic rearrangement 1 and 2

part 1 was ezzz:
this was my approach

class Solution {
    public String smallestPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        int arr[]=new int[26];
        char mid='a';
        boolean odd=false;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }

        for(int i=0;i<26;i++){
            if(arr[i]%2==1){
                    mid=(char)('a'+i);
                    odd=true;
                    arr[i]=arr[i]-1;
            }
            if(arr[i]/2>0){
                for(int j=0;j<arr[i]/2;j++){
                    sb.append((char) ('a'+i));
                }
                arr[i]=arr[i]/2;
            }
        }

        if(odd){
            sb.append(mid);
        }

        for(int i=25;i>=0;i--){
            for(int j=0;j<arr[i];j++){
                    sb.append((char) ('a'+i));
                }
        }

        return sb.toString();


    }
}

and mik bhaii ki bhi bdhiaa thi....

dekhh zahir si btt brute to chlega ni: string ka-> permutation nikalo-> filter palindrome -> sort -> choose kth....

sare permutation ka tc n! hojataa h to bhtt hrktee hojaegaaa bhaiiii

so hme bina sare permutation ko bnaee nikaalna h hmee

we knww palindrome is center k arounddd mirror image hotaa h....mid store krlo character apna....
left side dkhlooo bss....arr[i]/2 krlooo.... xxyz aisaaa h manle left to kitne options honge? obvv bhaiii 4!/2! heinaaa bcz of repetition

so total ways nikl aegee....total 12 ways....
x fix kiaa first mee to 6 possibility
y fix kia to 3!/2...3
z fix kia to 3

if greater than k to x se bne to dkho hi mtt...aage dkhoo apna heina.....then x ni hua to y ko fix krke dkhaa and then checkk kiaa hmne....3!/2! so 3 possible ways hence if k=8 hota to ans iske beech aara hotaa
if k>total permutation so return just "" kyuki possible ni hogaa vooo

ab dkh pehla character fix huaa to aage kya krega?: aage fix krr and again permutation krr and check krtaa reh.....

full story: array bnao freq -> odd check krlo and uska half bnalo phle arr[i]/2 krke..then total permutation nikaalo and then apna calculate krooo if extra to return ""
fir apnaa check krtee jao ek ek character ko set krke...shuru se ki kitne bnre h if ways se upr h to ways minus kroo and aage dkho if ni to aage jaooo aage vale characters peee thats itt

code: n ...if n orr to character mid and mid=s[n/2];
half chahiee....vactor me half daldo...string bnaii halfResult " " and half=n/2

for(int  i=0 to i<half) position fill krdo {
  for(j=0 to 26) if arr[j]>0 to count[j]-=1 and then find ways...(remaining pos!/sbki freq)..if(k<=ways) to halfResult me add krdow apna [j] character and break else k=k-ways and count[j]++ krdo vapis kyuki vo character ni h apna result me at that position
  then halfResult+mid+reverse thats ittt 
}


ways ka function kse bnaoge?: if u thinking rem!/freq! sbka krne chloge to bhtt halat khrb hojaegiii
main cheez yahi to seekhne ki bby boii: 

if yxxz...toh x ke lieee 4C2 * 2C1 * 1C1



class Solution {

    public long nCr(int n, int r){
        r=Math.min(r,n-r);
        long ans=1;

        for(int i=0;i<r;i++){
            ans=ans*(n-i);
            ans=ans/(i+1);
            if(ans>1000000) return 1000001;
        }
        return ans;
    }
    public long findWays(int arr[], int letters){
        long ans=1;
        for(int i=0;i<26;i++){
            if(arr[i]>0){
                ans=ans*nCr(letters,arr[i]);
                letters=letters-arr[i];
                if(ans>1000000) return 1000001;
            }
        }
        return ans;
    }
    public String smallestPalindrome(String s, int k) {
        int n=s.length();
        boolean mid=false;
        char midEl='a';
        if(n%2==1){
            mid=true;
            midEl=s.charAt(n/2);
        }
        int arr[]=new int[26];
        int half=n/2;
        
        for(int i=0;i<half;i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<half;i++){
            boolean found=false;
            for(int j=0;j<26;j++){
                if(arr[j]>0){
                    arr[j]--;
                    long ways=findWays(arr,half-i-1);
                    if(ways>=k){
                        found=true;
                        sb.append((char)(j+'a'));
                        break;
                    }else{
                        k-=ways;
                        arr[j]++;

                    }
                }
            }
            if(!found) return "";
            
        }

        String firstHalf=sb.toString();
        if(mid) sb.append(midEl);
        sb.append(new StringBuilder (firstHalf).reverse());

        return sb.toString();
    }
}

good approach bhaii bss jse hi value bdheee apna cap lgadooo thats itt

mik bhai ne ksee kiaa yee bhi dkhege kal:

 */

/* lc 3720 & 3734: lexographically smallest non palindromic/palindromic permu greater than target

brute: sare permutation nikaalo and check krooo ek ek krkeee
 
approach: ek cheez pakki h bhaiii jsee hi tjhe breakpoitn milgya jaha se bda krna h uskee bdd tera sb sorted way me aegaaa
          b se equal yaaa bdaa likhskte h hum....

this approach below wont work as mne sirf greedy lgayaa, backtrack ka logic ni lgayaaa
class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int arr[]=new int[26];
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }

        int idx=0;
        StringBuilder sb=new StringBuilder();
        if(s.compareTo(target)!=0){
            while(idx<n && arr[target.charAt(idx)-'a']>0){
            arr[target.charAt(idx)-'a']--;
            sb.append(target.charAt(idx));
            idx++;
        }
        }
        

        if(sb.length()==n) return "";
        int i=(target.charAt(idx)-'a')+1;
        while(i<26){
            if(arr[i]>0){
                arr[i]--;
                sb.append((char)(i+'a'));
                break;
            }
            i++;
           
        }

         if(i==26) return "";


        for(int j=0;j<26;j++){
            if(arr[j]>0){
                sb.append((char)(j+'a'));
            }
        }

        return sb.toString();

    }
}

mne bhaii same approach dkhii ki jb tk same h tb tkk kroww and jse hi same khtm hojate h tbb tum bda vala character daldo and then sorted fashion me daldo as it isss
mik bhaiya:
character wise chloo ek ek krkee equal yaa bdaa hosktaa h, as chota character ni daalskte jb tk strictly greater ni hojataa tbhi aap smaller leskte ho if strictly greater naa horha hooo
  
but isme ek corner case: jis approach se m try krra thaaa

1) dont rush by filling largest ek dum se + jitna lmba equal krr pare ho utna kro + else longest which is available

but case yee h: backtrack krna pdegaaa when things get equal, smalll....did explore and then undo when ans ni milaaa
m bss yahin fail krra thaaa

mixture of : backtracking + greedy
try s=dabc and target=abcd

s=baba and target=bbaa isme backtrack krke b ni aapaegaa hence return ""

so just add backtracking and also write iterative version for this:


class Solution {
    int arr[];
    int n;
    
    public String helper(int idx, boolean greater, String s, String target, StringBuilder sb){

        if(idx<0){
            return "";
        } 

        if(greater){
            for(int i=0;i<26;i++){
                while(arr[i]>0){
                    sb.append((char)(i+'a'));
                    arr[i]--;
                }
            }
            return sb.toString();
        }

        if(idx==n && greater==false){
            return helper(idx-1,false,s,target,sb);
        }

        if((sb.length()-1)==idx){
            char ch=sb.charAt(sb.length()-1);
            sb.deleteCharAt(sb.length()-1);
            arr[ch-'a']++;
            int gIdx=(int)(ch-'a')+1;
            for(int i=gIdx;i<26;i++){
                if(arr[i]>0){
                    sb.append((char)(i+'a'));
                    arr[i]--;
                    greater=true;
                    break;
                }
            }

            if(greater){
                return helper(idx+1,true,s,target,sb); 
            }else{
                return helper(idx-1,false,s,target,sb);
            }

        }

        if(arr[target.charAt(idx)-'a']>0){
            sb.append(target.charAt(idx));
            arr[target.charAt(idx)-'a']--;
            return helper(idx+1,false,s,target,sb);
        }else{
            int gIdx=(int)(target.charAt(idx)-'a')+1;
            for(int i=gIdx;i<26;i++){
                if(arr[i]>0){
                    sb.append((char)(i+'a'));
                    arr[i]--;
                    greater=true;
                    break;
                }
            }

            if(greater){
                return helper(idx+1,true,s,target,sb); 
            }else{
                return helper(idx-1,false,s,target,sb);
            }


        }
    }
    public String lexGreaterPermutation(String s, String target) {
        arr=new int[26];
        n=s.length();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }
        StringBuilder sb=new StringBuilder();

        return helper(0,false,s,target,sb);
    }
}

this worked well yee mne khuddseee likhaa huihuihui good appraoch


now palindromic vala question: lc 3734


class Solution {
    int arr[];
    int n;
    public String helper(int idx, boolean greater, boolean isOdd, String s, String target, StringBuilder sb){
        if(idx==-1){ return "";}

        if((sb.length()-1)==idx){
            int tempL=sb.length();
            char ch=sb.charAt(sb.length()-1);
            sb.deleteCharAt(sb.length()-1);
            if(tempL==n/2+1){
                arr[ch-'a']+=1;
            }else{
                arr[ch-'a']+=2;
            }
            int gIdx=(int)(ch-'a')+1;
            for(int i=gIdx;i<26;i++){
                if((arr[i]>=2) || (sb.length()==n/2 && (arr[i]==1))){
                    sb.append((char)(i+'a'));
                    arr[i]=Math.max(0,arr[i]-2);
                    greater=true;
                    break;
                }
            }

            if(greater){
                return helper(idx+1,true,isOdd,s,target,sb); 
            }else{
                return helper(idx-1,false,isOdd,s,target,sb);
            }

        }


        if(greater){
            int oddIdx=-1;
            for(int i=0;i<26;i++){
                if(arr[i]%2!=0){
                    oddIdx=i;
                }
                while(arr[i]>=2){
                    sb.append((char)(i+'a'));
                    arr[i]=Math.max(0,arr[i]-2);
                }
            }
            if(oddIdx!=-1){
                sb.append((char)(oddIdx+'a'));
            }
        }

        if ((!isOdd && sb.length()==n/2) || (isOdd && sb.length()==n/2+1)){
            if(!isOdd){
                StringBuilder tempSb=new StringBuilder(sb);
                String newS=tempSb.reverse().toString();
                sb.append(newS);
            }else{
                char ch=sb.charAt(sb.length()-1);
                sb.deleteCharAt(sb.length()-1);
                StringBuilder tempSb=new StringBuilder(sb);
                String newS=tempSb.reverse().toString();
                sb.append(ch);
                sb.append(newS);
            }
            if(greater || target.compareTo(sb.toString())<0){
                
            return sb.toString();

            }else{
                int n=sb.length()/2;
                for(int i=0;i<n;i++){
                    sb.deleteCharAt(sb.length()-1);
                }
                return helper(idx-1,greater,isOdd,s,target,sb);
            }
            
        }

        
        if((arr[target.charAt(idx)-'a']>=2) || (sb.length()==n/2 && (arr[target.charAt(idx)-'a']==1))){
            sb.append(target.charAt(idx));
            arr[target.charAt(idx)-'a']=Math.max(0,arr[target.charAt(idx)-'a']-2);
            return helper(idx+1,false,isOdd,s,target,sb);
        }else{
            int gIdx=(int)(target.charAt(idx)-'a')+1;
            for(int i=gIdx;i<26;i++){
                if((arr[i]>=2) || (sb.length()==n/2 && arr[i]==1)){
                    sb.append((char)(i+'a'));
                    arr[i]=Math.max(0,arr[i]-2);
                    greater=true;
                    break;
                }
            }

            if(greater){
                return helper(idx+1,true,isOdd,s,target,sb); 
            }else{
                return helper(idx-1,false,isOdd,s,target,sb);
            }


        }
    }
    public String lexPalindromicPermutation(String s, String target) {
        arr=new int[26];
        n=s.length();
        int odd=0;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }
        for(int i=0;i<26;i++){
            if(arr[i]%2!=0){
                odd++;
            }
        }
        if(odd>1) return "";
        boolean isOdd=false;
        if(odd==1){
            isOdd=true;
        }
        StringBuilder sb=new StringBuilder();
        return helper(0,false,isOdd,s,target,sb);
    }
}

 */

/* lc 1520 max num of non overlapping substrings

bhaiii jb bhi ese arrays yaa kch questions aate h 
for eg: subarrays to dp sbse last me socha krow (subsequence hota to sochte), think in sliding window...greedy...2ptr...aisa kch soch skte ho
 
explanation for this question:
bhaijii aapko substring me sare characters chahiee heinaa.....means aapko last idx of character ko store rkhna pdegaa ab apko ye b dkhna pdega ki particular substring mee koi bhi character phle naa aarkhaa ho
coz usse vo invalid hojaegiii


so overall u need to store start and end idx... and then aap dimaag lgaogee....u need to have updated idx for every character ki uss substring me aage to koi ni jara naa
and updated ke sath sathh yee bhi check ki vo invalid to ni h naa ki isse substring bn hi naa pari ho.....eg "aedfadda" agar aap d se start kroge to invalid bnegi
kyuki a phlee aa chukaa h hence u need to check that so for all character ka loop lgaogee and then krogeee uske start se end me if koi aage aata h to s[i] bdhaadogee elseee phle aata h tooo invalid me storeddd and break

noww ab aapke pss true indx and valid vaala part h hi so what u do is...ab kaam asaan hojaegaa substring bnani h but isme b small chahieee beshakh equal length ki aee...max aae to orr bdhiaa
so iterate from right to left...logic lgao ki valid hoe and uske end idx lastmin se chota hoee if aisa h to res me push back and lastmin updated
and then isse maxx bhi miljaegaaa substring and chotii bhi

kyukii bhaiii if u iterate from left to right u will find starting first and ending later but if u iterate from right to left....starting of aage vaala character phle miljaegaaa hence u can easily have logic in that

now coding:


class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int n=s.length();
        int start[]=new int[26];
        Arrays.fill(start,-1);
        int end[]=new int[26];

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(start[ch-'a']==-1){
                start[ch-'a']=i;
            }
            end[ch-'a']=i;
        }

        boolean isValid[]=new boolean[26];
        Arrays.fill(isValid,true);

        //good logic ki rather than iterating on string aap characters p loop lgake check krre ho konsa valid h and konsa ni
        for(int i=0;i<26;i++){
            if(start[i]==-1) continue;
            for(int j=start[i];j<=end[i];j++){
                char ch=s.charAt(j);
                int idx=ch-'a';

                if(start[idx]<start[i]){
                    isValid[i]=false;
                    break;
                }
                end[i]=Math.max(end[i],end[idx]);
            }
        }

        int lastMin=Integer.MAX_VALUE;
        List<String> res=new ArrayList<>();

        for(int i=n-1;i>=0;i--){
            char ch=s.charAt(i);
            if(i==start[ch-'a'] && isValid[ch-'a'] && lastMin>end[ch-'a']){
                res.add(s.substring(i,end[ch-'a']+1));
                lastMin=i;
            }
        }

        return res;
    }
}
 */