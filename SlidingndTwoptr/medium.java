package dsaNotes.SlidingndTwoptr;
import java.util.*;

/* bhaii aaj hum sliding window ke patterns ki btt krteee h and templates they have

1) constant window?
jb bhi constant windoww ati h jseee arr di hui h [-1,2,3,3,4,5,-1] aisii kch u need to find max sum of 4 consequtive elements
toh tu kyaa kregaaa vahi normal loop dimaag aayaa naa ek pointer rkh 0 prr and ek rkhh k-1 p and then loop lgake sum bnaleee

fir while(right<n-1)--> sum me se minus hoga arr left and then left++ and then righr++ and sum me add hoga arr[right] thatss itt orr fir max variable me max lete rhoww as simple as that

2) longest subarray / substring where <condition> aisa kchh hota h 
ab ismee bht concepts aate h major recurring for eg:

longest subarray with sum<=k aisa kchh toh generally 3 optimise hota h: brute, better and optimised

brute me generate all subarray krdo vahi jo aapne arrays mee seekha thaa
abb dkhh jseee iss subarray question me tu brute lgalegaa chal generate krlega subarrays but usme b optimisations schaa krr ki kyaa krr skte h khud soch if sum>k -- then u can simple break of the j loop no? considering all are positive

template samee rhegii hrr questionss me

better approach kya kehti h bhaii yehi ki 2 ptr approach lele l and r and generally right expand krta h and left contract krtaa h yee hoti h approach
toh bss yehi krna hota h --> so tc: 0(n^2) lgriii hogiii but sunn right to manlia 0 to n chlegaa but leftt vala n^2 thodi chlegaa vo bhi toh sirf n elements traverse krr rha h so think nicely bss usmee kaam ata h so tc:0(2n) hoga

but yee tha janaaab tera better approach

so question is how we can optimise from 2n to n? letss see

bhaii good approach lets just think about ittt tu is approach se right ++ krtee jara tha and sum<=k ki condition thi orr tera agya manle length 3 now u do right++ but isse sum>k hota h which is invalid
so typically u were shrinking left but here im saying ki pura left mtt kaat left bss k sizee tk kaat means sirf ekk br add krdeee why? kyuki bhaii mjhe sirf length se matlab h
agar mjhe 3 length milgyi h then why would i check and go for anything less than 3 right?
ill take it easy and dkhuga agar 3 length prr koi sum milra h toh milraaa h vrnaa ni vrnaa m right++ krta jaugaa agar 3 p milgyaa toh right++ krugaa and then dkhugaa apna kaam smjhaa?

so instead of while loop in left tu bss if condition lgadee so this would be our optimal solution in most of the cases 
so tc:0(n) if they are asking all subarrays ya even subarrays then u cant do, tu yee bss length vale cases mee krr skta h
kyukii if subarray dere h -> but checkk ki kya vo condition meet krr paegaa

3) pattern 3: find no of subarrays where <condition>
this problem will be solved using pattern 2 
suppose u are asked find number of subarrays with sum==k so this is constant condition it becomes tough ki expand kru ya contract

so u do this -> find no of subarray where sum is <=k -----> x
                find no of subarray where sum is <=k-1-----> y 
                and hmesha anss hogaa x-y
will solve this later


4) find shortest/minimum window where <condition>
toh isme hum yahi krtee h rightt se jse hi condition miljati h toh hum left ko shrink krte rehte h krte krte h jb tk minimum ni hojataa and us minimum ko store krlete h thats itt

 */

/* maximum points u can obtain from cards
bhaii terko array di hui h points ki= arr=[6,2,3,4,7,2,1,7,1] and 4 cards chahiee
but the thing iss either u can take from starting or end thats itt like shuru me 1 leliaa and end vale 3 ya kse bhi but 4 hone chahiee so how will you?

brute approach ye hogi ki ek ek krke sare condition check krra hu maybe take all 4 front, all 4 end, 3 front 1 end, 2 front 2 end aisa kch hrr case check kroo
okayyy better approach koi bhi hoskti h it is first pattern: static sliding window

toh hum kya krege hum shanti se aaege and ek ek krke elements check krege phle shuru ke 4 lele and then shuru ke 3 and last ka 1 and left sum and right sum add krta rehh u can do that
like teri sliding window left side shift horii h aisa krna h kchh

so tc:0(k+k)= 0(2k) sc:0(1)
 */

