
/* bag of tokens problem: lc 948

very easy question score bdhana tha bss
class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int n=tokens.length;
        int right= n-1;
        int left=0;
        int score=0;
        int maxScore=0;


        while(left<=right){
            if(tokens[left]<=power){
                power-=tokens[left];
                score++;
                maxScore=Math.max(maxScore, score);
                left++;
            } else if(score>=1){
                power+=tokens[right];
                score--;
                right--;
            } else{
                return maxScore;
            }

        }

        return maxScore;
    }
}

 */

/* boats to save peopleeeee lc 881

2 bnde akste h bss and limit de rkhi h and people weight arr

so this was my code khudse which got submitted:
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n=people.length;
        int sum=0;
        int boats=0;
        int i=0;
        int right=n-1;

       while(i<=right){
        while(people[right]>limit){right--;}
        sum+=people[right];
        right--;

        if(i<=right && sum<limit){
            sum+=people[i];
            i++;
            
        }

        if(sum>limit){
            i--;
        }
        boats++;
        sum=0;
       }

       return boats;
    }
}

now code story with mik code:
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n=people.length;
        int sum=0;
        int boats=0;
        int i=0;
        int right=n-1;

       while(i<=right){
        while(people[right]>limit){right--;}
        sum+=people[right];
        right--;

        if(i<=right && sum<limit){
            sum+=people[i];
            i++;
            
        }

        if(sum>limit){
            i--;
        }
        boats++;
        sum=0;
       }

       return boats;
    }
}

seedha 2 ptr lgaoo na janaab
 */

/*
lc 3914: min operations to make array non decreasing:

bhaii vahi approach ki tu ksee krr skta h : agar manle tu if nums[i]<nums[i-1] hojata h toh mjhe bss agar mne ek element ka subarray liaa toh mere lie bht bt vali btt h operations bdh jaegee heina so better: koshish kro subarray lere ho puri
ye sbse beshtt strategy h bhaii kyuki isse hmara anss naa to khrb hora h , naa itna optimise hora difference stays same -> jb b chotu ajaee toh puri subarray me change maaro sbse beshht approach h ye ek ek element ko loge to ans khrbb aegaa
ab beshht approach as we know ki difference same hi rhega no matter m kitna bdhaaalu toh agar still element chota hota h toh ans me add krte jaoo good approach bhaiii genwinn

class Solution {
    public long minOperations(int[] nums) {
       int n=nums.length;
       long count=0;

       for(int i=1;i<n;i++){
        if(nums[i]<nums[i-1]){
            count+=nums[i-1]-nums[i];
        }

       } 
       return count;
    }
}
sortedd bhaii ittu sa tha qosan bss
*/

/* minimise array sum using divisible replacement : lc 3927

bhai isme o(n^2) ka approach ye hoga ki phle toh chalo sort krlo and end se check krtee rho ek ek element and then first se check kroww konsa aisa divisor h jo usko dividee krra h
isse ajaegaa but tc would be 0(n^2)

2 sol:

space optimised:
bhaiii good approach this is : apna shanti se dkhh this one is space optimised : toh hmne kyaa kiaa sbhi elements ko ordered hashmap me daldiaa with their frequencies and then ek ek krke element chlayaaa (note: order is important takiii sb ek ek krkee hore ho)
then hrr ek element hashmap kaa maxx element tkk traverse krega ki uska element exist krta h ya ni and if exist krta h toh sum me add krdow and uski freq = 0 krdoww thats itt.....isse good hojaegaa orr aage kisi number me use bhi ni aegaa
eseee hrr ek elementtt

toh time complexity: nlogn for keeping a hashmap ordered + n * for every element vo kaam krega toh m/el1 + m/el2 + m/el3......hojaga m(1/el1+ 1/el2 + 1/el3....) total hojaegaa mlogm * logm (for hasmap lookup)
hence total hojaegaaa nlogn + mlogm^2
and space complexity optimised : 0(n) just hashmap....

class Solution {
    public long minArraySum(int[] nums) {
        TreeMap<Long,Long> map=new TreeMap<>();
        Long max=Long.MIN_VALUE;
        int n=nums.length;

        for(int i=0;i<n;i++){
            map.put((long) nums[i],map.getOrDefault((long) nums[i],0L)+1L);
            max=Math.max(max,nums[i]);
        }
        long sum=0;

        for(Long a: map.keySet()){
            if(map.get(a)!=0){
                for(long curr=a;curr<=max;curr+=a){
                    if(map.containsKey(curr) && map.get(curr)!=0){
                        sum+=a*map.get(curr);
                        map.put(curr,0L);;
                    
                    }
                }
            
                    
                
            }


        }

        return sum;
    }
}
try to have everything in long this will help u in longer run vrna bht dikktee ari h


time optimised: sieve methodd use kregee isme hum
nothinggg ek array bnaloo different than this: jismee maxel+1 tkk ka size h anddd usmee freq rkhloo now start with same process and ek ek krkee sb elementt ke multiple prr jao and if 0 ni h toh add krdoo thats itt nothing else

sieve method observation: When you need information about MANY numbers from 1 to N repeatedly.

so tc: 0(m+nlogn)

class Solution {
    public long minArraySum(int[] nums) {
        int n=nums.length;
        long max=Arrays.stream(nums).max().getAsInt();

        long freq[]=new long[(int) max+1];

        for(Integer a: nums){
            freq[a]++;
        }

        long sum=0;
        for(long a=0;a<=max;a++){
            if (freq[(int) a] == 0) continue;
             for(long curr=a;curr<=max;curr+=a){
                if(freq[(int) curr]>0){
                    sum += freq[(int) curr] * a;
                    freq[(int) curr] = 0;
                }
             }
        }

        return sum;
       
    }
}
 */

