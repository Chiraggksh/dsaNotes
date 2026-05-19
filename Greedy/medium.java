package dsaNotes.Greedy;
import java.util.*;


/* Jump game 1

bhai array di hui h terkoo jse 2,3,1,0,4 u start from 0 and your goal is to reach the end question is maximum u can jump to reach n?
jse isme i start at 0 toh m 2 max jump krr skta hu if m 1 brr jump kruga to last tk phoch jauga but if 2 brr kruga to 1 and then 0 phoch hi ni paugaaa

similarly with this eg: 3,2,1,0,4 ismee kitni possibilities lgaale ni phoch paegaa end tkkk so how can we?

dekh yee question sunte hi naa mne recursion lgane ka socha ki hrr element se check krke btade and true dede 
public boolean canJump(int[] nums) {
    return helper(nums, 0);
}

public boolean helper(int[] nums, int index) {
    if (index >= nums.length - 1) return true;

    for (int jump = 1; jump <= nums[index]; jump++) {
        if (helper(nums, index + jump)) {
            return true;
        }
    }

    return false;
}

code something like this but think bro  tu hrr index prr jaara h and then uske different optimisations check krr rha h exponential time complexity bnri h : 
we can optimise thiss ki memoisation krliaa ki is valuee p jaega toh itni valuee aari h 0(n^2) karib kchh
Boolean[] dp;

public boolean canJump(int[] nums) {
    dp = new Boolean[nums.length];
    return helper(nums, 0);
}

public boolean helper(int[] nums, int index) {
    if (index >= nums.length - 1) return true;

    if (dp[index] != null) return dp[index];

    for (int jump = 1; jump <= nums[index]; jump++) {
        if (helper(nums, index + jump)) {
            return dp[index] = true;
        }
    }

    return dp[index] = false;
}

butt isse behtrrr h bhaii apni greedy approach jisse solution 0(n) mee ara h lets see 
bhaii whatta beautiful logicc abee dkhh agar array me 0 element nhi hua toh what u thinkk krr ni paega? aage aage bdhta jaega and eventually end tk phoch jaega so truee hi aega
dikkt bss ek ki h ki agar 0 element aagyaa orr naa bdh paaya too

toh m to ye dkhuga na bhaii ki purane elements me koi aisa sher ka bccha h ko 0 ko paar krgya ho? kyuki chahe uss pe paar kia ho ya aage vale elements pr paar kiaa ho but usse pehle paar krnaa chahiee tbhi baat ki baat me baat aa paegiii
so thinking logically beshtt tarika h yeee maxIdx lelo sirf ye dkho max kitna jaa paara h and if aage bdhte bdhte max km hojata h means we cant reach at the element any how so return false thats itt vrna apna truee

tc: 0(n) and sc:0(1)
 */

class JumpGameOne {
    public boolean canJump(int[] nums) {
        int max=0;

        for(int i=0;i<nums.length;i++){
            if(max<i){return false;}
            max=Math.max(max, i+nums[i]);

        }

        return true;
    }
}