class MaxCardPoints {
    public int maxScore(int[] cardPoints, int k) {
        int lSum=0;
        int rSum=0;
        int maxSum=0;

        for(int i=0;i<k;i++){
            lSum+=cardPoints[i];
        }
        maxSum=lSum;
        int right=cardPoints.length-1;

        for(int i=k-1;i>=0;i--){
            lSum-=cardPoints[i];
            rSum+=cardPoints[right--];
            maxSum=Math.max(maxSum,lSum+rSum);

        }

        return maxSum;
    
    }
}

/* longest substring without repeating characters

terko string di hui h bhaii just find longest substring of that but usme vahi ki repeating ni hona chahiee
abcabcbb -- output 3 h and pwwkew--3 output
brute force kya kehta h vahi substring generate krow and then keep on finding the unique -- hash array ka use kro to check if character seen or not

code will be this:
public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int[] hash = new int[256]; // ASCII characters

            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);

                // if already exists → break
                if (hash[ch] == 1) {
                    break;
                }

                hash[ch] = 1; // mark as seen
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }

        return maxLen;
    } o(n^2) karib tc kchhh sc:0(256)

    
yahaa see optimal approaches start h bhaiiiji abhi tkk tha brute one: 
yee tha mera approach 2 ptrr one:
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int n=s.length();
        int max=0;
        HashSet<Character> set=new HashSet<>();

        for(int right=0;right<n;right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            max=Math.max(max,right-left+1);

        }
        return max;
    }
}

//upar vali meri approach thi bhaii 2 pass solution these 2 are one pass solution so more effective ;)
with using hashmap?
public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            // If duplicate found → move left pointer
            if (map.containsKey(ch)) {
                left = Math.max(left, map.get(ch) + 1); //good corner case that take left max kahi phle hi aage na agyaa ho
            }

            map.put(ch, right); // update latest index
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    } this will be the code and humneee brr brr traverse ni krna pdaa seedhaa directt hasharray

now listenn bhaii as we knoww ki 256 hi ascii characters h toh rather than using hashmap we can use array as well jisse lookup faster hojaega as hashmap me lgti h hashing but isme ni

public int lengthOfLongestSubstring(String s) {
        int[] lastIndex = new int[256];  // ASCII size
        
        // Initialize all values to -1 (means not seen yet)
        Arrays.fill(lastIndex, -1);

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            // If character seen before, move left pointer
            if (lastIndex[ch] != -1) {
                left = Math.max(left, lastIndex[ch] + 1);
            }

            // Update last seen index
            lastIndex[ch] = right;

            // Update max length
            maxLen = Math.max(maxLen, right - left + 1);
        } isse iski tc:

    tc: 0(n) and sc:0(256)




 */

/* maximum consequtive ones 3

bhaii u have been given an array : [1,1,1,0,0,0,1,1,1,1,0] and k=2
teraa kaam ye h ki maximum length dede kitni possible h with ki 2 0 aaskte h usme ki unko 1 bnaaskta h
isko dkho u can treat it as maximum length with atmost k zeroes right?

toh iska brute with tc:0(n^2) and sc:0(1) hoga yee
public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int zeroCount = 0;

            for (int j = i; j < n; j++) {
                if (nums[j] == 0) {
                    zeroCount++;
                }

                if (zeroCount > k) {
                    break; // invalid window
                }

                maxLen = Math.max(maxLen, j - i + 1);
            }
        }

        return maxLen;
    }
}

now optimise?
sliding window approach usee krr jo krte aare h

public int longestOnes(int[] nums, int k) {
        int left = 0;
        int zeroCount = 0;
        int maxLen = 0;

        for (int right = 0; right < nums.length; right++) {
            
            if (nums[right] == 0) {
                zeroCount++;
            }

            // shrink window if zeros exceed k
            while (zeroCount > k) {
                if (nums[left] == 0) {
                    zeroCount--;
                }
                left++;
            }

            // update max length
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
tc: 0(2n)

most optimal solution?
listen bhaii jo tu priority queue ka schrha tha naaa vo ithink work ni krega kyuki : logn lgta h toh total nlogn aegi tc
it would be better if u use queue data structure for that 

orr rather ds use krne ki zrurt hi ni pencho
striver bhaii bolre h same vahi approach use kro optimisation vaali it would help you a lott --> ki jse hi max length milgyi h orr agar left++ krna hi h toh ek brr krow bss
max len se zyadaa hona chahieee milna chahiee toh vrnaa ni milega

isse tc: 0(2n) se 0(n) me ajaegiii simplee and sc:0(1)

class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int maxLen=0;
        int n=nums.length;
        int count=0;

        for(int right=0;right<n;right++){
            if(nums[right]==0){
                count++;
                if(count>k){
                    if(nums[left]==0){count--;} //this will break kyuki tu tbhi bdharha h apne left ko jb right me 0 aara h and add horahaa h but maanle agarr tera 1 aagyaa toh tuu toh left bdha hi ni rha or agar left ni bdhega toh vahi optimal approach phoch hi ni paegaa 
                    left++;

                }

            }

               if(count<=k){
                maxLen=Math.max(maxLen,right-left+1);
            }
        }

        return maxLen;
    }
}
 */

