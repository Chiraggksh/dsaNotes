
import java.util.*;

/* sliding window maximum approach -- leetcode 239
bhai k elements me sliding window aegi my workk is to return max of them ki max nikal nikalkee aara ho in each window

brute force: for i =0 to n m k tkk length bnauga and usme max krta jauga hence 0(n*k) tc

so i thought of having this in priority queue ki hrr window ko pq me dalte jao and jse hi left++ hoe to remove krdo and right++ hoke us element ko add krdo and then we can have like arr me pq.peek() store kiee jare ho
good approach it is but the thing is isme time limit exceed hogyiii
why? kyuki pq me peek 0(1) me ajaegaa and also add option bhi 0(k) tc lega but here remove option bhtt dikkt krdegaa bhaiii --> sbse phle vo search krege and then search krne kee baad vo delete krke heap maintain krega hence 0(n+logk)
ab hr window me add bhi hora h pq me and remove b hora h so overall we can say 0(n*k) worst case toh isme to aegi hi tc exceed

sbse khrbb brute forceee is this:

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->b-a);
        for(int i=0;i<k;i++){
            pq.add(nums[i]);
        }
        int ans[]=new int[n-k+1];
        int idx=0;
        ans[idx++]=pq.peek();

        int right=k;
        int left=0;

        while(right<n){
            pq.add(nums[right]);
            right++;
            pq.remove(nums[left]);
            left++;

            ans[idx++]=pq.peek();
        }
        
        return ans;



    }
}


now we have 2 more option:

1) lazy deletion: ki delete na krow rather jb delete krna hoee toh uska count hashmap me add krtee jaooo orr jb vo top p ajaegaa naa tb delete krdenaa isse teri tc: 0(nlogn) hojaegaa
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        int[] result = new int[n - k + 1];
        int idx = 0;

        for(int i = 0; i < n; i++) {
            pq.add(nums[i]);

            if(i >= k) {
                // mark element for deletion
                map.put(nums[i - k], map.getOrDefault(nums[i - k], 0) + 1);
            }

            // remove invalid elements from top
            while(!pq.isEmpty() && map.getOrDefault(pq.peek(), 0) > 0) {
                map.put(pq.peek(), map.get(pq.peek()) - 1);
                pq.poll();
            }

            if(i >= k - 1) {
                result[idx++] = pq.peek();
            }
        }

        return result;
    }
}

iski simplified approach is this:
    class Solution {
        public int[] maxSlidingWindow(int[] nums, int k) {
            int n=nums.length;
            PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->b-a);
            for(int i=0;i<k;i++){
                pq.add(nums[i]);
            }
            int ans[]=new int[n-k+1];
            int idx=0;
            ans[idx++]=pq.peek();

            int right=k;
            int left=0;
            HashMap<Integer,Integer> map=new HashMap<>();

            while(right<n){
                pq.add(nums[right]);
                right++;
                map.merge(nums[left],1,Integer::sum);
                left++;

                while(!pq.isEmpty() && map.getOrDefault(pq.peek(),0)>0){
                    int a=pq.peek();
                    pq.poll();
                    map.merge(a,-1,Integer::sum);
                }
                ans[idx++]=pq.peek();
            }
            
            return ans;



        }
}

bht bdhiaa approach wowww: isse meri tc hojaegii 0(nlogn)
deyumm bhaii extra space complexity lgane ki zrurt hi ni simple classes me changes kroww and apnaa class se hi check krloww

class Solution {

    class Pair implements Comparable<Pair>{
        int val;
        int idx;
        public Pair(int val,int idx){
            this.val=val;
            this.idx=idx;
        }

        @Override
        public int compareTo(Pair p2){
            return p2.val-this.val;
        }

    }
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int res[]=new int[n-k+1];
        PriorityQueue<Pair> pq=new PriorityQueue<>();

        for(int i=0;i<k;i++){
            pq.add(new Pair(nums[i],i));
        }

        res[0]=pq.peek().val;

        for(int i=k;i<nums.length;i++){
            while(!pq.isEmpty() && pq.peek().idx<=i-k){
                pq.remove();
            }
            pq.add(new Pair(nums[i],i));
            res[i-k+1]=pq.peek().val;
        }

        return res;
 
    }
} likee thiss same thing but different codeee 

now one of the best optimal solution : using deque

bht imp concept
monotonic increasing/decreasing stack, queue, dequeu etc

eg: problem ye ai soch ki chal manlii teri baat maximum element hmesha 0th element pe paega but how we will make sure ki vo out of bound/ window ni hogyaa so for that we will store instead of numbers we will store indexess bhaii
ismee dkhegaa to decrease hote jaara h soo we can say it is decreasing monotonic ab konsa ds lein?

here is this thing: question me deque liaa h
deque stands for doubly ended queue jaha pee tum -- can add from front, end ....can also remove from front and remove from end aisa kch means full control over both ends
uk u can implement:

Queue using deque
Stack using deque
but never vice versa

implementation: Deque<Integer> dq = new ArrayDeque<>(); or can be done by new LinkedList<>() lkin usse faster yee h
functions: dq.addFirst, addLast, removeFirst, removeLast, peekFirst(), peekLast() aisaa kchh

for this question: element ek brr ara h and then ek brr remove hora h hence 0(n) while loop se confuse naa honaa
so mere laaadle bhai whole story is like this:

1) ek ek krke i=0 to n tkk jaooo, jb new element aata h toh uss deque me jitne bhi window se bhr hgye h unko btadoo phlee
2) then apnaa nums [i] se chote jbtk h tb tkk pop krdoww
3) push that element in deque
4) then if i>=k-1 then means valid window h tohh frontleloo thats itt bhaii mere

bhaii ab ek btt btaa merko chahiee uss window me maximum element right? ab ek btt btaa if im thinking ki window me maxx hoee to kyu na m deque use krlu jisse max element se phle sare element mere httrheee h 
isse ye hoga ki element hmesha max rhegaa orr chal ek btt bta for eg: 1,3,2,5 h array tohh 1,3,2 me max 3 h toh 1 htadoo kyuki ab naa to is window me kaam aega, naa agli me, naa kisimee
soo ye approach is much good -- apna bhaii max se phle sare delete krdo and queue ka 0 element btadenaa simple as that



why not queue?
??????????    If someone is wondering why I didn't use a simple queue    ???????
Just do a dry run on this simple example : 
[1,3,1,2,0,5], K = 3

queue = {1}

queue = {3} ----> 3 popped element 1 from front because 3 > 1

queue = {3, 1}

queue = {3, 1} -> Now, 2 came and since we can only pop from front in queue, we won't be able to pop 3 because 3 > 2. This is the catch, if we had taken deque, we could delete 1 which is < 2.


 */