/* Jump game 2

guaranteed h ki ek way h jane kaa end tkk tell me min number of ways u can take to reach to end 

so basically vahi approach ki recursion use krega bhaii tu ab kyuki end tk ni jaana balki hrr element p jana h, hrr ways ko traverse krna h and then ek conclusion p phochna h ki yee element hoga

this was my approach
class Solution {

    public void helper(int arr[], int ptr, int count, int min[]){
        if(ptr>=arr.length-1){
            min[0]=Math.min(min[0],count);
            return;
        }
        for(int i=1;i<=arr[ptr];i++){
            helper(arr,ptr+i,count+1,min);
        }

    }

    public int jump(int[] nums) {
        int min[]=new int[1];
        min[0]=Integer.MAX_VALUE;

        helper(nums,0,0,min);
        return min[0];
    }
}

kch extra learning:
ab dekhh tune yee code likhaa good approach tho u can optimise itt more....ki aage check hi naa kre just use this in your loop
for(int i=1;i<=arr[ptr] && ptr+i<arr.length;i++){
    helper(arr, ptr+i, count+1, min);
}

now why did i sent min array and not variable?: bhaii simplee kher normal bhi chaljataa but it is used jb mjhe bhr vale variable func ki value change krni ho....variables are always sent as copy but array are not
for eg: 
public void fun(int x){
    x = 10;
}

public static void main(String[] args){
    int a = 5;
    fun(a);
    System.out.println(a);
} //will output 5 kyuki function me a ni bhja gya balki uski copy bhji gyii h but array me reference se bhja jaata h so this got clear 

orr striver code se bhi can be solved   
class Solution {

    public int helper(int arr[], int ptr, int count){
        if(ptr>=arr.length-1){
            return count;
        }
        int min=Integer.MAX_VALUE;
        for(int i=1;i<=arr[ptr];i++){
            int ans= helper(arr,ptr+i,count+1);
            min=Math.min(min,ans);
        }
        return min;
    }
    public int jump(int[] nums) {
        return helper(nums, 0, 0);
        
    }
}

but here is this thing: iski tc: exponential me aegi like we dicussed tc: 0(n^n) and sc:0(n)
and jb dp krlee then come back again and then solve thissss : so now we will solve with dfs + memoisation 


here to reduce it to n^2 we will use 2d dp:
okayy so better approach ye hoskti h bhaii kiii m dp ki array bnalu and then i store just ki uss index tk jane jane me mjhe kitna count lgrhaa h....it would be best and not goal tk jaane me hrr index kaa min count nikaalte rhee and then just bhaiii return krdiaa dp[n-1]
iski tc:0(n^2) and sc:0(n)

class Solution {
     // Function to compute the minimum number of jumps to reach the last index
    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        // Fill dp array with max value
        Arrays.fill(dp, Integer.MAX_VALUE);

        // Start index requires 0 jumps
        dp[0] = 0;

        // Traverse all indices
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= nums[i] && i + j < n; j++) {
                dp[i + j] = Math.min(dp[i + j], dp[i] + 1);
            }
        }

        // Return min jumps to reach end
        return dp[n - 1];
    }
}

now if i have used my previous recursion code:
class Solution {

    int dp[];

    public int helper(int arr[], int ptr, int count){
        if(ptr=arr.length-1){
            return dp[ptr]=count;
        }
        if(dp[ptr]!=-1) return dp[ptr];
        int min=Integer.MAX_VALUE;
        for(int i=1;i<=arr[ptr] && ptr+1<arr.length;i++){
            int ans= helper(arr,ptr+i,count+1);
            min=Math.min(min,ans);
        }
        return dp[ptr]=min;
    }
    public int jump(int[] nums) {
        dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return helper(nums, 0, 0);
        
    }
}

isme as u can see will create inconsistencies kyuki hrr ptr me count ki value alg aa skti h right? for eg: dp[3] pe 2 values aari h but for memoisation to work uski state ki value constant rehni chahie hence remove count completely
so we usedd different approach ki count htadiaa and rather simple normal 1d krdiaa agar uprr vali approach rkhtaa toh merko n^2 lgraaa hotaaa ho jata but 2d dp se
now lets seee 1d dp se another approach
did workkkk

now we knew ki dfs approach itni kaam ni aegii so we did bfs approach and hmara anss agyaa tha
class Solution {
    public int jump(int[] nums) {
        int n=nums.length;

        Queue<Integer> q=new LinkedList<>();
        int vis[]=new int[n];

        q.add(0);
        vis[0]=1;
        int steps=0;

        while(!q.isEmpty()){
            int sz=q.size();

            for(int k=0;k<sz;k++){ //size ka loop extra hota h
                int a=q.poll();
                if(a==n-1) return steps;
                for(int i=a+1;i<=a+nums[a] && i<n ;i++){
                    if(vis[i]!=1){
                        q.add(i);
                        vis[i]=1;
                    }
                }
            }
            
            steps++;
        }

        return -1;
        
    }
}

iski tc: 0(n)   sc:0(2n)

now we can use this bfs concept with greedy approach ki store kyu krre ho just have left and right ptr and jse hi right aata jae greedily sbse end tkk jaooo.....so
class Solution {
    public int jump(int[] nums) {
        int n=nums.length;
        if(n==1) return 0;
        int end=0;
        int start=0;
        int farthest=0;
        int count=0;


        while(end<n){
            for(int i=start;i<=end;i++){
                farthest=Math.max(farthest, i+nums[i]);
                if(farthest>=n-1) return count+1;
            }
            
            count++;
            start=end+1;
            end=farthest;


        }

        return count;
        
    }
}
this would be our code bhamiyaa and hence tc:0(n) and sc:0(1) huihuihui

and more optimised would be this same hi h bss 1ms me ajegaa ans
public int jump(int[] nums) {
        // Initialize jumps and range trackers
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        // Loop through array up to second last index
        for (int i = 0; i < nums.length - 1; i++) {
            // Update the farthest index we can reach
            farthest = Math.max(farthest, i + nums[i]);

            // If current index reaches the end of current range
            if (i == currentEnd) {
                // Increment jump count
                jumps++;

                // Update range to the farthest index
                currentEnd = farthest;
            }
        }

        // Return the total number of jumps
        return jumps;
    }

    bdd mee dkha same hi h huihuihui so no such big differnece we are good to do
 */