class ConsequtiveOnes3 {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int maxLen=0;
        int n=nums.length;
        int count=0;

        for(int right=0;right<n;right++){
            if(nums[right]==0){
                count++;
            }

            if(count>k){
                    if(nums[left]==0){count--;} 
                    left++;

                }

               if(count<=k){
                maxLen=Math.max(maxLen,right-left+1);
            }
        }

        return maxLen;
    }
}

/* fruits in basket

are bhaii terko trees ki array di hui h : [3,3,3,1,2,1,1,2,3,3,4] ye h array and your work is to
ki ye tree ye types bnata h so u have to put them in 2 baskets bss vahi h recurring hone chahiee ye ni ki alg alg krke daldieee

for eg 3,3,3,1 -> one possible option is this
1,2,1,1,2 -> another possible option is this aisaa krr skte h

so this question can be trimmed to max length of subarray with 2 different numbers thats itt
okay so naive brute force vahi bhaii ki m toh schrha tha ek ek krkee list1 and list2 me add krdo but aisa kyuu krna h bhaii?

simple apna set data structure lele and add krtaa rehh thatss itt
public int totalFruit(int[] fruits) {
    int n = fruits.length;
    int maxLen = 0;

    for (int i = 0; i < n; i++) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int j = i; j < n; j++) {
            // add fruit
            map.put(fruits[j], map.getOrDefault(fruits[j], 0) + 1);

            // check distinct count
            if (map.size() <= 2) {
                maxLen = Math.max(maxLen, j - i + 1);
            } else {
                break; // more than 2 types → stop this subarray
            }
        }
    }

    return maxLen;
}

tc:0(n^2) and sc:0(3) constant rhegii thats itt and apnaa yee hashmap ki jagah hashset bhi leeskte h humm

to optimise we will use sliding window pattern and isme as we cant do hashset ki remove krega toh zruri thodi aage ni aage hoga window ke hence not better
so better use hashmap jisme tu freq store krra h and when left se ++ krte krte u reduce its freq jse hi 0 hojata h then u remove itt isse tera easy hojata h workkk

so with tc:0(2n) and sc:0(3)
this is the while one code
class Solution {
    public int totalFruit(int[] fruits) {
        int left=0;
        int maxLen=0;
        int n=fruits.length;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int right=0;right<n;right++){
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            while(map.size()>2){
                map.put(fruits[left],map.get(fruits[left])-1);
                if(map.get(fruits[left])==0){
                    map.remove(fruits[left]);
                }
                left++;
            }

            maxLen=Math.max(maxLen, right-left+1);
        }

            return maxLen;
    }

}
 */

class FruitintoBasket {
    public int totalFruit(int[] fruits) {
        int left=0;
        int maxLen=0;
        int n=fruits.length;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int right=0;right<n;right++){
            map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);
            if(map.size()>2){
                map.put(fruits[left],map.get(fruits[left])-1);
                if(map.get(fruits[left])==0){
                    map.remove(fruits[left]);
                }
                left++;
            }
            if(map.size()<=2){
            maxLen=Math.max(maxLen, right-left+1);}
        }

            return maxLen;
    }

}