class MaxSlidingWindow {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        int n=nums.length;
        int arr[]=new int[n-k+1];
        int idx=0;

        for(int i=0;i<n;i++){
            //while loop se ghabrana nii sirf ek hi brr add hora h and delete hora h 
            while(!dq.isEmpty() && dq.peekFirst()<=i-k){
                dq.removeFirst();
            }

            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]){
                dq.removeLast();
            }

            dq.add(i);

            if(i>=k-1){
                arr[idx++]=nums[dq.peekFirst()];
            }
        }
        return arr;
    }
}

/* frequency of the most frequent element -- lc1838

bhaii simplee si baat h terko array di hui h and k element diaa hua h....your work is to check the max freq any element can attain agar m baaki elemnts ko +1 krta jauga k tkk

so ab ati h iski approach
bhaii one thing is suree mneee topmost element sbse pehle kyuu dkhna h? kyuki max bestt possible solution yehi hogaa ki topmost ko hi goal maanoge toh k bhi km lgega and max ans achieve hoskta h as we can just do +1 for other elements 
hm -1 ni krrskte h is highest element ko so this thing sortedd

ab hmne sb elements ko ek ek krke lena h and check krna h kiska kitna vo lgega.....
ki ek element liaa fir us element se pehle (if sorted one increasing) yaa decreasing kregee toh (uske aage) hme element dkhnaa h
toh usko optimise krne ke lie we can apply binary search (make the use of sorting vrna n^2 me chla jaega ans) to check the valid anss and also count check krne ke lieee for eg 4 bnana h toh 4*len me se subtract sum of that array pta chl jaega kitna orr chahie hoga total bnane ke liee
nd iske lie we will be using prefix array concept

class Solution {

    public int binSearch(int target, int k, int nums[], long prefixSum[]){
        int targetEl=nums[target];
        int low=target+1;
        int high=nums.length-1;
        int res=0;

        while(low<=high){
            int mid=low+(high-low)/2;
            int len=(mid-target);

            if(((targetEl*len)-(prefixSum[low]-prefixSum[mid]+nums[mid]))>k){
                high=mid-1;
            }else{
                res=mid-target+1;
                low=mid+1;

            }

        }

        return res;
    }

  
    public int maxFrequency(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        reverseArr(nums);
        long prefixSum[]=new long[n];
        prefixSum[n-1]=nums[n-1];

        for(int i=n-2;i>=0;i--){
            prefixSum[i]=prefixSum[i+1]+nums[i];
        }

        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int res=binSearch(i,k,nums,prefixSum);
            max=Math.max(max,res);
        }

        return max;
    }
}

mnee sochaa yee array reverse krkeee dediaaa --> we will sort thiss kii why this is not working we will see thiss (correction it workedd bhaiii it fuckingg worked: out intuition was correct)

import java.util.*;

class Solution {

    public int binSearch(int i, int k, int[] nums, long[] suffix) {
        int low = i;
        int high = nums.length - 1;
        int res = i;
        int target = nums[i];

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int len = mid - i + 1;

            long currSum = suffix[i] - (mid + 1 < nums.length ? suffix[mid + 1] : 0);
            long windowSum = (long) len * target;

            long ops = windowSum - currSum;

            if (ops > k) {
                high = mid - 1;
            } else {
                res = mid;
                low = mid + 1;
            }
        }

        return res - i + 1;
    }

    public int maxFrequency(int[] nums, int k) {
        int n = nums.length;

        // Sort descending
        Arrays.sort(nums);
        reverse(nums);

        // Build suffix sum
        long[] suffix = new long[n];
        suffix[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        int max = 1;

        for (int i = 0; i < n; i++) {
            int len = binSearch(i, k, nums, suffix);
            max = Math.max(max, len);
        }

        return max;
    }

    private void reverse(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
    }
} this will be the approach

now sorted binary search dkhletee h in increasing order
toh dekhhh : why we wont take high=target-1 --> kyuki bhaii we are neglecting the case jisme mid==target element hojaega ki piche saree cases validd ni h jb target p aega indexxx tb valid bhi to hona chahieee naa so goated thing

public class Solution {
    
    private int findBest(int targetIdx, int k, int[] nums, long[] prefixSum) {
        int target = nums[targetIdx];
        
        int i = 0;
        int j = targetIdx;
        int result = targetIdx;
        
        while (i <= j) {
            int mid = i + (j - i) / 2;
            
            long count = (targetIdx - mid + 1);
            long windowSum = (count * target);
            long currSum = prefixSum[targetIdx] - prefixSum[mid] + nums[mid];
            
            int ops = (int) (windowSum - currSum);
            
            if (ops > k) {
                i = mid + 1;
            } else {
                result = mid;
                j = mid - 1;
            }
        }
        
        return targetIdx - result + 1;
    }
    
    public int maxFrequency(int[] nums, int k) {
        int n = nums.length;
        
        Arrays.sort(nums);
        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        
        int result = 0;
        
        for (int i = 0; i < n; i++) {
            result = Math.max(result, findBest(i, k, nums, prefixSum));
        }
        
        return result;
    }
} 

this is ourr working sorted increasing approachh : 0(nlogn)

now sliding window approach?
turns out hmara main kaam window se hi too chlraa h jiii jo bhi krre h window se krre h then how can we

vahi bhai sliding window valid h toh check krte rhegeee and right++ and sum b val krte jao left, right se
agar valid ni h tooh left se chotaaa krdoww

//Approach-2 (Using sliding window)
//T.C : O(nlogn) --> overall 2n complexity 
//S.C : O(1)


public class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        
        int n = nums.length;
        
        int result = 0;
        
        int i = 0;
        long currSum = 0;
        
        for (int j = 0; j < n; j++) {
            
            long target = nums[j];
            currSum += nums[j];
            
            if ((j - i + 1) * target - currSum > k) { //this one is optimised otherwise i could have used while loop bhaiji
                currSum -= nums[i];
                i++;
            }
            
            result = Math.max(result, j - i + 1);
            
        }
        return result;
    }
}

 */

