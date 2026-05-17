package dsaNotes.Greedy;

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