/* jump game 9: 3660

merii approach ye thi:
class Solution {
    public int[] maxValue(int[] nums) {
        int n=nums.length;


        int max[]=new int[n];
        int min[]=new int[n];
        max[0]=nums[0];
        min[n-1]=nums[n-1];

        for(int i=1;i<n;i++){
            int idx=n-i-1;
            max[i]=Math.max(max[i-1],nums[i]);
            min[idx]=Math.min(min[idx+1],nums[idx]);
        }

        for(int i=0;i<n;i++){
            int max1=0;
            int max2=0;

            if(i!=0 && nums[i]<max[i-1]){
                max1=max[i-1];
            }

            if((i!=n-1) && (nums[i]>min[i+1]) && max[i]>min[i+1]){
                max2=max[i];
            }

            if(max1!=0 || max2!=0){
                nums[i]=Math.max(max1,max2);
            }
        }

        return nums;
        
    }
} but isme failing for second test case: [2,3,1] me output 3,3,3 ana chahie mera aara h 2,3,3 as vo sirf common vali hi check krra hamming

code story with mik :
bhaiii sbse phle brute approach graph approach hogi

-> ek ek krke element lele and then adjacency list bnaale ki vo element kaha kahaa jaa skta h and then fir us element se kaha kaha jaaya ja skta h and something like dfs approach and isi process me max value update hoti rhegii
but isme dikkt ye h dfs : 0v.(v+e): n^2 tk chla jaegaaaa hence discardedd
but still isme hum graphs with dp memoisation ka concept use krr skte h tho it will be n^2 but learning ke perspective se dkhee toh:

import java.util.*;

class Solution {

    public int[] maxReachable(int[] nums) {
        int n = nums.length;

        // adjacency list
        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                // forward jump
                if (nums[j] < nums[i]) {
                    graph[i].add(j);
                }

                // backward jump
                if (nums[i] > nums[j]) {
                    graph[j].add(i);
                }
            }
        }

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = dfs(i, graph, nums, dp);
        }

        return ans;
    }

    private int dfs(int node,
                    List<Integer>[] graph,
                    int[] nums,
                    int[] dp) {

        // memoization
        if (dp[node] != -1) {
            return dp[node];
        }

        int maxValue = nums[node];

        for (int neighbor : graph[node]) {

            maxValue = Math.max(
                maxValue,
                dfs(neighbor, graph, nums, dp)
            );
        }

        return dp[node] = maxValue;
    }
}

-> next optimal sol: for every element i tu check krr ki usse bdi valuee phlee left jaa means max lele from left to right and then uss element p jake check krr ki element ke aage valee me kahi jaa skta h kya
kyuki element se piche to alr max prr h tuu....main to aage ka dkhna h ki kahi phoch paare ho so we thought ki aage m min se jaaskta hu toh m check kruga ki if min[i+1]>=max[i] tb shydd mushkil hoga jaana toh m seedha leftmax[i] hi return kradugaaa


 */