/* Job sequencing problem
bhaii simplee sorted scenario lekee chall terko job ki id, deadline or profit diaa hua h -> deadline se beyond kaam ni hona chahiee and vse hi apnaa maximum profit btaake dede bss ki kitna hogaa

approach kyaa hogii fir : bhai jitna m sch paara hu deadline worst tk add krr and apna profit k hisaab se sort krde array ko taki sare elements aajae 

class Job {
    int id, deadline, profit;

    Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

class Solution {

    public static void jobSequencing(Job jobs[], int n) {

        // Step 1: Sort jobs by profit (descending)
        Arrays.sort(jobs, (a, b) -> Integer.compare(b.profit, a.profit));

        // Step 2: Find max deadline
        int maxDeadline = 0;
        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }

        // Step 3: Create slots
        int slots[] = new int[maxDeadline + 1];
        Arrays.fill(slots, -1);

        int totalProfit = 0;
        int countJobs = 0;

        // Step 4: Assign jobs
        for (Job job : jobs) {

            for (int j = job.deadline; j > 0; j--) {
                if (slots[j] == -1) {
                    slots[j] = job.id;
                    totalProfit += job.profit;
                    countJobs++;
                    break;
                }
            }
        }

        System.out.println("Jobs done: " + countJobs);
        System.out.println("Total Profit: " + totalProfit);
    }

    tc: nlogn sorting + n for max + n*maxdeadline last loop imagine ki sare filled hgye h nd tum new values ko brr brr arrays me check krre hoo 
    sc:0( max deadline )

    for cp: ye last loop ko htaa skte ho and u can use dsu jisse direct empty node nikl kee ajaegiii fastly thats itt

 */

