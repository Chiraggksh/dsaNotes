package dsaNotes.SlidingndTwoptr;

/* sliding window maximum approach -- leetcode 239
bhai k elements me sliding window aegi my workk is to return max of them ki max nikal nikalkee aara ho in each window

so i thought of having this in priority queue ki hrr window ko pq me dalte jao and jse hi left++ hoe to remove krdo and right++ hoke us element ko add krdo and then we can have like arr me pq.peek() store kiee jare ho
good approach it is but the thing is isme time limit exceed hogyiii
why? kyuki pq me peek 0(1) me ajaegaa and also add option bhi 0(k) tc lega but here remove option bhtt dikkt krdegaa bhaiii --> sbse phle vo search krege and then search krne kee baad vo delete krke heap maintain krega hence 0(n+logk)
ab hr window me add bhi hora h pq me and remove b hora h so overall we can say 0(n*k) worst case toh isme to aegi hi tc exceed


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
bhaii ab ek btt btaa merko chahiee uss window me maximum element right? ab ek btt btaa if im thinking ki window me maxx hoee to kyu na m deque use krlu jisse max element se phle sare element mere httrheee h 
isse ye hoga ki element hmesha max rhegaa orr chal ek btt bta for eg: 1,3,2,5 h array tohh 1,3,2 me max 3 h toh 1 htadoo kyuki ab naa to is window me kaam aega, naa agli me, naa kisimee
soo ye approach is much good -- apna bhaii max se phle sare delete krdo and queue ka 0 element btadenaa simple as that




 */