class Jumpgame9 {
    public int[] maxValue(int[] nums) {
        int n=nums.length;


        int max[]=new int[n];
        int min[]=new int[n];
        max[0]=nums[0];
        min[n-1]=nums[n-1];

        for(int i=1;i<n;i++){
            int idx=n-i-1;
            max[i]=Math.max(max[i-1],nums[i]);
            min[idx]=Math.min(min[idx+1],nums[idx]);
        }

        nums[n-1]=max[n-1]; //last vale me tu right toh ja niskta hence best would be ki bhaii left me jo koisa bhi maximum element ho vo dedoo bss
        for(int i=n-2;i>=0;i--){
            if(max[i]<=min[i+1]){ //tb toh jo element aapne besht mana h vahi theek h kyuki element ke aage vale sare bde elements h
                nums[i]=max[i];
            }
            else{
                nums[i]=nums[i+1]; //simplee jo aage vala ans tha vahi iska bhi ans hogaa 
            }
        }

        return nums;
        
    }
}

/* lc : 1306 jump game 3

bhaii saaf seedhi recursion lgegii or memoise krne ki zrurt ni as we are using -ve concept/ visited concept ki infinite cycle na hojae ki 3-><-3 esee brr brr hore h
so no dp just recursion

class Solution {
    int n;

    public boolean solve(int arr[], int idx){
        if(idx<0 || idx>=n || arr[idx]<0) return false; //checking visited array or index out of bounds
        if(arr[idx]==0) return true;
        arr[idx]*=-1;
        return solve(arr,idx+arr[idx]) || solve(arr, idx-arr[idx]);
    }
    public boolean canReach(int[] arr, int start) {
        n=arr.length;

        return solve(arr,start);
        
    }
}
this would be our recursion code: essentially dfs algoo h yeee so now lets try with bfs approach how will we
class Solution {
    private boolean bfs(int[] arr, int start, int n) {
        Queue<Integer> que = new LinkedList<>();
        que.add(start);

        while(!que.isEmpty()) {
            int curr = que.poll();

            //reached 0
            if(arr[curr] == 0)
                return true;

            //This was visited before. Ignore
            if(arr[curr] < 0)
                continue;

            int left  = curr + arr[curr];
            int right = curr - arr[curr];

            if(left >= 0 && left < n)
                que.add(left);
            if(right >= 0 && right < n)
                que.add(right);

            //curr is visited and its neighbours are explored. We don't need it
            arr[curr] = -arr[curr];
        }

        return false;
    }

    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        return bfs(arr, start, n);
    }
}

both have their tc:0(n) and sc:0(n)
 */