/* maximum number of events that can be attended?? lc 1353

You are given an array of events where events[i] = [startDayi, endDayi]. Every event i starts at startDayi and ends at endDayi.

You can attend an event i at any day d where startDayi <= d <= endDayi. You can only attend one event at any time d.

Return the maximum number of events you can attend.
Input: events = [[1,2],[2,3],[3,4]]
Output: 3

Input: events= [[1,2],[2,3],[3,4],[1,2]]
Output: 4

dekh bhaii jitna mein smjh paarha hu mere pss events ke dates h ki itna chlega itna chlega right? : toh m sbse pehle start day ke ascending me sort krleta hu taki pta rhe ki haan yaha se start h
 ab m us start day ke jitne h elements sbko add kruga min heap me and uska minimum lungaa means merko chahiee us din me se jonsa jldi khtm hora h uss din chalo and agar day zyada hgya end se toh remove krdena simplee as that
 orr aage jse jse din bdhte jare h and us din koi event start h toh minHeap me daldo taaki hm minimum end day p jaa paae and jo jldi khtm hora h jiska time kamm h usko bhj paeee thats itt good question


 */

 class MaxEvents {
    public int maxEvents(int[][] events) {
        Arrays.sort(events, (a,b)-> a[0]-b[0]);
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        int i=0;
        int n=events.length;
        int day=0;
        int count=0;

        while(i<n || !pq.isEmpty()){
            //agar koi day ni h toh first element ya koi bhi next element ko day manlo
            if (pq.isEmpty()){
                day=events[i][0];
            }
            //us day se jitne bhi events start hore h unko pq me daldo taki jldi khtm hone vala event nikal aae orr usmee ja ske
            while(i<n && events[i][0]<=day){
                pq.add(events[i][1]);
                i++;
            }
           //agar min heap me vo elements h jo khtm hochuuke h ki ab vo event me ni jaa skte day beet gyaa toh unhe htado min heap se 
            while(!pq.isEmpty() && pq.peek()<day){
                pq.remove();
            }
            // agar htane kee baad hmaraa kuch element bch jaata h means kch toh h jisme jaa skte h toh bss add krdo and day++ krdo simple
            if(!pq.isEmpty()){
                pq.remove();
                count++;
                day++;
            }

        }

        return count;
    }
}

/* n meetings in one room 

bhai terko hrr ek meeting ka start time dia h and end time diaa h : your work is to maximise meetings that can happen in a room if given ki ek brr me ek hi meeting hoskti h
for eg start: [0,3,1,5,5,8] and end: [5,4,2,9,7,9] so koi bhi order leloo but maximise the meeting so how will u
simple btt h yrr greedy bn maximum meeting chahiee toh vo meeting pehle jo na jo choti h and time kam legi isse mera count bdhegaa and ese ese hi bdhta jaegaa vahi kia hmne bdhte gyee aage: end time se sort krliaa and aage check krte rhe ki dusre kaa starting time iske end time se sahi h na
if h toh add krdo vrna just ignore thatt

import java.util.*;

class Main {

    static class Meeting {
        int start;
        int end;
        int idx;

        public Meeting(int start, int end, int idx) {
            this.start = start;
            this.end = end;
            this.idx = idx;
        }
    }

    public static void nMeetings(Meeting arr[]) {

        // Step 1: Sort by end time, then by index (optional)
        Arrays.sort(arr, (a, b) -> {
            if (a.end != b.end) return a.end - b.end;
            else return a.idx - b.idx;
        });

        // Step 2: Pick first meeting
        List<Integer> result = new ArrayList<>();
        result.add(arr[0].idx);
        int lastEnd = arr[0].end;

        // Step 3: Select remaining meetings
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].start > lastEnd) {
                result.add(arr[i].idx);
                lastEnd = arr[i].end;
            }
        }

        // Step 4: Output
        System.out.println("Maximum meetings: " + result.size());
        System.out.println("Meetings order: " + result);
    }

    public static void main(String[] args) {

        Meeting arr[] = {
            new Meeting(0, 5, 1),
            new Meeting(3, 4, 2),
            new Meeting(1, 2, 3),
            new Meeting(5, 9, 4),
            new Meeting(5, 7, 5),
            new Meeting(8, 9, 6)
        };

        nMeetings(arr);
    }
} 

good approach iski tc: 0(2n+nlogn) sc:0(3n+n if extra ds for idxx) 
 */

