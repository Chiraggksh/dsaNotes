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
and jb dp krlee then come back again and then solve thissss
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