/* number of substrings containing all 3 characters
bhaii kchni h simple terko string di hui h with characters only a,b and c ab tera kaam ye h ki inme se number of substring dkhni h (dhyaan rhe not length max but number of substring jisem atleast 1-1 brr toh abc aara h)
eg "abcabc" -> 10 and "aaacb"-> 3 and "abc"-> 1

so how will you?
dekhh brute toh vahi ki generate all substring and hasharray me a,b,c rkhlo and if hash[a]+b+c aisa krke 3 ajaee then apna count++ krdo and 0(n^2) me ajaegaa
can u optimise brute force?? yesss we cannn:  

public int numberOfSubstrings(String s) {
        int n = s.length();
        int count = 0;

        for (int i = 0; i < n; i++) {
            int[] freq = new int[3]; // for 'a', 'b', 'c'

            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);

                // update frequency
                freq[ch - 'a']++;

                // check if all 3 exist
                if (freq[0] > 0 && freq[1] > 0 && freq[2] > 0) {
                    count++;
                }
            }
        }

        return count;
    }

now optimisation of brute
okay so subtle optimisation krrskte h not for all
like aaaaaaaa me fail krjaega as it will traverse full but we can instead of brr brr count++ krna jse hi count==3 hojata h we can just do count+=(n-j) and simply break out of loop as aage substring toh valid hongii hi
so simplee

optimisee?
broo one of the besttt wayy now yee tu forward way se bhi krr skta h and backward way se bhi krr skta h: mjhe kya chahiee ek string h naa toh uske ki minimum windoww possible kitni h and agar vo h toh usse aage/piche ki bhi count hogi hi right?

for eg:
bbacba : take character c we can see ki minimum possible substring will be bac and bbac hence minidx(of a,b,c)+1 count hojaegaaa
yee islie main appraoch yehi thi bhaii ki hmne sbse pehle min possible window dkhi means usse phle jitni b hogi sari valid hi hogii to bss count++ krdia as simple as that 
tohh bss bhaii ese hi hrr character kaa check krte jaegee from left to right 
map me value update : if map me -1 h toh ni krege vrnaaa apnaa value update hoti rhegi and usme count hojaegaa minidx+1 hota rhegaa

good approach this is if we need to find substring nd u can just use array rather than hashmap

tc:0(n)
 */

class NumberofSubstring {
    public int numberOfSubstrings(String s) {
        int lastSeen[]={-1,-1,-1};
        int n=s.length();
        int count=0;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            lastSeen[ch-'a']=i;

            if(lastSeen[0]!=-1 && lastSeen[1]!=-1 && lastSeen[2]!=-1){ //can also ommit this check
                count+=Math.min(lastSeen[0],Math.min(lastSeen[1],lastSeen[2]))+1;

            }

        }
        return count;
    }
}