/* non overlapping intervals
bhaiii simple intervals diee hue h tjhe jse : [1,2 : 2,3 : 3,4 : 1,3] ye h array teriii kam se kamm removal krne h taki koi bhi interval overlap na kreee
jse 1,3 remove krdo bsss seedha httjaegeee vrna agar 1,2 and 2,3 remove krega to remove overlapping to bdhre h removals hme minimum rkhna h

broo nice approach we learnt: abhi hi tune n meetings in one room kia h right? so usme kyaa tha hum overlapping jo jo the unko htare the and jo ni the jo unique the unko add kie jare the right?
toh aisa ni krloo ki non overlapping nikaal lo aram se end time se sort krke and size se minus krdenaa anss aajaegaa as simple as thatt
kyuki hmne usko max meeting nikalaa toh zaahir si baat h iskaa minimum hi niklegaaa inverse so sorted yee 

tc:0(nlogn+n)

//disclaimer: this code wont work
class NonOverlapping {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> a[1]-b[1]);
        int count=1;

        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=intervals[i-1][1]){
                count++;
            }
        }

        return intervals.length-count;
        
    }
} bro u tried this logic but this code will break out bcz tu end interval second last ka check krra h without knowing vo intervals m count hua bhi yaa ni hence tjhe eknew variable chahie hi hoga jo actual intervals jo count hore h
 unka end point store krra hooo
 */

 class NonOverlapping {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> a[1]-b[1]);
        int count=1;
        int lastend=intervals[0][1];

        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=lastend){
                count++;
                lastend=intervals[i][1];
            }
        }

        return intervals.length-count;
        
    }
}

/* merge intervals
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->
        (a[0]==b[0])?(a[1]-b[1]):(a[0]-b[0])
        );

        List<int[]> list=new ArrayList<>();
        int current[]=intervals[0];

        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=current[1]){ //<= hoga not just <
                current[1]=Math.max(current[1],intervals[i][1]);
            }else{
                list.add(current); //ye important edge case h ki yee toh add krdena vrna end vala rehjaegaa bhamiyaaa 
                current=intervals[i];
            }
            

        }
        list.add(current);

        return list.toArray(new int [list.size()][]);
        
    }
} ye logic toh terko aata h bss implementation me dikkt huii baaki toh sbb sorted h 
 */

/* Insert intervals:
bhaii interval array di hui h terko jse [[1,3][6,9]] non overlapping h yee ek dusre se now u have a new interval : [2,5] tjhe ye intervals ke beech me add krna h such that non overlapping hi rhee
and if overlapp aata h toh inko combine krkee likhnaa h more simple now
 and intervals are already in sorted order 

 bhaiii good approach yrr dkhh sare elementss prr jaata rehh and ek cheez to given h ki array elements sorted h toh usme to overlapping ki samasya ni aegi
 main samasya tb aaskti h jbb new element add hoga means uss add position ki left side and right side hmne dkhnii h
 so hm array p traverse kregee if end se pehlee ara h new interval ka start means overlap and start ke baad ara h start ka end means overlapping so we will do this and if ni aara and start bda hgyaa h end se toh simply usse phlee add krdengee
 and ye to pta hi h left most hmesha min hoga and right most would be maximum of all 3 points to merge them at besthh

 and ans add me array ki tension mtt lee new array lelio as simple as that 

 tc:0(n) and sc:0(n) and this is the only optimal isse optimal ni jaa skta bhaii tjhee hrr element traverse krne hi pdengeee
 */

 class InsertIntervals {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n=intervals.length;
        List<int[]> ans=new ArrayList<>();
        int i=0;
    
    

        while(i<n && intervals[i][1]<newInterval[0]){
            ans.add(intervals[i]);
            i++;
        }

        while(i<n && intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;
        }
        ans.add(newInterval);

        while(i<n){
            ans.add(intervals[i]);
            i++;
        }

        return ans.toArray(new int[ans.size()][]);


    }
}

