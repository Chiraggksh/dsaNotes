package dsaNotes.Greedy;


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

//https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/description/