/* longest repeating character replacement
bhai terko string di hui h simplee -> AABABBA in uppercase letters ab tera kaam ye h ki inmee se k=2 means 2 letters ko tu change kr skta h however u like and you have to find maximum length subarray with equal

okayy so brute force kya khegaa ki generate all substrings right? and jb substrings bnjaee thenn m kse pta kruga kinko change krna h it would be length-maxFreq of character
bhaii bss needed this tweak and everything got sorteed

apna brute code with tc:0(n^2) and sc:0(26) hogaa ye:
public int characterReplacement(String s, int k) {
        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int[] freq = new int[26]; // hash array
            int maxFreq = 0;

            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);
                freq[ch - 'A']++;

                maxFreq = Math.max(maxFreq, freq[ch - 'A']);

                int windowSize = j - i + 1;

                if (windowSize - maxFreq <= k) {
                    maxLen = Math.max(maxLen, windowSize);
                }else{break;}
            }
        }

        return maxLen;
    }

now optimal using sliding window:
bhaii vahi ki ek ek krkee apnaa hasharray ya map me dalta rehhh counting and update maxfreq and check if condition<=k tb toh max lelgaa and if nhi h 
toh left++ hoga but usme map me change aegaa and maxfreq bhi cross check hogi by checking max element in hashmap brr brrr
nd thats how u will be getting your answer

class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;

            // recompute maxFreq every time
            int maxFreq = getMax(freq);

            // shrink until valid
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;

                // recompute again after shrinking
                maxFreq = getMax(freq);
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    // helper to find max frequency in array
    private int getMax(int[] freq) {
        int max = 0;
        for (int i = 0; i < 26; i++) {
            max = Math.max(max, freq[i]);
        }
        return max;
    }
}

isse iski tc: 0(n+n)*26 and sc:0(26)

but isme ek good approachhh
there is not need to scan like u are doing extra 0(26) uk whyy??
hum scan islie krr rhe h taki maxfreq ki value update hoke ajae right? ki chotu hojae but ek btt btaaa lets just see agar hme already value milri h maxx toh hme usse behtr hi chahie right?
or agar hum maxlen bdhaege and maxfreq ghtaege toh vo toh vse bhi contribute ni kregii hmare solution me eg 4-2<=k valid where k=2
5-2!<=k so invalid ab agar manle mjhe chahieee max toh m 6 bdhauga but maxfreq ko same rkhaa ya chotu kiaa toh bkchdi hi hogi solution me koi contribution ni aegaaa hence i think ache se nd ni ghataara

okayy so agar manlee tu bdhataa h and teri condition match ni hoti toh tu kch extra scanning ni krra rather u just reduce its value in hasharray and just left++ isse ye hoga jb bhi new element aegaa
orr add hogaa uski maxfreq b update hogi right tohh vo maxfreq usme update krleegaa as hme to abb bdi hi chahiee no?

so one of the good approach this iss
tc:0(n) and sc:0(26)
 */

class CharacterReplacement {
    public int characterReplacement(String s, int k) {
       int left=0;
       int maxFreq=0;
       int maxLen=0;
       int n=s.length();
       int hash[]=new int[26];

       for(int right=0;right<n;right++){
        char ch=s.charAt(right);
        hash[ch-'A']++;
        maxFreq=Math.max(maxFreq,hash[ch-'A']);

        int len=(right-left+1);

        if(len-maxFreq>k){
            hash[s.charAt(left)-'A']--;
            left++;
        }

        if(len-maxFreq<=k){
            maxLen=Math.max(maxLen,right-left+1);
        }

       }

       return maxLen; 
    }
}