/* minimum number of platforms required for railway
bhaiii terko hrr ek train ka arrival time and departure time diaa h 24 hours format mein
your work is to tell kitne km se kam platforms lgg sktee h 

for eg: 
arr[]= 900, 945, 955, 1100, 1500, 1800 
dep[]= 920, 1200, 1130, 1150, 1900, 2000

iska total ans 3 aegaa ki 3 min platform lgenge

mera approach yee thaa:
class Solution {
    class Set{
        int arrival;
        int departure;
        int idx;
        
        public Set(int arrival, int departure,int idx){
            this.arrival=arrival;
            this.departure=departure;
            this.idx=idx;   
        }
    }
    
    public int minPlatform(int arr[], int dep[]) {
        //  code here
        int n=arr.length;
        Set arr1[]=new Set[n];
        
        for(int i=0;i<n;i++){
            arr1[i]=new Set(arr[i],dep[i],i);
        }
        
        Arrays.sort(arr1,(a,b)->a.arrival-b.arrival);
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        
        pq.add(arr1[0].departure);
        int count=1;
        
        for(int i=1;i<n;i++){
            if(arr1[i].arrival<=pq.peek()){
                count++;
                pq.add(arr1[i].departure);
                continue;
                
            }
            pq.remove();
            pq.add(arr1[i].departure);
            
        }
        
        return count;
        
    }
}

and it got solved successfully! huihuihuihuihuihui mannn we didd itt
tc: n for creating set array, nlogn for sorting, pq me add and remove so logn*n so total it is around nlogn
sc:0(3n+ pq ki space)

now striver approach dkhte h
dkhh brute force kyaa aegaa hmee --> ki ek ek krkeee train le and check kree ki bhaii intersect krri h kyaa agar krri h toh ++ krdooo vrnaa rehndoo right
intersection ki condition kya hogi?? --> max(start1, start2) <= min(end1, end2) yee hogii so vahi 0(n^2) ka loop ab ismee hum hrr ek train kaa check krrr rhe h ki max itna intersection hoskta h right

class Solution {
    public int minPlatform(int arr[], int dep[]) {
        int n = arr.length;
        int maxPlatforms = 0;

        for (int i = 0; i < n; i++) {
            int count = 1; // current train

            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                // check overlap
                if (Math.max(arr[i], arr[j]) <= Math.min(dep[i], dep[j])) {
                    count++;
                }
            }

            maxPlatforms = Math.max(maxPlatforms, count);
        }

        return maxPlatforms;
    }
}

0(n^2) hogii 

now besthhht optimal approach:
bhaii imagine tuu platform k uprr khada sb dkhrha h as the time passes by (remember time ke according dkhioo ksee chlrha h) so as the time passes by hum krtee rhege age and dheerer dheere check krte rhege
kitne arrive hue kitne depart hue uss time p ->> arrival hoga us time p to count ++ krdenge , agar departure hoga us time p toh count-- krdenge and max variable rkhegee dkhne ke lie   

demnn bhaii ya to tu extra space legaa but we can do this beshht arree mere bhaii apne arrival ko alg sort krlee and departure ko alg sort krlee
fir 2 pointer lgaa and check krtaa rehh --> jonse chota h if a h toh count++ vrna d h toh count-- thats itt
demnn nice approach mzaa agyaaa
 
isse tc:0(nlogn) and sc:0(1)

public int minPlatform(int arr[], int dep[]) {
        int n = arr.length;

        Arrays.sort(arr);
        Arrays.sort(dep);

        int i = 0, j = 0;
        int platforms = 0;
        int maxPlatforms = 0;

        while (i < n) {

            // If train arrives before previous departs → need new platform
            if (arr[i] <= dep[j]) {
                platforms++;
                i++;
            } 
            // Train departs → free a platform
            else {
                platforms--;
                j++;
            }

            maxPlatforms = Math.max(maxPlatforms, platforms);
        }

        return maxPlatforms;
    }

tc: (2nlogn + 2n ki dono array me traverse krre ho ap) so 2 (nlogn+n)
 */