/* lc 2958: length of longest subarray with atmost k freq: 


class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int max=-1;
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int num=-1;
        int left=0;
        int ans=0;

        for(int right=0;right<n;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            if(map.get(nums[right])>max){
                num=nums[right];
                max=map.get(nums[right]);
            }
            if(max>k){
                map.put(nums[left],map.getOrDefault(nums[left],0)-1);
                if(num==nums[left]){
                    max--;
                }
                left++;
            }
            if(max<=k) ans=right-left+1;
        }
        return ans;
    }
}

wrote this approach but few tc failed coz tu max or num lera h but possible ki kisi orr element ki bhi freq max ki jitni ho to ksee krogee solveee bht messup hojaegaa just apply normalyl

class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
       
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int left=0;
        int ans=0;

        for(int right=0;right<n;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            
            while(map.get(nums[right])>k){
                map.put(nums[left],map.getOrDefault(nums[left],0)-1);
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
} just use this khandaani appraoch thats itt

tc: 0(2n) and sc:0(n)

another approach jo jo max s zyada hone lge...uska count dkhlo and if left se -- kro to check krna if k ke baraabr h to good baatcheet culprit-- krdo vrna apnaa aage chloww

class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int left=0;
        int ans=0;
        int maxCount=0;

        for(int right=0;right<n;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            if(map.get(nums[right])==k+1){
                maxCount++;
            }
            if(maxCount>0){
                map.put(nums[left],map.getOrDefault(nums[left],0)-1);
                if(map.get(nums[left])==k) maxCount--;
                left++;
            }

            if(maxCount==0) ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}

phle k+1 ni kiaa phle >k kiaa but aisa hoskta h same number ko br brr add kiaa jara hooo islie not worth it

 */

