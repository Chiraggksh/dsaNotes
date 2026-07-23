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