/* jump game 4 : lc 1345 asked by google, microsoft, adobe

sbse phle m dhurandhar bnaa and socha 0(n) mee aaskta tohh so i thought ki max idx store krlu hashmap me and then logic lgauu something like this 
class Solution {
    public int minJumps(int[] arr) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(arr[i],i);
        }
        int i=0;
        int count=0;
        

        while(i<n){
            if(i==n-1) return count;

            int a=map.get(arr[i]);
            int b= i>0? map.get(arr[i-1]): 0;
            int c= i<n-1? map.get(arr[i+1]):0;

            if(a>=b && a>=c) i=a;
            else if(b>=a && b>=c) i=i-1;
            else if(c>=a && c>=b) i=i+1;

            
            count++;
        }

        return count;

        
    }
}

but it failed kyuki zruri thodi optimal solution mera max index p jake hi aara ho aisa bhi to hoskta h ki kahi orr jake kahi orr aara hoo
try this code with this test cse: [7,7,2,1,7,7,7,3,4,1]

now ab yee ni hosktaa toh we thought and then came out with recursion plan ki recursion lgaskte h butt aage numbers pta hone chahiee toh unhe store krna pdega something like nodes and edges vala scene toh yee toh traversal hgyaa h
bfs/ dfs somethingg

so we thought of doing this with dfs + memoisation:
but here dfs will result in TLE kyuki pehli baat dfs random order me jaata h and even if tum memoise krre ho zruri thodi jo value daalre ho vo pakki min hi aegiii right?? so think sub optimal deskta h not pakka optimal
jabki bfs me it will stop as soon as it reaches means usme elements phle aegeeeee
memoisation toh work kregii ni bhaii kyukii abhi btayaa so normal dfss hi krni pdegiii

class Solution {
    
    boolean[] visited;
    int[] t;
    HashMap<Integer, List<Integer>> mp;
    
    public int solve_DFS(int[] arr, int idx) {
        
        //reached destination
        if(idx == arr.length - 1)
            return 0;
        
        int min_step = Integer.MAX_VALUE;
        
        // jump to idx + 1
        if(idx + 1 < arr.length && !visited[idx + 1]) {
            visited[idx + 1] = true;
            
            min_step = Math.min(min_step,
                                solve_DFS(arr, idx + 1) + 1);
            
            //you need to do this for trying
            //(idx-1) and same number indices
            visited[idx + 1] = false;
        }
        
        // jump to idx - 1
        if(idx - 1 >= 0 && !visited[idx - 1]) {
            visited[idx - 1] = true;
            
            min_step = Math.min(min_step,
                                solve_DFS(arr, idx - 1) + 1);
            
            visited[idx - 1] = false;
        }
        
        // jump to same number with different idx
        for(int next_idx : mp.get(arr[idx])) {
            
            if(next_idx == idx)
                continue;
            
            if(!visited[next_idx]) {
                visited[next_idx] = true;
                
                min_step = Math.min(min_step,
                                    solve_DFS(arr, next_idx) + 1);
                
                visited[next_idx] = false;
            }
        }
        
        t[idx] = Math.min(t[idx], min_step);
        
        return t[idx];
    }
    
    public int minJumps(int[] arr) {
        int n = arr.length;
        
        visited = new boolean[n];
        t = new int[n];
        
        Arrays.fill(t, Integer.MAX_VALUE);
        
        mp = new HashMap<>();
        
        for(int i = 0; i < n; i++) {
            mp.putIfAbsent(arr[i], new ArrayList<>());
            mp.get(arr[i]).add(i);
        }
        
        visited[0] = true;
        
        return solve_DFS(arr, 0);
    }
}

ek cheez dhyaan rkhio bhaii jb bhi min count ki baat hoee so always think of bfs ki queue ka use krke tuu aage aage bdhtaa jaega
so lets try using queues:

iskee bhi many such options can be there
lets code khudsee

class Solution {
    class Pair{
        int idx;
        int steps;

        public Pair(int idx,int steps){
            this.idx=idx;
            this.steps=steps;
        }
    }


    public int minJumps(int[] arr) {
        int n=arr.length;
        HashMap<Integer, List<Integer>> map=new HashMap<>();

        for(int i=0;i<n;i++){
            map.putIfAbsent(arr[i],new ArrayList<>());
            map.get(arr[i]).add(i);
        }

        Queue<Pair> q=new LinkedList<>();
        int vis[]=new int[n];

        q.add(new Pair(0,0));
        vis[0]=1;

        while(!q.isEmpty()){
            Pair p=q.poll();
            int idx=p.idx;
            int steps=p.steps;

            if(idx==n-1) return steps;

            if(idx-1>=0 && vis[idx-1]!=1){
                q.add(new Pair(idx-1,steps+1));
                vis[idx-1]=1;
            }

            if(idx+1<=n-1 && vis[idx+1]!=1){
                q.add(new Pair(idx+1,steps+1));
                vis[idx+1]=1;
            }

            if(map.containsKey(arr[idx])){
                for(Integer a:map.get(arr[idx])){
                if(vis[a]!=1){
                    q.add(new Pair(a,steps+1));
                    vis[a]=1;
                }
            }
            map.remove(arr[idx]); // ye bht zruurii h given the constraintss bhaii mereee 

            }


            
        }

        return -1;
        
    }
}

demnnn first try me hi sett hgyaa either i can use this approach of code ki new class bnaii yaa fir 
class Solution {
    public int minJumps(int[] arr) {
        int n = arr.length;

        if (n == 1) return 0;

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        // Store all indices of same value
        for (int i = 0; i < n; i++) {
            map.putIfAbsent(arr[i], new ArrayList<>());
            map.get(arr[i]).add(i);
        }

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        q.offer(0);
        visited[0] = true;

        int jumps = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int k = 0; k < size; k++) {
                int idx = q.poll();

                if (idx == n - 1) {
                    return jumps;
                }

                // i - 1
                if (idx - 1 >= 0 && !visited[idx - 1]) {
                    visited[idx - 1] = true;
                    q.offer(idx - 1);
                }

                // i + 1
                if (idx + 1 < n && !visited[idx + 1]) {
                    visited[idx + 1] = true;
                    q.offer(idx + 1);
                }

                // Same value jumps
                if (map.containsKey(arr[idx])) {
                    for (int next : map.get(arr[idx])) {
                        if (!visited[next]) {
                            visited[next] = true;
                            q.offer(next);
                        }
                    }

                    // Important optimization
                    map.remove(arr[idx]);
                }
            }

            jumps++;
        }

        return -1;
    }
}

bss yehi ki map ko remove krdogee tohh tmhara kaam asan hojaegaaa
vseee toh tc: 0(n^2) aatiii butt map.remove krnee ke baad hmarii tc:0(n) hogyii kyuki every element was processed just once 

 */