/* lc 862: shortest subarray with sum atleast k

subarray or size hoee to sliding windoww bhi dkhaa krooo
but isse phle kroo minimum size subarray sum

lc 209: min size subarray sum

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int ans=Integer.MAX_VALUE;
        int left=0;
        int sum=0;

        for(int right=0;right<n;right++){
            sum+=nums[right];
            while(sum>=target){
                ans=Math.min(ans,right-left+1);
                sum-=nums[left];
                left++;
            }
        }
        return ans==Integer.MAX_VALUE? 0: ans;
    }
}

i went with this approach ki jb size km krre ho to apna min lete jao thats it

now this problem: chota sum chahieeee hmee
yee appraoch lgaii to dikkt aai kyuki isme negative numberss bhi h....

[-43,97,96,87,80] failed for this with k=97

dikkt ye ari ki jb negative aari h to hum bhuljate h hme lgta h sum niche hgya h islie check bhi ni krteee

good real explanation
neetcode io explanation: 1,2,1 hota to theek thaa k=2 but if -1,2,1 hojaee to gltt hojaegaa 2,3 ans dega jbki ans hi 2 
dikkt ye ariii previous approach me ki we are finding min distance jb right ptr se sun greater hojata h to left++ horaa but there might be chance with negatives ki sum km hora ho to ++ kse kregaa jbki ans aagee h
orr yeee bhi hoskta h ki sum zyada h and length orr km krkeee ans aaskta h to 2 porblemsss aai 

to mjheeee prefix vo remove krna h that is minimal and also at same timee sbse longest length kaa ho...taki meri length minimum aaskeee no?
to kse kregeee means mjhe if right set to prefix me minimum dhundhnaaa h 

meanssss if right mee ptr fix h to left me seee minimum prefix sum jiska aara h vo to remove krna hi krna h and check krna h ki sum utna h yaa ni....tbhi to aage bdhogeee and apni length bhi bdhani h

first appraoch : heap

heap me store krdooo minsum and end indx ki pta chlee kitna idx htayaa and apnaaa.....while loop se jb tk condition set h voo implement krtee rhoo...while(pq,pop kia rightsum-sum valid h tooo apna right-endidx krdenaa) thatss itt bhaii
min nikaalte rhooo 
but jb aage right krogee too jo aapne prefix array htayaaa what if vo aage kaam aeee vo kse krogeee vapiss bhamiyaa?

iska b jwab h jb terko min subarray milchukaa h phlee hiii (previous right) se too bhamiyaa usko lekee kregaa bhi kyaa pdaa rehneedeee gya to gyaa
thats itt

so iska overall tc hogi nlogn

code:

class Solution {
    class Pair{
        long sum;
        int idx;
        public Pair(long sum,int idx){
            this.sum=sum;
            this.idx=idx;
        }
    }

    public int shortestSubarray(int[] nums, int k) {
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->Long.compare(a.sum,b.sum));
        int n=nums.length;
        long sum=0;
        int res=Integer.MAX_VALUE;
        pq.add(new Pair(0,-1));
        
        for(int right=0;right<n;right++){
            sum+=nums[right];

            while(!pq.isEmpty() && sum-pq.peek().sum>=(long)k){
                Pair p=pq.poll();
                res=Math.min(res,right-p.idx);
            }
            

            pq.add(new Pair(sum,right));
        }

        return res==Integer.MAX_VALUE? -1: res;
       
    }
}

now this was nlogn

u can optimise this using deque: monotonic kse aai intuition simple si btt jb terko min length aage miljaegiii to kyaa terkooo chahiee hogaa apnaa prev minimum noi naa
simple si btt bss

class Solution {
    public int shortestSubarray(int[] nums, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        int n=nums.length;
        long arr[]=new long[n];
        long sum=0;
        int res=Integer.MAX_VALUE;
        
        for(int right=0;right<n;right++){
            if(right==0){
                arr[right]=nums[right];
            }else{
                arr[right]=nums[right]+arr[right-1];
            }

            if(arr[right]>=k){
                res=Math.min(res,right+1);}

            //keeping strictly increasing on each iteration
            while(!dq.isEmpty() && arr[dq.peekLast()]>=arr[right]){
                dq.removeLast();
            }
            

            //finding min jb tk condition h
            while(!dq.isEmpty() && arr[right]-arr[dq.peekFirst()]>=k){
                res=Math.min(res,right-dq.pollFirst());
            }
            

            dq.addLast(right);
            

        }

        return res==Integer.MAX_VALUE? -1: res;
       
    }
}
*/