/* binary subarray with sum

bhai terko ek to binary subarray di h 0,1 mee and your goal is to find number of all subarrays where sum=k ab yee dkhhh usme thaa k brabrr aegaa tohh normal arrays me we did brute, optimal, and better jisme hashing and 2 ptr lge the right?
ye bhi same hi problem h toh we could have used hashing example

but as they are binary so we will optimise it further usme tha tc:0(n) and sc:0(n) ab optimal me tc to same hi rhegi we can better sc 
toh na external ds lena naa kch krna so kyaa krrskte h hum exactlyyyy 2 ptr approach (we this after hashing agli optimal approach yahi aati h)

 real solution start: bhaii sbse pehle jitni 2 ptr approach hmne seekhi h hm lgate h 
eg lele [1,0,0,1,1,0] ab isme hme number of subarrays chahie not length 
toh agar normal pattern se chelga phle aegaa ans if sum==2 dkhrha hu toh 1,0,0,1 okayy good count++ then 1,0,0,1,1 aya so ab left bdhega and left -- hokee bnjaega 0,0,1,1 ab jse hi 2 hgya count ++ hojaega
and right ++ hojaegaa but ek btt btaa dont u think we missed out on some cases?

ab bhaiii ans me 0,0,1 and 0,1 toh count kiaa hi ni hmnee -- in that case it was working because hme chahiee thi max length not ki count dedo ; if count chahie hme toh ache se sare subarrays dkhne hongee
so how can we?
here we are using the concept of <= ya fir >= aisa kyuu? kyuki arrays me se subsets ke number sare is condition se nikal jaegee : m bss length count++ krrksta hu agar m == dkhrha hota toh length count++ ni krr pata coz i dont know
ki equal honge bhi yaa ni but here im sure ki subarray h nd 2 elements ka sum<=aaraa h k kee toh obv h ek element ka sum chota ya equal hi aega bda toh hoga ni so all cases will be taken care of ese hi goal-1 nikaal lunga and then i can just subtract it
good approach

ab dkh isme dikkt islie ai ki sum==goal dkhrha hu so we dont know ki right++ kre ya left++ kre
but what if we try with subarrays sum<=k and sum<=k-1 and then minus krdoww ans
lets try if it works or not

eg: [1,0,0,1,1,0] ab isme hmara goal h to count sum<=k subarray toh m start krta hu right 0 se
1 -> count+=1
1,0 -> valid h toh number of array [1] and [1,0] so count+=length
and apna so on count length krte krtee phochgyaa tu maanle 1,0,0,1,1 ab m kruga left++ then 0,0,1,1 isme sum<=k subarray dkhni thi tohh simple si btt iske all possible ans
count+=4 : 0,0,1,1  0,1,1   1,1   1
aisa krr skte h and thats howw hmara sum<=k ka anss ajaegaa right?

bs ek edge case lgadena ki if goal<0 return 0 ----most important h bhaiii yee edge case 

tc:0(2*2n) ik compromised butt vahi h ki and sc:0(1)
isme ek btt dhyaan de chaahe binary ho yaa naa ho yee work kregaa ye vaali approach if u can think of good 

class NumberSubarrayWithSum {
    public int numberSubarrays(int arr[], int goal){
        if(goal<0){return 0;}
        int n=arr.length;
        int left=0;
        int count=0;
        int sum=0;

        for(int right=0;right<n;right++){
            sum+=arr[right];
            while(sum>goal){
                sum-=arr[left];
                left++;
            }
            if(sum<=goal){
                count+=(right-left+1);
            }

        }

        return count;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        int a=numberSubarrays(nums,goal);
        int b=numberSubarrays(nums,goal-1);
        return a-b;

        
    }
}

another sliding window appraoch:
dekhh jo tu approach dkhrha tha ki sare possible answers ni aare vo bss isi vjhse ni aa pare the kyuki 0 value thiii
0 se sum kch bdh to skta ni to possible hoskta h ki aage vali subarrays bhi viable ho noo?
hence isileiee bss this approach can be usedd haa purani approach bhi bdhiaa h but this onee iss also goatedd

// This could be a straightforward sliding window but the presence of 0 makes it a little tricky.
// Example: [0, 0, 0, 1, 1] -> Total subarrays having goal = 2 will be 4 - {0, 0, 0, 1, 1}, {0, 0, 1, 1}, {0, 1, 1}, {1, 1}
// So, simply find the count of zeros before the sum has reached the goal i.e., 3 (Now, 1+1 = goal, so total subarrays = prefix_zeros + 1 = 3 + 1 = 4)
// T.C: O(n)
// S.C: O(1)


class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int left=0;
        int zeroes=0;
        int sum=0;
        int count=0;

        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
            while(left<right && (nums[left]==0 || sum>goal)){
                if(nums[left]==0) zeroes++;
                else zeroes=0;

                sum-=nums[left];
                left++;
            }

            if(sum==goal){
                count=count+1+zeroes;
            }
        }
        return count;
    }
}

 */



/* number of nice subarrays

bhai terko array di hui h : 1,1,2,1,1 now your work is finding nice subarrays ki array me number of odd numbers k ke equal hone chahie
not that u have to find their number and not their length

ab ek bt btaa : how can u this is just a twisted version of previous problem ki number of odd ==k btane h so odd ko 1 manle and even ko 0 thats itt kaam bnjaegaa noo??
lets tryyy
same tc and same sc as above
 */

class NiceSubarrays {

    public int helper(int nums[], int goal){
        if(goal<0){return 0;}
        int left=0;
        int n=nums.length;
        int count=0;
        int sum=0;

        for(int right=0;right<n;right++){
            sum+=(nums[right]%2);

            while(sum>goal){
                sum-=nums[left]%2;
                left++;
            }

            if(sum<=goal){
                count+=(right-left+1);
            }

        }

        return count;


    }
    public int numberOfSubarrays(int[] nums, int k) {
        int a=helper(nums,k);
        int b=helper(nums,k-1);
        return a-b;
    }
}