/* max total values of covered indices: lc 3952 contest q3

bhaii hmne phle approach lgaii greedy one
class Solution {
    public long maxTotal(int[] nums, String s) {
        int n=nums.length;
        int sum=0;
        int vis[]=new int[n];
        if(s.charAt(0)=='1'){
            sum+=nums[0];
            vis[0]=1;
        }

        for(int i=1;i<n;i++){
            if(s.charAt(i)=='1'){
                if(vis[i-1]!=1 && nums[i-1]>nums[i]){
                    vis[i-1]=1;
                    sum+=nums[i-1];
                    
                }else{
                    sum+=nums[i];
                    vis[i]=1;
                }

            }
        }

        return sum;
    }
}

this was our approach but the thing is it is failing for [11,11,14,10] output coming is 35 and it is 36 so this means greedy ni we have to go with dp

now: bhaii greedy hi chl jaegaaa but next level approachhh seekhi ki aree dkhh agar sirf ek 1 ho side me 0 ho toh hum normal max lelega right?
but if continuous 1 h means for eg 0111 to it can be 1011, 1101, 1110, orr many such means continuous ones me choti value ni lege hum kyuki koi ek value discard krni h henceee good appraoch


so bhaii done and dustedd

class Solution {

    public long findMin(int nums[],int start,int end){
        int start1=start;
        if(start<0) start1=0;
        int min=Integer.MAX_VALUE;
        long sum=0;
        for(int i=start1;i<=end;i++){
            sum+=(long) nums[i];
            min=Math.min(min,nums[i]);

        }

        return start<0? sum: sum-(long)min;
    }

    public long maxTotal(int[] nums, String s) {
        int n=nums.length;
        long sum=0;

        int i=0;

        while(i<n){
            if(s.charAt(i)=='1'){
                int start=i-1;
                int end=i;
                while(i<n && s.charAt(i)=='1'){
                    end=i;
                    i++;
                }
                sum+=findMin(nums,start,end);
            }else{
                i++;
            }
        }

        return sum;
    }
} this is ourr approachh next level mkcc mst seekha 

*/


/* max ice cream bars: lc 1833

approach 1: greedy se sort and then apply logic

approach 2: counting sort: just work on frequency thats itt main logic yehi hota h bhaiii:

class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int max=Arrays.stream(costs).max().getAsInt();
        int freq[]=new int[max+1];

        for(Integer a: costs){
            freq[a]++;
        }
        int ans=0;

        for(int i=0;i<=max;i++){
            if(freq[i]==0) continue;

            if(coins<i) break;

            int possibleBuys=Math.min(freq[i],coins/i);
            ans+=possibleBuys;
            coins-=possibleBuys*i;
        }

        return ans;

        
    }
}



appraoch 3: recursion bhi lggskta h with dp:
class Solution {

    public int helper(int count[], int coins, int idx){
        if(idx==count.length){
            return 0;
        }
        int notTake=helper(count,coins,idx+1);
        int take=Integer.MIN_VALUE;

        if(count[idx]<=coins){
            take=1+helper(count,coins-count[idx],idx+1);
        }

        return Math.max(take,notTake);
    }
    public int maxIceCream(int[] costs, int coins) {
        return helper(costs,coins,0);
        
    }
}

this was recursion code now memoisation code
class Solution {
    int dp[][];

    public int helper(int count[], int coins, int idx){
        if(idx==count.length){
            return dp[coins][idx]=0;
        }

        if(dp[coins][idx]!=-1){
            return dp[coins][idx];
        }
        int notTake=helper(count,coins,idx+1);
        int take=Integer.MIN_VALUE;
        if(count[idx]<=coins){
            take=1+helper(count,coins-count[idx],idx+1);
        }

        return dp[coins][idx]=Math.max(take,notTake);
    }
    public int maxIceCream(int[] costs, int coins) {
        dp=new int[coins+1][costs.length+1];
        for(int[] row : dp){
    Arrays.fill(row,-1);
}
        return helper(costs,coins,0);
        
    }
}

bhaii mza agya tabulation approach now:
class Solution {

    public int maxIceCream(int[] costs, int coins) {

        int n = costs.length;

        int[][] dp = new int[coins + 1][n + 1];

        // Base Case:
        // dp[c][n] = 0 for all c
        for(int c = 0; c <= coins; c++) {
            dp[c][n] = 0;
        }

        for(int c = 0; c <= coins; c++) {

            for(int idx = n-1; idx>=0; idx--) {

                int notTake = dp[c][idx + 1];

                int take = 0;

                if(costs[idx] <= c) {
                    take = 1 + dp[c - costs[idx]][idx + 1];
                }

                dp[c][idx] = Math.max(take, notTake);
            }
        }

        return dp[coins][0];
    }
}

 */