/* maximise confusion of an exam lc 2024

simple sliding window : jb b constraint diee ho phle mne dimaag lgayaa right and left krkee dkhaa jaee kitne count are h true and false respectively....fir dkhaa k h to consecutive check krna pdega.....
                        if consequtive hi check krre to kyunaa sliding window lgakee bs ye dkhlee ki k kb tkk validd h thats ittt hojaegaa work apnaa....

class Solution {
    public int helper(String answerKey, int k, Character ch){

        int left=0;
        int countCh=0;
        int ans=0;
        for(int right=0;right<answerKey.length();right++){
            if(answerKey.charAt(right)==ch){
                countCh++;
            }
            while(countCh>k){
                if(answerKey.charAt(left)==ch){
                    countCh-=1;
                }
                left++;
            }

            ans=Math.max(ans,right-left+1);
            

        }
        return ans;
    }
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int trueCount=helper(answerKey,k,'T');
        int falseCount=helper(answerKey,k,'F');
        return Math.max(trueCount,falseCount);
    }
}

mik bhaiyaa more appraoches:

first u are asking max so u can check for recursion approach
finding all possible pairs

class Solution {
    int n;

    public int func(StringBuilder s){
        int countT=0;
        int maxT=-1;
        int countF=0;
        int maxF=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='T'){
                countT++;
                countF=0;
            }else{
                countT=0;
                countF++;
            }

            maxT=Math.max(maxT,countT);
            maxF=Math.max(maxF,countF);
        }

        return Math.max(maxT,maxF);
    }

    public int helper(int idx, StringBuilder s, int k){
        if(idx>=n || k<=0){
            return func(s);
        }
        int a=helper(idx+1,s,k);
        char ch=s.charAt(idx);
        s.setCharAt(idx,ch=='T'? 'F':'T');
        int b=helper(idx+1,s,k-1);
        s.setCharAt(idx,ch);

        return Math.max(a,b);
    }

    public int maxConsecutiveAnswers(String answerKey, int k) {
        n=answerKey.length();
        return helper(0,new StringBuilder(answerKey),k);
    }
}

n*2^n

fir 2 pass solution mnee likhaa hi h

one pass:
bhaii turns out mjhe t and f ke alg alg cases lgane ki zrurt b ni h huihuihui simple si btt max lena h heina, to apna jo min h usko lee and min jb tk <=k k under aara h to bss count krtaa jaa as simplea s thatt

class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int tCount=0;
        int fCount=0;
        int max=0;
        int left=0;
        int n=answerKey.length();

        for(int right=0;right<n;right++){
            char ch=answerKey.charAt(right);
            if(ch=='T'){
                tCount++;
            }else{
                fCount++;
            }

            while(Math.min(tCount,fCount)>k){
                char ch1=answerKey.charAt(left);
                if(ch1=='T'){
                    tCount--;
                }else{
                    fCount--;
                }
                left++;
            }

            max=Math.max(max,right-left+1);


        }

        return max;
    }
}

huihui done
 */