/* candy qosan

bhaii terko array di hui h candy ki condition iss hrr bcche ko ek ek candy toh milni chahiee + apne neighbour se zyada milni chahiee agar vo neighbour bda h tohh both left and right check kroww
lc : 135

eg: 1,2,3 --> 1 ko milegi 1 and then 2 ko zyada milni chahiee toh 2 milegi and 3 ko milegi 3 so total 6 hogyi
    ye hmne check kiaa sirf left neighbour se if right se dkhu toh : 3 ko milskti h 1,1,1 min but isme dono side dkhnaa thaa toh hmne uprr vala leliaa ki max lelo utne me kaam chl jaegaa

    eg2: 1,3,2,1 --> left se dkhogee and right se dkhoge to anss 7 aegaa ki itni to lgegi hi lgegii

brute approach kyaa hoskti ?
consider array : [0,2,4,3,2,1,1,3,5,6,4,0,0] iska left se check kroge tohh aega 1,2,3,1,1,1,1,2,3,4,1,1,1 and right se kroge to aega 1,1,4,3,2,1,1,1,1,3,2,1,1 and bs inka max lelo kyuki left ko satsfy krra hoga toh vo right ko bhi krr hi rha hoga thatss itt
so bss good baatcheet hogyiii yeee hgya anss

tc: 0(3n) and sc:0(2n) 

public int candy(int[] ratings) {
        int n = ratings.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: initialize
        for (int i = 0; i < n; i++) {
            left[i] = 1;   //or simply first and last element ko 1 krdoo bss thats it 
            right[i] = 1;
        }

        // Step 2: left → right
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Step 3: right → left
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Step 4: take max
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += Math.max(left[i], right[i]);
        }

        return total;
    }

optimisation? reduce the sc now 
bhai aisa bhi to krr skte h na hum ki right array ki zrurt hi naa pde: dekh first loop me left store krloww but right me naa store naa krw bss value nikaalo and apnaa max krdo thats itt 

public int candy(int[] ratings) {
        int n = ratings.length;

        int[] left = new int[n];

        // Step 1: initialize
        left[0] = 1;

        // Step 2: left → right
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 3: right → left (no array, just variable)
        int right = 1;
        int total = Math.max(left[n - 1], right);

        for (int i = n - 2; i >= 0; i--) {

            if (ratings[i] > ratings[i + 1]) {
                right = right + 1;
            } else {
                right = 1;
            }

            total += Math.max(left[i], right);
        }

        return total;
    } this will be my code with 

    tc: 0(2n) and sc:0(n) hogyi butt more reduce the space complexity so how can uu?

more optimised?
using concept of slopee bhaii simple sii baat h terii jitni bhi valuesss thi naa uska slope typee bnalee toh eventually curve sa bnn jaegaa heina?
ab shuru krr incline me ek ek bdhaata jaa and ese hi jb decline aae toh niche se start krr taki - me naa jae values vahi btt yaa toh 1,2,3,4,5 niche se kruu yaaa uprr se ek hi baat h heinaa
toh upar se hi chalu krdio jb peak aae and apnaa jb decline ka max aae toh peak se change krlena taki dono ko satisfy kre and then

bhaii ese hi same plateau h toh 1,1 leloo and if ni h toh apnaa janaab curve ka again calculate krowww good approach this iss

pattern dekhh mere bhai ye code jb jb chlegaa jb mjhee apne right vaale ka bhi and left vaale ka bhi dono ka dhyaan rkhna ho abhi tkk hum 2 separate array bnaarhe the ki phle left dkho and then right dkho but turns out
itni kyu load leni in cheezo kii ? --> simple apna 

tc:0(n) and sc:0(1)
 */

class Candy {
    public int candy(int[] ratings) {
        int n=ratings.length;
        int i=1;
        int sum=1;


        while(i<n){
            if(ratings[i]==ratings[i-1]){
                sum+=1;
                i++;
                continue;
            }
            int peak=1;

            while(i<n && ratings[i]>ratings[i-1]){
                
                peak++;
                sum+=peak;
                i++;
            }
            int down= 1;
            while(i<n && ratings[i]<ratings[i-1]){
                sum+=down;
                down++;
                i++;
            }

            if(down>peak){
                sum+=down-peak;
            }

        }

        return sum;
    }
}