/* count sort: lc 2037

bhaiii m sochrha thaa ki hrr element dkhnaa pdegaa and then solve krna pdega but turns out ki bhaii meree recursion kyu usee krna h ....rather just sort both of them and jse hi sort krlegaa baaki cheeze sorted
tjhee bss pss pss hi bethana h logo ko tochahee kaisa bhi ho sbse phle ko sabse phle bithadeeee

sort kse kroge: nlogn lgega vse but agar numbers 1-100 diaa hua h bhaii constraints me tohh bss jse hi values ajati h simple apna values daalo andd jse hi both i and j 1 to freq ka abs nikaaldo thats itt
isse hme nlogn me sort krne ki zrurt ni pdegi seedha 0(n) me hojaega workk

isse tc:0(n+n+n) thats itt

class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int n=seats.length;
        int seatsFreq[]=new int[101];
        int studentsFreq[]=new int[101];

        for(Integer a:seats){
            seatsFreq[a]++;
        }
        for(Integer a: students){
            studentsFreq[a]++;
        }

        int i=0;
        int j=0;
        int minMoves=0;

        while(i<101 && j<101){
            if(seatsFreq[i]>=1 && studentsFreq[j]>=1){
                minMoves+=Math.abs(j-i);
                seatsFreq[i]--;
                studentsFreq[j]--;
            }

            i=seatsFreq[i]>=1? i:i+1;
            j=studentsFreq[j]>=1? j:j+1;
        }

        return minMoves;
        
    }
}

kch choti moti gltiyaa huiii jse finding absolute, i and j kaa seekha kya return krra h thats itt 
 */

/* lc 1846 greedy approach

class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        int maxPossible=Arrays.stream(arr).max().getAsInt();
        long freq[]=new long[maxPossible+1];

        for(Integer a:arr){
            freq[a]++;
        }

        int idx=1;
        int n=freq.length;
        for(int i=1;i<n;i++){
            if(freq[i]>(long)0){
                if(i>idx) idx+=freq[i];
                else idx++;
            }
        }

        return idx-1;


    }
}
this is what i thought bki freq leke sort hojaegaa and then m apnaa check krta rhu by idx butt memory limit error
lets tryy mik approach
bhaii simple si btt h terko 10^5 derkhaa h so u can sort my boiii simpleee

class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);

        int el=1;
        int maxEl=1;
        int n=arr.length;

        for(int i=1;i<n;i++){
            if(Math.abs(arr[i]-el)>1){
                maxEl=el+1;
                el=maxEl;
            }else{
                el=arr[i];
                maxEl=el;
            }
        }
        return maxEl;
        
    }
}

ye thi meri approach after sorting

public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);

        int n = arr.length;
        int maxEl = 1;

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                arr[i] = 1;
            } else if (arr[i] - arr[i - 1] > 1) {
                arr[i] = arr[i - 1] + 1;
            }

            maxEl = Math.max(maxEl, arr[i]);
        }

        return maxEl;
    } nd this was mik bhaiyas approach mza agyaa woww
 */