/* lc 2904: shortest and lexographically smallest beautiful string

class Solution {
    public boolean checkSmall(String a, String b){
        int i=0;
        while(i<a.length() && a.charAt(i)==b.charAt(i)){
            i++;
        }
        if(i<a.length() && a.charAt(i)=='1') return true;
        return false;
    }
    public String shortestBeautifulSubstring(String s, int k) {
        int n=s.length();
        int left=0;
        int count=0;
        int min=Integer.MAX_VALUE;
        StringBuilder sb=new StringBuilder();

        for(int right=0;right<n;right++){
            
            if(s.charAt(right)=='1'){
                count++;
            }
            while(count==k){
                if((min>right-left+1) || (min==(right-left+1) && checkSmall(sb.toString(),s.substring(left,right+1)))){
                    min=right-left+1;
                    sb.setLength(0);
                    sb.append(s.substring(left,right+1));
                }
                if(s.charAt(left)=='1') count--;
                left++;
            }
        }   
        return sb.toString();
    }
}

this is what i wrote

mik bhaiyaa ki approach:
brute approach ki apnaa n^2 lgake check krte rhoww....but isme b optimisation ki apna len min k jitni hogi and can reach to n tk heinaa
so one loop to vo and another loop is 0 to n-len tk jaega...uski substring me check kroow jse hi shota ae and equal to bss vahi return kradooo

public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();
        for (int len = k; len <= n; len++) {
            String result = "";
            for (int start = 0; start + len <= n; start++) { //trying all possible substr of len
                String temp = s.substring(start, start + len); //[start ... start+len)
                int ones = 0;
                for (char ch : temp.toCharArray()) {
                    ones += (ch == '1') ? 1 : 0;
                }
                // Keep it if it's beautiful and smaller than current best.
                if (ones == k) {
                    if (result.isEmpty() || temp.compareTo(result) < 0)
                        result = temp;
                }
            }

            //if we find result of len size, then it's smallest, no need to move to len++
            if (!result.isEmpty())
                return result;
        }
        return "";
    }

optimal: vahi sliding window approach lgegii bhaiii

 */

/* lc 1477 : find 2 non overlapping subarrays with target sum

bhaiii m to dp schraa tha (will code for this as well)
but hmnee dkhaa ki mik bhaiya ne sliding window appraoch see hi krdiaa normalll

so jb bhi subarrays ki btt ho and target sum ho so think in terms of sliding windoww

to logic hit huaa ki we can have a sliding i,j and then if sum> then i++....vrna j++ krte jaoo and then aage count me add krtee jaoo
but isme overlapping vali condition kse dkhogee?:

so overlap krne k liee check krloww: idx k phle min length chahiee ...so idx tk me min subarray length kitna thaa bss yee check krlooo
jse hi target brabr hoga to chck kroww i se phle koi tha? if tha so sorteddd.....else int max

kyuki sirf 2 puchi so we can if zyadaa hoti to dp lgtaaa

lets tryy

//dp appraoch

class Solution {
    int n;

    public long solve(int arr[], int target, int idx, int k){
        if(k<=0){
            return 0;
        }
        if(idx>=n){
            return (long)Integer.MAX_VALUE;
        }
        int sum=0;
        long take=Integer.MAX_VALUE;
        long skip=Integer.MAX_VALUE;
        for(int i=idx;i<n;i++){
            sum+=arr[i];
            if(sum==target){
                take=(i-idx+1)+solve(arr,target,i+1,k-1);
            }
            if(sum>target) break;
        }
        skip=solve(arr,target,idx+1,k);
        return Math.min(take,skip);
    }

    public int minSumOfLengths(int[] arr, int target) {
        n=arr.length;
        long a=solve(arr,target,0,2);
        if(a>=Integer.MAX_VALUE){
            return -1;
        }else{
            return (int)a;
        }
    }
}

wrote this this can be memoised and appraoch is good to but here is this thing bhaii:
u cant do this kyuki hrr recursion me 0(n) and 0(n*2) memoise krdegaa hence n^2 to tle dedegaa in 10^5

hence think in terms of sliding window approach
class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n=arr.length;
        int minTillIdx[]=new int[n];
        Arrays.fill(minTillIdx,Integer.MAX_VALUE);

        int sum=0;
        int left=0;
        int result=Integer.MAX_VALUE;
        int min=Integer.MAX_VALUE;

        for(int right=0;right<n;right++){
            sum+=arr[right];
            while(sum>target){
                sum-=arr[left++];
            }
            if(sum==target){
                int len=right-left+1;
                if(left>0 && minTillIdx[left-1]!=Integer.MAX_VALUE){
                    result=Math.min(result,len+minTillIdx[left-1]);
                }
                min=Math.min(min,len);
            }

            minTillIdx[right]=min;
        }

        return result==Integer.MAX_VALUE? -1:result;
    }
}


 */