/* lc 3014 and 3016: min number of pushes to type word 1 and 2

brute approach 1 part:
class Solution {
    public int minimumPushes(String word) {
        int n=word.length();
        int ans=0;
        int pressed=1;
        while(n>0){
            n=n-8;
            if(n>=0){
                ans+=(8*pressed);
            }else{
                n=n+8;
                ans+=(n*pressed);
                n=0;
            }

            pressed++;
        }
        return ans;
    }
}

i solved using this....

mik bhaiii: kchni first part me normal recurring to tha ni kch...unique the heina...to hmnee map me daldia 2,3,4,5,6,7,8,9 ---> in sbmeee characters dalta rha iterate krke and jse hi 9 se bda hota value to dobara 2 pe le jaataa hu.....
ek ek krke 2 to 9 apna count store krloeee...and usi time on the fly res+=map[asssign_key] and cehck daldo if k>9 to key=2 simpleee
iski tc: 0(n)

more optimised/ ye duplicate me b chl jagea....
freq wise sort krloo and then map kroww that would be our approach

class Solution {
    public int minimumPushes(String word) {
        int arr[]=new int [26];
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            arr[ch-'a']++;
        }

        Arrays.sort(arr);
        int ans=0;
        int pushes=0;
        int count=0;
        for(int i=25;i>=0;i--){
            if(arr[i]==0) break;
            if(count%8==0) pushes++;
            ans+=pushes*arr[i];
            count++;
            
            
        }
        return ans;
    }
}

can also be done without count

class Solution {
    public int minimumPushes(String word) {
        int arr[]=new int [26];
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            arr[ch-'a']++;
        }

        Arrays.sort(arr);
        int ans=0;
        int pushes=0;
        // int count=0;
        for(int i=25;i>=0;i--){
            if(arr[i]==0) break;
            pushes=(25-i)/8+1;
            ans+=pushes*arr[i];
            // count++;
            
            
        }
        return ans;
    }
}
 */

/* lc 1326: min taps to open garden


bhai mne simple si btt kriii ranges thi ho bounds me left and right nikaal liaa and then left k se kitna max jaa skta hu vo nikaal liaa main bs yehi thaa
ab bss ye niklaa to jump game 2 ki trhh krlooo hojaegaaa huihuihui

main pattern iss just see ek point se kitna maxx jaa skte hooo ap....
class Solution {
    public int minTaps(int n, int[] ranges) {
        int arr[]=new int[n+1];
        for(int i=0;i<=n;i++){ 
            int left=Math.max(0,i-ranges[i]);
            int right=Math.min(n,i+ranges[i]);
            arr[left]=Math.max(arr[left],right);
        }
        
        int taps=0;
        int start=0;
        int end=0;
        int farthest=0;

        while(end<n){
            if(start>end) return -1;
            for(int i=start;i<=end;i++){
                farthest=Math.max(farthest,arr[i]);
                if(farthest>=n) return taps+1;
            }

            taps++;
            start=end+1;
            end=farthest;

        }

        return taps;



    }
}


mik bhaiya approach

class Solution {
public:
    int minTaps(int n, vector<int>& ranges) {
        vector<int> startEnd(n+1, 0);
        
        for(int i = 0; i<ranges.size(); i++) {
            
            int start = max(0, i - ranges[i]);
            int end   = min(n, i + ranges[i]);
            
            startEnd[start] = max(startEnd[start], end);
            
        }
        
        int taps     = 0;
        int currEnd  = 0;
        int maxEnd   = 0;
        
        for(int i = 0; i<n+1; i++) {
            
            if(i > maxEnd)
                return -1;
            
            if(i > currEnd) {
                taps++;
                currEnd = maxEnd;
            }
            
            maxEnd = max(maxEnd, startEnd[i]);
            
        }
        
        return taps;    
    }
};
 */

/* lc 1927: sum game

ek cheez to pakki no matter what if ? odd huee tb to alice hmesha jeetegii kyuki zaahir si btt h alice ko jeetne k liee unequal krna h summ
to bss vo uss number ki jagah kch orr daldegii and things will be sortedd heinaa

if ? even hote?
alice jo daalta rhegaa vahi bob daaldegaa other half me taki eql bnta rhee thats the best bob can do 

one more eg: ?2/5? alice ki baari dimaag lgaegii, ki sum ko jitna max krrskte ho kroo to vo second part me 9 krdegii....bob did the same still bob haarjaegaa 
alice tried to make sum as greater as possible / smaller as possible chote ko or chota ni krrskteee to bdhane ki terms medkhoo
haa yee h agar sum both part me eql rhaa to alice kitna krlee bob b utna phochskta h heinaa


now ? on same side:
?329/5??? so what u can do u can cancel both sides  jis side ? bche huee h vahaaa ka known sum chota hi honaa chahieee
iff ? jis side h udhrrr hi phlee sum zyada h tb to alice hi jeetegiii

known sum chota hi hona chahiee hence

so lets assume:
1645/6???

alicee yee chahegiii ki sum bdaa hota rhee....
bob ek limit st kregaa kiii limit se uprr sum naa hojaee

if alice lega 5 to bob lega k-5 something like that
alice hmesha extreme legi yaa 0 yaa 9....so k=9 hi honaa chahieeee

9 k value lenee se negaitve ni aegii valueeee
means if 4 blankk at one side to 18 hojaegaa.....per question mark value= 4.5


means bob ko jeentne k liee 2*rightknownsum + 9*qnmarkright sidee ........== left ones same eqn


so overall leftknownsum, rightknownsum ,leftq, right q, total if odd to alice...and then eqn se check krloo bs thats itt

class Solution {
    public boolean sumGame(String num) {
        int n=num.length();
        int lq=0;
        int rq=0;
        int ls=0;
        int rs=0;

        for(int i=0;i<n;i++){
            if(i<n/2 && num.charAt(i)=='?') lq++;
            else if(i>=n/2 && num.charAt(i)=='?') rq++;
            else{
                if(i<n/2){
                    ls+=num.charAt(i)-'0';
                }else{
                    rs+=num.charAt(i)-'0';
                }
            }
        }

        if((lq+rq)%2!=0) return true;

        if(2*ls+9*(lq)==2*rs+9*(rq)){
            return false;
        }

        return true;

    }
}

good qosan
 */



/* lc 2333: minimum sum of sq difference

bhaiii main cheez observe krii yee dkhaa ki tjhe kaam to bss difference see lena dena h hena....diff kam hona chahiee hence ek diff array lelee and then k1,k2
kyaa tjhe need h? zaahir si btt h tjhee bss k1 and k2 seee difference hi kam krna h so do k1+k2, extra track rkhne ki zrurt ni eventually difference utna hi gir jaegaa chahee bdhaoo yaa ghtaao simpleee

ab btt aati h k ko distribute ksee kre: hence take elements and apnaa heap me max heap se largest ko process and push tb tk jb tk k khtm naa hojaee hence this will be eaxxx and optimal
jb zero hojaeee tooo numberss saree tooo rukjana, negative mtt jaane denaa

code for this : will give (tle)

class Solution {

    public long sq(long n){
        return n*n;
    }
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->b-a);
        int n=nums1.length;

        for(int i=0;i<n;i++){
            pq.add(Math.abs(nums1[i]-nums2[i]));
        }

        long k=k1+k2;
        long ans=0;

        while(k>0 && pq.peek()!=0){
            int a=pq.poll();
            a=a-1;
            k--;
            pq.add(a);
        }

        for(Integer a:pq){
            ans+=sq(a);
        }

        return ans;


    }
}

will result in tle: while loop k=10^9 jaraa h and thenn tle degaa

optimal appraoch
means hmee bhaii maxheap seee kch orr solution dhundnaa h then we came across one thing ki max heap chahiee kyuu kyuki if we do 7,7,7,6,5, etcc orr ek 7 ko 6 bnaree h
to baaki 7 bch jaegee henaa.....meanss kchh yee dkhnaa h kitne h total 7 so num and count check krnaa so we could have map
and max chahiee to treemap but logn jaegaa hence we used vector....

count sort se freqq bnaii and then normal apnaa basic logic ki jo min h k and num me see vo countOps bnjaeegee and sort hojaegaa work

code: 

class Solution {

    public long sq(long n){
        return n*n;
    }

    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int arr[]=new int[100001];
        int n=nums1.length;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            int diff=Math.abs(nums1[i]-nums2[i]);
            arr[diff]++;
            max=Math.max(max,diff);
        }

        long k=k1+k2;
        long ans=0;

        for(int i=max;i>0;i--){
            int ops=Math.min((int)k,arr[i]);
            arr[i]-=ops;
            arr[i-1]+=ops;
            k-=ops;

            if(k<=0) break;
            
        }

        for(int i=0;i<=max;i++){
            ans+=sq(i)*arr[i];
        }

        return ans;

    }
}

sc:0(n) and tc:0(n+maxDiff)

 */
