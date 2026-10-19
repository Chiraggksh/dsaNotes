
import java.util.*;

/* lc 3740 and 3741
nice tuple with min distance nikaalni h

normal observation bhaii dhyaan rkhh jb kbhi bhi question me equation aati h naa jse isme abs(i-j)+abs(j-k)....aisa kchh toh tryy to simplify it isse hmari cheeze bht sort hone lgjatii h
jse abs(i-j)....sb khulne ke baad bnjaegaa if i<j<k ---> (j-i)+(k-j)+(k-i) ---> 2(k-i) eventually toh mjhee bss ye chahieee

hence iski brute approach? n^3 hogi with this optimal checks if i want 

class Solution {
    public int minimumDistance(int[] nums) {
        int minValue=Integer.MAX_VALUE; //0 ni lena max value leni h 
        int n=nums.length;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]!=nums[j]){continue;} //k loop traverse kyu hi krna when we know ki j equal ni h toh ni aegaaa
                for(int k=j+1;k<n;k++){
                    if(nums[i]==nums[k]){ //most optimal check
                        minValue=Math.min(minValue,2*(k-i)); //this simplified formula
                        break; //break islie kyuki ab k ki value bdhegii and result increase hi hoga so dont increase k 
                    }
                }
            }
        }

        return minValue==Integer.MAX_VALUE? -1: minValue;
    }
}

optimal: bhaii dekhhh good approach itt is simple si btt hme ab n^3 ya n^2 me ni chahie thoda optimal chahiee
toh hum aisa kregee ek ek krke traverse krege and uske number vo jb jb aara h list me add krte jaegee .....uske indexes jse hi vo 3 ya usse bda hojata h toh bss max value update krtee rhegee thats it
isse 0(n) me ajaegaa apna solution same approach and hme ye pta h i,j,k agar m lera hu mne value nikaaldi toh k bdhane ki need ni h or agar k bdhega toh i and j bhi ek aage bdhna chahiee
this will be easily implemented in code usko bhi check krio hojaegaaaa

tc:0(n) and sc:0(n)
 */

class MinimumDistance {
    public int minimumDistance(int[] nums) {
        int n = nums.length;

        Map<Integer, List<Integer>> mp = new HashMap<>();
        int result = n;

        for (int k = 0; k < n; k++) {
            mp.putIfAbsent(nums[k], new ArrayList<>());
            mp.get(nums[k]).add(k);

            if (mp.get(nums[k]).size() >= 3) {
                List<Integer> list = mp.get(nums[k]);
                int siz = list.size();
                int i = list.get(siz - 3);
                result = Math.min(result, k - i);
            }
        }

        return result >= n ? -1 : 2 * result; //br brr 2 se multiply na krow simple end me krdenaa jb need ho
    }
}

//Triangle rule - normal basic maths : lc 3899
class InternalAngles {
    public double[] internalAngles(int[] sides) {
        int a = sides[0];
        int b = sides[1];
        int c = sides[2];

        // Triangle validity check if the sum of 2 sides is greater than the third one
        if (a + b > c && b + c > a && c + a > b) {

            // Law of Cosines ye tb use hotaa h jbb sides teeno di hui ho and we have to find the angle
            double angleA = Math.acos((b*b + c*c - a*a) / (2.0 * b * c)) * (180 / Math.PI);
            double angleB = Math.acos((a*a + c*c - b*b) / (2.0 * a * c)) * (180 / Math.PI);
            double angleC = Math.acos((a*a + b*b - c*c) / (2.0 * a * b)) * (180 / Math.PI);

            double[] result = new double[]{angleA, angleB, angleC};

            Arrays.sort(result);
            return result;
        }

        return new double[0];
    }
}

/* lc 3900 -- longest balanced substring after one swap
isme sliding window wont be tidious hence we find this approach of storing in hashmap
one thing is clear as of noww : ki balanced string chahiee toh 0 and 1 equal hone chahiee hence 0 ko -1 and 1 ko 1 treat kroww and in prefix sum check for prefix sum equal map me h ya ni to check (balanced string)
ya fir prefix sum + 2 exist krta h yaa ni yaa fir prefixsum -2 exist krta h yaa niii to checkk ki maximum one swappp possible h yaa ni aisa kchh

so this thing clearr hum hashmap se check krr skte h ye toh but the thingg iss ye kse dkhege ki swap possible bhi h yaa ni : dekh sbse phlee jitni brr vo element aara h sbkee store kralee thekee ab yee btaa jo tera ultimate solution h usme teri length kitni honi chahieee
for eg agar ek substring me count1 zyadaa h .......toh m yee dkhugaa naa ki us substring ki length/2 should always be less than or equal to number of 0s total kyuki agar zyada huiii means yee h ki sare 0 andrr h and then 1s extra tb toh swap ni krr paege hum hence wont be calculated in the solution
smjhaa?

eg ke taur p agar length ari h 10 and mere pure ans me count0 5 h toh m yee kehskta hu 10 length me 4 0 honge and 6 1s honge kyuki 1 extra aare h na sorted and jse hi hmaraa length bda hojata h means 2 1s hi extra honge eg 12 hojati length toh dikkt hojati means 7 ones h and 5 zeroes h
sare zeroes usmee aachuke h hence no chance of swapping islie voo use me nii aegaaa


 */
class LongestBalanced {
    public int longestBalanced(String s) {
        int n=s.length();
        int prefixSum=0;
        int maxLen=0;
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        map.putIfAbsent(0,new ArrayList<>());
        map.get(0).add(-1);

        int count0=0;
        int count1=0;


        for(int i=0;i<n;i++){
            if(s.charAt(i)=='0'){
                count0++;
            }else{
                count1++;
            }
        }

        for(int i=0;i<n;i++){
            prefixSum+=s.charAt(i)=='0'? -1 : 1;

            if(map.containsKey(prefixSum)){
                maxLen=Math.max(maxLen, i-map.get(prefixSum).get(0));
            }

            if(map.containsKey(prefixSum-2)){
                for(Integer j:map.get(prefixSum-2)){
                    int len=i-j;
                    if(len%2==0 && len/2<=count0){
                        maxLen=Math.max(maxLen, i-j);
                        break;

                    }
                }
            }

            if(map.containsKey(prefixSum+2)){
                for(Integer j:map.get(prefixSum+2)){
                    int len=i-j;
                    if(len%2==0 && len/2<=count1){
                        maxLen=Math.max(maxLen, i-j);
                        break;

                    }
                }
            }



            map.putIfAbsent(prefixSum,new ArrayList<>());
            map.get(prefixSum).add(i);
        }

        return maxLen;
    }
}

/* leetcode 1855 : max distance between pair of values btani h

class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;

        int i=0;
        int j=0;

        int result=0;

        while(i<n && j<m){
            if(nums1[i]<=nums2[j]){
                result=Math.max(result, j-i);
                 j++;
            }else{
                i++;
            }
           

        }

        return result;
        
    }
}
 */

/* leetcode 3903+ 3904-- smallest stable index 
You are given an integer array nums of length n and an integer k.

For each index i, define its instability score as max(nums[0..i]) - min(nums[i..n - 1]).

In other words:

max(nums[0..i]) is the largest value among the elements from index 0 to index i.
min(nums[i..n - 1]) is the smallest value among the elements from index i to index n - 1.
An index i is called stable if its instability score is less than or equal to k.

Return the smallest stable index. If no such index exists, return -1.

 
iskaa ya to n^2 me solution nikl sktaa h bhaiiii 

class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        

        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=0;j<=i;j++){
                max=Math.max(max,nums[j]);

            }

            for(int j=i;j<n;j++){
                min=Math.min(min,nums[j]);
            }

            if(max-min<=k){
                return i;
            }
        }

        return -1;
        
    }
}
    yeee iska optimal solution would bee -- to use prefix and suffix array concept isse sum and max dono niklskta h bhaiiji


class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;

        int suffix[]=new int[n];
        suffix[n-1]=nums[n-1];

        for(int i=n-2;i>=0;i--){
            suffix[i]=Math.min(nums[i],suffix[i+1]);
        }

        if(nums[0]-suffix[0]<=k){return 0;}
        for(int i=1;i<n;i++){
            nums[i]=Math.max(nums[i],nums[i-1]);
            if(nums[i]-suffix[i]<=k){
                return i;
            }
            

        }

        return -1;
    }
}

0(2n) tc lgegi with sc: 0(n)
 */

/* lc 1722 : minimise hamming distance after swap operations

isme ek cheez dkhlii ki 0,4 and 4,2 operations h allowed toh m 0,2,4 in teeno ko freely kahi bhi move krrskta hu directly or indirectly 
 */

/* lc 2615 : sum of distances

hmee jb jb number same ara h array me uska distance store krke dena h so how can we
isme brute force to dkhh chlegaa niii -> hrr i me mjhee j check krna h and count++ krna h

i thought of this optimal approach but isme bhi TLE agya
class Solution {
    public long[] distance(int[] nums) {
        int n=nums.length;
        HashMap<Integer, List<Integer>> map=new HashMap<>();

        for(int i=0;i<n;i++){
            map.putIfAbsent(nums[i],new ArrayList<>());
            map.get(nums[i]).add(i);
        }

        long ans[]=new long[n];

        for(int i=0;i<n;i++){
            long count=0;
            for(Integer a: map.get(nums[i])){
                count+=Math.abs(a-i);
            }

            ans[i]=count;
        }

        return ans;
    }
}

optimal approach : suppose 1 aara h teraa 1,2,1,1,1,1,2,1   -- is vale logic see mjhe puri list ko traverse krne ki need ni bhaii simple constant time me ajaegaa jwaaab
ab tu derive kregaaa eg at idices 3 --> i-0+ i-2 + 4-i + 5-i + 7 - i ---> ye derive hone ke baad bnjaegaa 2i - (sum of left) + (sum of right) - (3i)

so i just need in both lhs and rhs --> freq of that element in lhs + sum of indices on lhs
                                       freq of that element in rhs + sum of indices on rhs

ye bhi complex na krna bhaii ki tuuu brr br check krra ki what is the left freq and right me change krra
simple array me phle left vala kaam krlee and then right se traverse krkee right ka kaam krlioo no?


                    
 */

class SumOfDistances {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] arr = new long[n];

        Map<Integer, Long> indexSum = new HashMap<>();
        Map<Integer, Long> indexCount = new HashMap<>();

        // Left to Right
        for (int i = 0; i < n; i++) {
            long freq = indexCount.getOrDefault(nums[i], 0L);
            long sum  = indexSum.getOrDefault(nums[i], 0L);

            arr[i] += freq * i - sum;

            indexCount.put(nums[i], freq + 1);
            indexSum.put(nums[i], sum + i);
        }

        indexSum.clear();
        indexCount.clear();

        // Right to Left
        for (int i = n - 1; i >= 0; i--) {
            long freq = indexCount.getOrDefault(nums[i], 0L);
            long sum  = indexSum.getOrDefault(nums[i], 0L);

            arr[i] += sum - freq * i;

            indexCount.put(nums[i], freq + 1);
            indexSum.put(nums[i], sum + i);
        }

        return arr;
    }
}

/* find the town judge: lc 997 

aisa number that is trusted by all but not all trust him 
m schrha tha ki ek trustperson array bnaleta hu and nd hrr ek element ke index prr number daldu, yaa array daldu but itna complex kyuu krna h bhaiii

simple si baat outdegree and indegree array bnalo: ans ki outdegree 0 honi chahie and indegree n-1 thats itt no?
beautiful approach

or this can be done with graphs as welll


class Solution {
    public int findJudge(int n, int[][] trust) {
        int inDegree[]=new int[n+1];
        int outDegree[]=new int[n+1];

        for(int i=0;i<trust.length;i++){
            outDegree[trust[i][0]]++;
            inDegree[trust[i][1]]++;
        }
        for(int i=1;i<=n;i++){

            if(outDegree[i]==0 && inDegree[i]==n-1){
                return i;
            }
        }

        return -1;

    }
}

good approach iski ki 2 array ki jagah count array rkhlowww
kii dkhh if trust i-> j toh i ki value naa -- krdee ki vo toh anss hogaa hi ni orr j ans me shamil hoskta h toh 

class Solution {
    public int findJudge(int n, int[][] trust) {
        int count[]=new int[n+1];
        

        for(int i=0;i<trust.length;i++){
            count[trust[i][0]]--;
            count[trust[i][1]]++;
        }
        for(int i=1;i<=n;i++){

            if(count[i]==n-1){
                return i;
            }
        }

        return -1;

    }
}
 */

/* lc 976 : largest perimeter triangle

problem : m mkc 3 sum approach lgane lggya but vse ni hogaa bhaii yee hashmap ke tarike se krugaa toh bhi tc: 0(n^3) tk jaegiii

toh better lets try sorting them out and last topmost element hi dhundooo kyuki mjhee max perimeter chahie jeewan me

class Solution {

    public boolean validArea(int a,int b, int c){
        if(a+b<=c || a+c<= b || b+c<=a){
            return false;
        }
        return true;
    }
    public int largestPerimeter(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int maxPer=0;

        for(int i=n-1;i>=2;i--){
            int j=i-1;
            int k=j-1;

            if(validArea(nums[i],nums[j],nums[k])){
                maxPer=Math.max(maxPer, nums[i]+nums[j]+nums[k]);
            }
        }
        return maxPer;
    }
} this was my solution

but mjhe validArea check krne ki zrurt ni h bhaii simple si baatt: 
sorted fashion me h hi

class Solution {
    public int largestPerimeter(int[] nums) {
        int n = nums.length;
        
        Arrays.sort(nums); // Sort the array
        
        for (int i = n - 3; i >= 0; i--) {
            // nums[i] < nums[i+1] < nums[i+2]
            if (nums[i] + nums[i + 1] > nums[i + 2]) { // a + b > c
                return nums[i] + nums[i + 1] + nums[i + 2];
            }
        }
        
        return 0;
    }
} this will work tooo
 */

/* lc rotate function : 396
brute approach : brr br rotate function krke rotate krega and sum nikaalke dedegaaa iterate krkee

hence: 0(n^2) hojaegaa

bhaii optimal: jb bhi ese function diaa huaa ho then try to solvee itt, try to find derivation for it
hmne check kiaa ki f(0) ki value nikaali observation se dkha ki f(1)= f(0)-9 with first test case

deyumm bhaii good approachh assume arr: [4,3,2,6]

relation is f(k)=a0*0+ a1*1+ a2*2 + a3*3 .....a(n-2)*(n-2)+ a(n-1)*(n-1)
            f(k+1) = a0*1 + a1*2+ a2*3 +...........a(n-2)*n-1 + a(n-1)*0 ----> if f(k+1)-f(k) nikaalu tohh : sum of elements n*(a(n-1)) + a(n-1) so technically sum of all numbers - n*a(n-1)

            therefore f(k) pta h toh f(k+1)= f(k)+sum-n*a(n-1)
            f(k+2) = a0*2 + a1* 3 + .............a(n-2)*0 + a(n-1)*1

class Solution {
    public int maxRotateFunction(int[] nums) {
        int sum=0;
        int n=nums.length;
        int prevSum=0;

        for(int i=0;i<n;i++){
            sum+=nums[i];
            prevSum+=i*nums[i];
        }

        int maxSum=prevSum;
        int k=n-1;

        for(int i=0;i<n;i++){
            int calculatedSum=prevSum+sum - n*(nums[k--]); //instead of k i could have used n-i-1;
            maxSum=Math.max(maxSum,calculatedSum);
            prevSum= calculatedSum;
        }

        return maxSum;

    }
}
 */


/* lc : 1914 - cyclically rotating grid

dikhne me mushkil h bhaii bss actually me ni simplee grid wise layer wise traverse krkee apnaa array me dalde and then usko rotate krke dobara usme dalde
yehi beshht approach

 */

class Rotatinggrid {

    public void reverse(int arr[],int start, int end){
        while(start<=end){ 
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++; 
            end--;
        }
    }

    public void rotateLeft(int arr[],int k){
        int n=arr.length;
        k=k%n;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);
    }

    public int[][] rotateGrid(int[][] grid, int k) {
       int n=grid.length;
       int m=grid[0].length;

       int layers=Math.min(n,m)/2;

       for(int i=0;i<layers;i++){
        int top=i;
        int bottom=n-1-i;
        int left=i;
        int right=m-1-i;
    
        int temp[]=new int[2*((right-left+1)+(bottom-top+1))-4];
        int idx=0;

        for(int j=left;j<=right;j++){
            temp[idx++]=grid[top][j];
        }
        for(int j=top+1;j<=bottom;j++){
            temp[idx++]=grid[j][right];
        }
        for(int j=right-1;j>=left;j--){
            temp[idx++]=grid[bottom][j];
        }
        for(int j=bottom-1;j>top;j--){
            temp[idx++]=grid[j][left];
        }

        rotateLeft(temp,k);
        idx=0;

        for(int j=left;j<=right;j++){
            grid[top][j]=temp[idx++];
        }
        for(int j=top+1;j<=bottom;j++){
            grid[j][right]=temp[idx++];
        }
        for(int j=right-1;j>=left;j--){
            grid[bottom][j]=temp[idx++];
        }
        for(int j=bottom-1;j>top;j--){
            grid[j][left]=temp[idx++];
        }
       } 

       return grid;
    }
}

/* lc-1674 min moves to make array complementary

brute approach dkhh kyaa kehri h : naa toh hum dp use krrsktee naa hi koi orr to normal soch mjhe sum dkhna h toh min sum ki valuee hoskti h 1+1=2 yaa limit+limit=2*limit right?
toh m iss interval me sare sum se check krugaa ki kismee merii moves minimum h

so kher isme vse to tle aegaa but brute force smjh for sum=2 to 2*limit -> check for i=0 to n/2 -> no of movess and then get the min of all

HOW TO FIND NUMBER OF MOVES?
bhaii listenn bht genwin btt btaraa hu ek cheez to pakki h for any pair moves can be either 0, or 1, or 2 right?

0 tb hogi jb sum==a+b
1 tb hogii jb sum is in range of [min(a,b)+1] to [max[a,b]+limit] aisa kyu? kyuki dkh bhaii agar m sum cal krra hu yehi range hogi jismee m 1 krrr skta hu baaki 2 hogaa
bss ek exception hogaa ki jb sum==a+b ajae tbhi moves 0 hongee thats itt mere bhaii

so brute value approach me if(a+b==sum) continue and baaki if(sum>=minValue and sum<=maxValue) tb moves 1 else moves 2 lgegiii

now lets see how to improve this approach?
ab tkk dkhh m yahi krra tha for every pair range rkhii minvalue and maxvalue orr m check krra tha and add krra tha
but ek brr bta now if i knw the range ki is range se iss range tk value 1 hi aegi ya 2 hi aegii ya aisa kchh toh 

if given range me fixed value add ya subtract krrna h toh difference array technique....
it is used jb range me updates krna ho so rather than ek ek krkee check krre ho we mark just left and right+1 and then end me cum sum nikaalte h 

so hme sum ki value story krni h in dat me toh array of size 2*limit+2 taki out of bounds na aae ....phle hi sbme 2 rkhlo taki changes naa krne pdee....

 */

class Minmoves {
    public int minMoves(int[] nums, int limit) {
        int n=nums.length;

        int diff[]=new int[2*limit+2];

        for(int i=0;i<n/2;i++){
            int a=nums[i];
            int b=nums[n-1-i];

            int minValue=Math.min(a,b)+1;
            int maxValue=Math.max(a,b)+limit;

            diff[2]+=2;
            diff[2*limit+1]-=2;

            diff[minValue]+=-1;
            diff[maxValue+1]-=-1;

            diff[a+b]+=-1;
            diff[a+b+1]-=-1;


        }

        int minMoves=Integer.MAX_VALUE;

        for(int i=2;i<=2*limit;i++){
            diff[i]=diff[i-1]+diff[i];
            minMoves=Math.min(minMoves,diff[i]);
        }

        return minMoves;
    }
}

/* check if array is good lc 2784

first approach toh bhaii yehi ki max nikaal lee and then check if max+1 ni h length to false...and freq array me dalta rehh and condition lgadee
tc: 0(2n) sc:0(n)

class Solution {
    public boolean isGood(int[] nums) {
        int maxEl = Arrays.stream(nums).max().getAsInt();

        if (nums.length != maxEl + 1)
            return false;

        int[] count = new int[maxEl + 1];

        for (int i = 0; i < nums.length; i++) {
            count[nums[i]]++;

            if (nums[i] != maxEl && count[nums[i]] > 1)
                return false;
            else if (nums[i] == maxEl && count[nums[i]] > 2)
                return false;
        }

        return true;
    }
}

orrr to remove sc:0(1) and tc:0(nlogn) sort krlee and then keep on checking indices and element
class Solution {
    public boolean isGood(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        for (int i = 0; i <= n - 2; i++) {
            if (nums[i] != i + 1)
                return false;
        }

        return nums[n - 1] == n - 1;
    }
}

now best approach
single pass 0(n) and space complexity 0(1) how will youu?

whenever number 1 to n likhaa ho u can usee number as indices right? count ki zrurt ni chahiee
bhaiii normal soch and think: -> 

class Solution {
    public boolean isGood(int[] nums) {
        int n=nums.length;
        int maxEl=n-1;
        int maxElCount=0;

        for(int i=0;i<n;i++){
            int a=Math.abs(nums[i]);

            if(a==maxEl) maxElCount++;
            else if(a>maxEl) return false;

            if(nums[a]<0){
                if(a!=maxEl){
                    return false;
                }else if(maxElCount>2){
                    return false;
                }
            }else{
                nums[a]*=-1;
            }        
        }

        return true;
    }
} 
 */

/* lc 2540 - min common value easy onee

3 approaches hoskti h: n^2 ka ek ek element leke linear search yaa fir orr best set me daldo nums2 ke elements now tc:0(n+m) but sc 0(n)
2nd approach ye hoskti h : now as it is sorted to equal elements b hosktii h toh linear search bhi kyuu kru seedha binary search maardo : 0(n*logm) and sc:0(1) yee bhi krrskte demnn
3rd approach vahi apna 2 ptr appraoch : 0(min n,m) and sc: 0(1)

class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        int i=0;
        int j=0;

        while(i<n && j<m){
            if(nums1[i]==nums2[j]){
                return nums1[i];
            }
            if(nums1[i]<nums2[j]) i++;
            else j++;
        }

        return -1;
        
    }
}
 */

/* find prefix common array of 2 array:lc 2657

brute force dkho: i index tkk hrr ekkk element piche vale check kregaa tuu
                  for every idx hum dono range me dkhtee h

this is its code:
class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;

        int[] result = new int[n];

        for(int i = 0; i < n; i++) {
            int count = 0;

            for(int x = 0; x <= i; x++) {
                for(int y = 0; y <= i; y++) {
                    if(B[y] == A[x]) {
                        count++;
                        break;
                    }
                }
            }

            result[i] = count;
        }

        return result;

    }
} tc:0(n^3) and sc:0(1)

3rd loop me sare elements dkhre h usse behtrr usko store krloo set me yaa


now better approach 0(n^2) and sc:0(2n) aroundd either m ek array me bhi krrskta hu yaa fir 2 array use krlowww
arr1 present and arr2 present and then checkk loop lgadoo 1 to n

class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;

        int[] result = new int[n];

        boolean[] isPresentA = new boolean[n+1];
        boolean[] isPresentB = new boolean[n+1];

        for(int i = 0; i < n; i++) {
            isPresentA[A[i]] = true;
            isPresentB[B[i]] = true;

            int count = 0;
            for(int num = 1; num <= n; num++) {
                if(isPresentA[num] == true && isPresentB[num] == true) {
                    count++;
                }
            }

            result[i] = count;
        }

        return result;
    }
}


now best approach with tc:0(n) and sc:0(n)

class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;

        int[] result = new int[n];

        HashMap<Integer, Integer> mp = new HashMap();

        int count = 0;

        for(int i = 0; i < n; i++) {
            mp.put(A[i], mp.getOrDefault(A[i], 0) + 1); //mp[A[i]]++ ;
            if(mp.get(A[i]) == 2) {
                count++;
            }
            
            mp.put(B[i], mp.getOrDefault(B[i], 0) + 1); //mp[B[i]]++ ;
            if(mp.get(B[i]) == 2) {
                count++;
            }

            result[i] = count;

        }

        return result;
    }
} ye bhi bdhiaa h bhaiii 

i also did same with difference
class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n=A.length;
        int ans[]=new int[n];

        ans[0]= A[0]==B[0]? 1:0;
        
        HashSet<Integer> set=new HashSet<>();
        set.add(A[0]);
        set.add(B[0]);

        for(int i=1;i<n;i++){
            if(A[i]==B[i]){
                ans[i]=ans[i-1]+1;
            }
            else{
                int count=0;
                if(set.contains(A[i])) count++;
                if(set.contains(B[i])) count++;
                ans[i]=ans[i-1] + count;
            }
            set.add(A[i]);
            set.add(B[i]);
        }

        return ans;


        
    }
}
 */

/* earliest finish time for land and water ride 1 and 2

phle toh brute approach dkhooo bhaii

class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n=landStartTime.length;
        int m=waterStartTime.length;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int ans1=landStartTime[i]+landDuration[i];
                ans1=Math.max(ans1,waterStartTime[j])+ waterDuration[j];

                int ans2=waterStartTime[j]+waterDuration[j];
                ans2=Math.max(ans2,landStartTime[i])+landDuration[i];

                min=Math.min(min,Math.min(ans1,ans2));
            }
        }

        return min;
    }
} this is our brute force approach

now greedy me bhaiii bdhia sa logic btata huu best level ka simple si baat normal insaan ki trhh dkh bhaii tu yahi dkhegaa naa ki landride me kitna jldi hoparaa h vahi completion time vala logic and then tu check kregaa
apnaa water ride me landride agar phle lera hu toh water ride me max itna lgraa h and vice versaa
phle water ride me bethke and then uske hisaab se landridee check kregaa and jisme bhi gives min will be your ans
this was the intuition basically


class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n=landStartTime.length;
        int m=waterStartTime.length;

        int landThenWater=Integer.MAX_VALUE;
        int waterThenLand=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            landThenWater=Math.min(landThenWater,landStartTime[i]+landDuration[i]);
        }
        int minLW=Integer.MAX_VALUE;
        for(int j=0;j<m;j++){
            int a=Math.max(landThenWater,waterStartTime[j])+waterDuration[j];
            minLW=Math.min(minLW,a);
            waterThenLand=Math.min(waterThenLand,waterStartTime[j]+waterDuration[j]);
        }
        landThenWater=minLW;
        int minWL=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            int a=Math.max(waterThenLand,landStartTime[i])+landDuration[i];
            minWL=Math.min(minWL,a);
        }
        waterThenLand=minWL;

        return Math.min(landThenWater,waterThenLand);

    }
}
 */

/* find the duplicate number: lc 287

brute approach ye hogi ki : linear search and then if count>1 then that number
else sort krlow and if arr[i]==arr[i+1] means duplicate
orr can do by array frequency mapping ya sets se ....

one of the best optimal solution:
u can detect duplicates byy slow and fast pointer concept as well ;)

bhaii simple sii baat consider example:
1,3,4,2,2 every idx points to other idx right? koi to hogaa jo cycle krega jse idx 3 and 4 isse loop ajaegaa and hence things will be tough uske bdd 

and u can detect cycle by fast and slow pointer right

class Solution {
    public int findDuplicate(int[] nums) {
        int n=nums.length;
        int slow=nums[0];
        int fast=nums[0];

        do{
            slow=nums[slow];
            fast=nums[nums[fast]];
        }while(slow!=fast);

        fast=nums[0];

        while(fast!=slow){
            slow=nums[slow];
            fast=nums[fast];
        }
        return slow;
    }
}

yee bht hi genwin approach thi mann but thinkk whyy and how did we do this? dekh jb bhi koi question aae jisme range me tjhe numbers diee ho always think in this way okay?
ki nums[idx] aisa kch hoskta h kya....hmne bhi vse hi socha ki agar duplicate ni honge to alg alg number point krre hongee kbhi same idx ni aegaa.....but if duplicate honge toh same idx aegaa
we are waiting for that ....the moment yee equal hojaege means cycle exists then again we will do normal like tortoise nd hare method approach jo hme duplicate elemtn btadegiii good appraoch

more explanation: eg 1,3,4,2,2 h agar isko array ki tarah na dkhe and index pointers ki tarah dkhe to 3 also points to 2 and 4 also points to 2 heinaa so if ll ki trh imagine kre to 2-> 4 and 4-> 2 hence cycle si bnri h
and cycle why? ek cheez pkki h (only 1 duplicates, n+1 node h and values only 1 to n) so one thing clear if we consider that as linked list then cycle exists....now we did fast and slow meeting points
fast moves 2x and slow moves x so eventually ek jagah meet krjaegee but that point need to necessarily duplicate to aap again...start se start krkee meeting point nikaal dogeee

linked list me the first common node is duplicate value in cycle
so overall summary: mne phle indexes dkhe duplicate hore and range me h means ek number p 2 brr point krega means cycle and then i did finding starting point of that cycle
 */

/* unique paths: lc 62

okay bhaii next level question tho not that difficult but ek brr toh m bhi pglaa gya....arrays ka question dkkhkee thought in that direction only but it was not: normal si btt h yrrr na graphs kaa tha, na array ka
terpee 2 option h right? so what will u do

recursion code would be this: 

class Solution {

    public int func(int m,int n,int i,int j, int dp[][]){
        if(i>=m || j>=n) return 0;
        if(i==m-1 && j==n-1) return 1;


        return func(m,n,i,j+1,dp)+func(m,n,i+1,j,dp);
    }
    public int uniquePaths(int m, int n) {
       
        return func(m,n,0,0);
        
    }
}


bhaii mnee kiaa memoisation and dp array leli and stored its ans ki kya kya hoga so it resulted in this:
class Solution {

    public int func(int m,int n,int i,int j, int dp[][]){
        if(i>=m || j>=n) return 0;
        if(i==m-1 && j==n-1) return 1;
        if(dp[i][j]!=0) return dp[i][j];

        return dp[i][j]=func(m,n,i,j+1,dp)+func(m,n,i+1,j,dp);
    }
    public int uniquePaths(int m, int n) {
        int dp[][]=new int[m][n];
        return func(m,n,0,0,dp);
        
    }
}
demn good appraoch

now what if we wanted to use  tabulation so next 
 */

/* partition array acc to given pivot: lc 2161:

normal beginner friendly brute kya rhegi teen vector bnao less than , equal, greater than dalte jao and then iteratively u can make another next loop andd usse apna work simplee 
tc: 0(2n) and sc:0(n)

interviewer: can we avoid taking 3 vectors?
hann simple si baat h jo hum sochrhe thee ki count lelo less, greater and equal and index maintain krlowww i,j,k-> i=0 j=countless and k hoga teraa countless+counteql
and bss again iterate kroww and dalte jao but isme bhi same tc and sc lgegiii

but not best but other way of solving?
i=0 se krow and j end se and ek ek krke new result me dalte jaoo then jb tk j!=i pivot dalte jaooo 

class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n=nums.length;
        int res[]=new int[n];

        int i=0;
        int j=n-1;
        int k=0;
        int l=n-1;

        while(i<n && j>=0){
            if(nums[i]<pivot){
                res[k]=nums[i];
                k++;
            }
            if(nums[j]>pivot){
                res[l]=nums[j];
                l--;
            }
            i++;
            j--;

        }

        for(int m=k;m<=l;m++){
            res[m]=pivot;
        }
        return res;
    }
}
 */

/* trapping rainwater: lc 42

iska brute: ki array naa lee hum brr brr calculate krre ho ki find max at each point left traverse krow max leke ao and then right traverse kroww max lekee ao and then calculation lgaoo ye approach hoti
but hmne array leliaa jisse aram se hmee result miljaegaaa iski tc: 0(n^2) and sc:0(1) hogiii 

class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int leftMax[]=new int[n];
        int rightMax[]=new int[n];
        leftMax[0]=height[0];
        rightMax[n-1]=height[n-1];

        for(int i=1;i<n;i++){
            leftMax[i]=Math.max(height[i],leftMax[i-1]);
        }
        for(int i=n-2;i>=0;i--){
            rightMax[i]=Math.max(height[i],rightMax[i+1]);
        }
        int ans=0;
        for(int i=0;i<n;i++){
            ans+=Math.max(0,Math.min(leftMax[i],rightMax[i])-height[i]);
        }

        return ans;
        
    }
}

dekh yee to optimal h with tc: 0(3n) and sc:0(2n)
 */

/* number of zig zag arrays: lc 3699

bhaii sirf count se farqq h hmee heina....and bss range dkhni h l to r ke beech me array honi chahiee so rather l and r ko 1 to n bnado (n=l-r+1) tjhe to bss count chahiee heinaa
bss aisa pattern bnana h <><><><><><> aisaa kchhh--> xig zag jb b aae pattern dhyaan rkhnaa: increasing then decreasing ...increasing then decreasing ese toggle krke krkek

overall means 10,15 l r ho to 1,2,3,4,5,6 bnaa skta hu same hi cheezz as i dont want array phle main func me arr[0] me sari values ja skti h from l to r and usme dono cases increasing+decreasing
bhaii simple recursion jaegaa yee to based on increasing and decreasing, solve func(idx,prevEl,increasing(true/false))
aisa islie kyuki ek increasing gya, to dusra decreasing jaega and ese hi toggle kregaa hmara function and base case me if idx==n then return 1

we can memoise: changing para-> idx, prev, bool -> 3d vector [2001][2001][2] but my question is do i really need overlapping subintervals?: any edge case smjhgya bhaii shuru ke alg alg numbers ka permutation hoskta h and end me tere same idx, same prev el and same boolean condition aaskti h

//reason why we normalised from range 1 to n?:  as bottom up mee help hogyi direct

overall tc: N*M*2*M(as loop bhi chlaarhe h) so n*m^2 hori h tc
but isme bhi tle aegiii janaaab

lets try bottom up approach inspite of memoisation:
solve function mee b dp array lgadowww and then apna againn.....result me add krtee rhoww
but tle tb bhi aegii huihuihuihuih

as 0(n*m*m)


//basic recursion approach

class Solution {
    int m;
    int end;
    int MOD=(int) 1e9+7;

    public int zigZagArrays(int n, int l, int r) {
        m=r-l+1;
        end=n; //if n use krta to this.n
        long result=0;

        for(int i=1;i<=m;i++){
            result=(result+solve(1,i,1))%MOD;
            result=(result+solve(1,i,0))%MOD;
        }
        
        return (int) result;
    }

    public int solve(int idx, int prevEl, int inc){
        if(idx==end){
            return 1;
        }

        int result=0;

        if(inc==1){
            for(int i=prevEl+1;i<=m;i++){
                result=(result+solve(idx+1,i,0))%MOD;
            }
        }else{
            for(int i=1;i<prevEl;i++){
                result=(result+solve(idx+1,i,1))%MOD;
            }
        }

        return result;
    }
}

//memoised version:

class Solution {
    int m;
    int end;
    int dp[][][];
    int MOD=(int) 1e9+7;

    public int zigZagArrays(int n, int l, int r) {
        m=r-l+1;
        end=n; //if n use krta to this.n

        dp=new int[end+1][m+1][2];
        for(int [][] a: dp){
            for(int [] b: a){
                Arrays.fill(b,-1);
            }
        }
        long result=0;

        for(int i=1;i<=m;i++){
            result=(result+solve(1,i,1))%MOD;
            result=(result+solve(1,i,0))%MOD;
        }
        
        return (int) result;
    }

    public int solve(int idx, int prevEl, int inc){
        if(idx==end){
            return dp[end][prevEl][inc]=1;
        }

        if(dp[idx][prevEl][inc]!=-1){
            return dp[idx][prevEl][inc];
        }
        int result=0;

        if(inc==1){
            for(int i=prevEl+1;i<=m;i++){
                result=(result+solve(idx+1,i,0))%MOD;
            }
        }else{
            for(int i=1;i<prevEl;i++){
                result=(result+solve(idx+1,i,1))%MOD;
            }
        }

        return dp[idx][prevEl][inc]=result;
    }
}

//tabulation approach

class Solution {
    int m;
    int end;
    int dp[][][];
    int MOD=(int) 1e9+7;

    public int zigZagArrays(int n, int l, int r) {
        m=r-l+1;
        end=n; //if n use krta to this.n

        dp=new int[end+1][m+1][2];
        
        for(int i=1;i<=m;i++){
            dp[end][i][0]=1;
            dp[end][i][1]=1;
        }

        for(int i=end-1;i>=0;i--){
            for(int j=1;j<=m;j++){
                for(int k=1;k<j;k++){
                    dp[i][j][0]=(dp[i][j][0]+dp[i+1][k][1])%MOD;
                }
                for(int k=j+1;k<=m;k++){
                    dp[i][j][1]=(dp[i][j][1]+dp[i+1][k][0])%MOD;
                }
            }
        }

        long result=0;

        for(int i=1;i<=m;i++){
            result=(result+dp[1][i][0])%MOD;
            result=(result+dp[1][i][1])%MOD;
        }

        return (int) result;


    }
}

now enhanced version jisse ye problem actually solve hoegiii: bhaii simple si btt h tabulation approach me first loop to chlana hi pdegaa and apna 1 to m tk to jana hi pdegaa ab btt ati h ki mjhee abb 
third loop h jisme m subarray ka sum dkhrha hu why not just use cumulative sum array bhaii dont u think isse tc bht easyy hojaegii....apna kaam easy hojaegaaa

class Solution {
    int m;
    int end;
    long dp[][][];
    int MOD=(int) 1e9+7;

    public int zigZagArrays(int n, int l, int r) {
        m=r-l+1;
        end=n; //if n use krta to this.n

        dp=new long[end+1][m+1][2];
        
        for(int i=1;i<=m;i++){
            dp[end][i][0]=1;
            dp[end][i][1]=1;
        }

        for(int i=end-1;i>=0;i--){
            long curr0[]=new long[m+1];
            long curr1[]=new long[m+1];
            for(int j=1;j<=m;j++){
                curr0[j]=(curr0[j-1]+dp[i+1][j][0])%MOD;
                curr1[j]=(curr1[j-1]+dp[i+1][j][1])%MOD;
            }

            for(int j=1;j<=m;j++){
                dp[i][j][0]=curr1[j-1];
                dp[i][j][1]=(curr0[m]-curr0[j]+MOD)%MOD;
            }
        }

        long result=0;

        for(int i=1;i<=m;i++){
            result=(result+dp[1][i][0])%MOD;
            result=(result+dp[1][i][1])%MOD;
        }

        return (int) result;


    }
}
this will be its solut with tc 0(n*m)

 */

/* lc 3737 and 3739 : count subarrays with majority element 1 and 2

dkh seedhaa m brute forcee lgaaskta hu...either 0(n^3) yaa 0(n^2)

n^3 tc mee tle dedega k loop lgaataa and m apna and phle target ke count nikaal leta and if after k loop count> j-i+1 toh m apnaa ans me ++ krdeta but here it wont work that simply
so n^2 solution would be this but isme part 1 solve hojaega and apna part 2 ni hoga 

niche vala optimised h orr either in j loop i could have made count++ and then in j loop i could have checked count> j-i+1/2
class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n=nums.length;
        int ans=0;

        for(int i=0;i<n;i++){
            int count=0;
            for(int j=i;j<n;j++){
                if(nums[j]==target){count++;}
                else{count--;}

                if(count>0){
                    ans++;
                }
            }
        }

        return ans;
        
    }
}

2nd approach: based on this prev approach i can transform my array jaha target h vaha 1 and jaha ni h vaha -1...and then cumulative sum nikaaldo and then check krowww ki 
cumsum[j]-cumsum[i-1] if less than 0 tooo dikkt h nii h yeeee and ans++ main bss ye ki cumulative sum picture mee ksee ayaa yee dkhnaa h hmee...
code it yourself

class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] == target)
                nums[i] = 1;
            else
                nums[i] = -1;
        }
        for (int i = 1; i < n; i++) {
            nums[i] += nums[i - 1];
        }
        long ans = 0;
        for (int l = 0; l < n; l++) {
            for (int r = l; r < n; r++) {
                int sum = nums[r] - ((l > 0) ? nums[l - 1] : 0);
                if (sum > 0)
                    ans++;
            }
        }
        return (int) ans;
    }
}

3rd approach: dekh basically upr vali approach se hmne yee dkhaa in cumulative sum approach i just need to see...ki us cumulative sum se chote kon konseee h kin kin indexes prr choti sum ari h so that i can just count,....or rather i can have count of cumulative sum heina??
thats the thing we store in hashmap

class Solution {
    public long countMajoritySubarrays(int[] nums, int target) {
        HashMap<Long,Long> map=new HashMap<>();
        map.put(1L*0,1L*1);
        long currSum=0;
        long result=0;
        long validLeft=0;

        for(Integer a:nums){
            if(a==target){
                currSum++;
                validLeft+=map.getOrDefault(currSum-1,1L*0);
            }else{
                currSum--;
                validLeft-=map.getOrDefault(currSum,1L*0);
            }

            map.put(currSum,map.getOrDefault(currSum,1L*0)+1);
            result+=validLeft;
        }

        return result;
    }
}

this is the hashmap approach
arr usee krskte but usme bht dimaag lgega: size would be 2n+1 (-n to n) size hoga so we can do that 

class Solution {
    public long countMajoritySubarrays(int[] nums, int target) {
        int n=nums.length; 
        int arr[]=new int[2*n+1]; //max length curr sum ki -n to n jaa skti h na islieee
        
        int offSet=n; //as array dont have negative idxes
        arr[0+offSet]=1;
        long currSum=0;
        long result=0;
        long validLeft=0;

        for(Integer a:nums){
            if(a==target){
                currSum++;
                validLeft+=(long)arr[(int)currSum-1+offSet];
            }else{
                currSum--;
                validLeft-=(long)arr[(int)currSum+offSet];
            }

            arr[(int)currSum+offSet]+=1;;
            result+=validLeft;
        }

        return result;
    }
}
 */

/* lc 3020 max number of el in subset:

class Solution {

    public int func(int num, int pow){
        if(pow==2) return (int)Math.pow(num,2);
        else return (int) Math.sqrt(num);
    }
    public int maximumLength(int[] nums) {
        int maxPossible=Arrays.stream(nums).max().getAsInt();

        int arr[]=new int[maxPossible+1];

        for(Integer a: nums){
            arr[a]++;
        }

        int max=1;
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]>=2){
                int count=1;
                int num=i;
                boolean notBreak=true;
                int val=func(num,2);

                if(val<n && arr[val]==1){
                    count++;
                    num=val;
                }

                while(num!=i){
                    int sq=func(num,2);
                    int sqrt=func(num,1/2);
                    boolean inc=true;
                    if(sq<n && inc && arr[sq]>=1){
                        count++;
                        num=sq;
                    }else if(arr[sqrt]>=1){
                        inc=false;
                        count++;
                        num=sqrt;
                    }else{
                        notBreak=false;
                        break;
                    }
                }

                if(notBreak){
                    max=Math.max(max,count);
                }
            }

        }

        return max;
        
    }
}

i thought of this but niii work ni kregaa same idx p more count b hoskte h then how will you find more such occurence? it will fail for [14,14,196,196,38416,38416]
bhaii re same hi appraoch thii its just tjhe inc decreasing rkhne ki zrurt hi ni thii.....
simpleee max height tk jaa and +2, +2 krta jaa simple ..so either i can use hashmap or array (array ni chlegi as bht traverse krna pdraa so tle aara)
hashmap hi use krlee bhaiii 

class Solution {
    public int maximumLength(int[] nums) {
        HashMap<Long,Integer> map=new HashMap<>();

        for(Integer a: nums){
            map.merge(1L*a,1,Integer::sum);
        }

        int ones=map.getOrDefault(1L*1,0);
        if(ones%2==0){
            ones=ones-1;
        }
        int max=ones;

        for(Long a:map.keySet()){
            if(a==1L*1) continue;

            int len=0;
            long val=a;
            while(map.getOrDefault(val,0)>1){
                len+=2;
                val=val*val;
            }

            len+=map.getOrDefault(val,0)==1? 1: -1;

            max=Math.max(max,len);
        }

        return max;
        
    }
}

 */

/* lc 1288: removing intervals

class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> {
            if(a[0]==b[0]){
                return b[1]-a[1];
            }else{
                return a[0]-b[0];
            }
        });
        int first=intervals[0][0];
        int second=intervals[0][1];
        int count=1;

        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=first && intervals[i][1]<=second){
                continue;
            }
            else{
                count++;
                first=intervals[i][0];
                second=intervals[i][1];
            }

        }
        return count;
        
    }
}

greedy approach use krii
 */

/* rank transform of an array

class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n=arr.length;
        if(n==0) return arr;
        int newArr[]=arr.clone();
        Arrays.sort(newArr);
        int rank=2;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(newArr[0],1);

        for(int i=1;i<n;i++){
            if(newArr[i]==newArr[i-1]) continue;
            map.put(newArr[i],rank);
            rank++;
        }
        int ans[]=new int[n];
        for(int j=0;j<n;j++){
            ans[j]=map.get(arr[j]);
        }

        return ans;
    }
}

isse behtrr ek or approach thi sare elements ka deduplicated and sorted me --> by using treeset and then each assign rank by hashmap and then seedha apna arr me daldee as it is
 */

/* lc 1291: sequential digits:

class Solution {

    public int[] numDigits(int num){
        int count=0;
        int firstDigit=0;
        while(num!=0){
            firstDigit=num;
            num=num/10;
            count++;
        }
        return new int[]{count,firstDigit};
    }

    public int computeSeq(int start, int length){
        int ans=0;
        int ctr=start;
        while(length!=0){
            ans=ans*10+ctr;
            ctr++;
            length--;
        }
        return ans;
    }

    public List<Integer> sequentialDigits(int low, int high) {
        int arr1[]=numDigits(low);
        int n1=arr1[0];
        int n1First=arr1[1];
        int arr2[]=numDigits(high);
        int n2=arr2[0];
        int n2First=arr2[1];
        List<Integer> ans=new ArrayList<>();

        for(int i=n1;i<=n2;i++){
            int j=(i==n1)? n1First:1;
            while(j<=10-i){
                int n=computeSeq(j,i);
                if(n<low){
                    j++;
                    continue;
                }
                else if(n>high) break;
                else{
                    ans.add(n);
                }
                j++;
            }
        }
        return ans;
        
    }
}

ye rhi meri approach

another: string lelo "1 to 9" and then sliding window appraoch

another respectful approach jisme numbers jaisa ho or pattern bnana ho jse phone number ya kch
bhaiii simple queue me daldo 1-8 (9 kyuki ans ni la skta) and then 1 se 12 (based on last digit), 2 se 23 etc esee bnaaskte ho if last digit 9 to rehneedenaaa 
iski tc 0(n) and sc0(n)

public class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= 8; i++) {
            queue.offer(i);
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int temp = queue.poll();

            if (temp >= low && temp <= high) {
                result.add(temp);
            }

            int lastDigit = temp % 10;
            if (lastDigit + 1 <= 9) {
                queue.offer(temp * 10 + (lastDigit + 1));
            }
        }

        return result;
    }
}

another bhai bhaii approach
public class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> allPossible = List.of(12, 23, 34, 45, 56, 67, 78, 89,
                                           123, 234, 345, 456, 567, 678, 789,
                                           1234, 2345, 3456, 4567, 5678, 6789,
                                           12345, 23456, 34567, 45678, 56789,
                                           123456, 234567, 345678, 456789,
                                           1234567, 2345678, 3456789,
                                           12345678, 23456789,
                                           123456789);

        List<Integer> result = new ArrayList<>();

        int n = allPossible.size();

        for (int i = 0; i < n; i++) {
            if (allPossible.get(i) < low) continue;

            if (allPossible.get(i) > high) break;

            result.add(allPossible.get(i));
        }
        return result;
    }
}

 */

/* lc 3499 maximise active sessions with trade 1

bhaii simple si good approachh ye toh: apko array di hui h simple si btt jitne zero aaare h left and right me unko count krloo... consequtive
left zero array and right zero array ni chlegii bhaiii
simple zero count krlow jse 2,4,5,7 aisa kch and max pair sum nikaal lo kyuki inke beech me 1 hoga hi...phle inka max pair sum nikaal lo and then max pair sum jisme ara ho vo nikaal lenaa

class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int ones=0;
        List<Integer> list=new ArrayList<>();

        int count0=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='0'){
                count0++;
            }else{
                ones++;
                if(count0==0) continue;
                list.add(count0);
                count0=0;
            }
        }
        if(count0>0) list.add(count0);

        if(list.size()<=1) return ones;

        int maxSum=0;
        for(int i=1;i<list.size();i++){
            maxSum=Math.max(maxSum, list.get(i-1)+list.get(i));
        }

        return maxSum+ones;
    }
}

 */

/* lc 3513 & 3514: number of unique xor triplets 1 and 2

brute to chlegaa ni bhaiii hence possible triplets wont workk heree

observation: ek ek krkeee n ki values check kroww, 1,2,3,4,5 and anss dkhoo jse jsee aage bdhoge ans would be in 2^k somethingg 3 k baad nearest 2 ka value
hence it boils down to find the nearest value of 2^n

bs exception h n=1 and n=2 mee ans would be 1 and 2 jb n=3 hoga tb actual kaam shuru hoga: 

ye to pattern hoga but behind the scenes bhi dkhloww ek brr:
jb bhi 1 to n hojatiii h toh xor hmesha bdi value kbhi ni deta....or and and me to chlo carry hojataa but xor me kbhi ni bdi value in the sense ki ek orr bit lgani pdrii ho aisa kbhi bhi ni hogaa
so basically if n is 4 to values can be 1 to 4 to maxx aaapka xor value 7 tk jaa skta h kbhi 8 ni jaegaa heinaaa

toh app basically uniquee us domain me sari laa skte ho jse n=6 hoga to 0,1,2,3,4,5,6,7 yee sari valuesss bn sktii h xor ki max 7 tk jaegaa to overall 8 ans hogaaa
toh bss yahi intuition thi hmari janaab

and yes permutation naam se ghabrana mt apko bss confuse krne ke lie diaa hua h

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;

        int bitNo=0;
        while(n!=0){
            n=n>>1;
            bitNo++;
        }


        return (int) Math.pow(2,bitNo);


    }
} 
one approach

another appraoch: 2^0 se start kro kya ye n se bda h ni..bdhao and keep checking jb tk n chota na hojae and then return n ...and power krni hi h to better1 <<n is appraoch se krnaa 

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;

        int ans=1;
        while(ans<=n){
            ans=ans<<1;
        }


        return ans;


    }
}

now 2nd part:
 

isme constraints loosed h bhaiiji thodee...tohh n^3 ya n^2 ki taraf soch skte h upar vale me to sochna bhi gunah thaa....toh hmne thoda socha and adhyayan kiaa ki kyaa krrskte h
n^3 soln is giving tle so think in terms of n^2 aisa krle naa phle 2 numbers ka xor generate krlee and then again iterate on nums ab tu isme sochega ki evntually n^3 hi hgyaa to no bhaiii
set me daalegaa na...toh operations bht kam hojaegeee teree it will help u a lottt try

zyada se zyada set size?:: jse seekha tha xor of 2 numbers would never exceed max se zyada ni hogaa....(not in terms of number but in terms of bits....extra bit kbhi develop ni hogaa bhaii)
 toh dekh constrains me max value that u can get is 1500: binary rep is 10111011100 11 bits so 2^11 is 2048 to itna hi size hogaa orr more generally set size would always be 2*max bsss

 so totla tc : 2*maxel*n --> maxEl*n too overall 0(n^2) hojaegaaa iss approach seee
 sc: 0(2*maxel)
//Approach-1 (Xor Pairs and then Xor triplets)
//T.C : O(n^2 + n*maxEl), maxEl = max element in nums
//S.C : O(maxEl), less than next power of 2 after maxEl


 class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                    int xor=nums[i]^nums[j];
                    set.add(xor);
            }
        }

        for(Integer a: set){
            for(int i=0;i<n;i++){
                int xor=a^nums[i];
                set2.add(xor);
            }
        }
        return set2.size();
    }
}


you know u can do this without sets as well: vahi jse phle kiaa krte the set ki jagah apna array lelo paaji kyuki sets me internal hashing lgti h so slow hojaegaaa

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n=nums.length;
        int maxEl=Arrays.stream(nums).max().getAsInt();

        int T=1;
        while(T<=maxEl){
            T<<=1;
        }

        int arr1[]=new int[T];
        int arr2[]=new int[T];

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                    int xor=nums[i]^nums[j];
                    arr1[xor]=1;
            }
        }

        for(int i=0;i<arr1.length;i++){
            if(arr1[i]==1){
                for(int j=0;j<n;j++){
                int xor=i^nums[j];
                arr2[xor]=1;
            }
            }
            
        }

        int count=0;
        for(int i=0;i<arr2.length;i++){
            if(arr2[i]==1) count++;
        }

        return count;
        

    }
}


 */

/* lc 628: max product of 3 numbers


codestorywithMIK
1 day ago
Today's POTD (26th July, 2026)
Leetcode 628. Maximum Product of Three Numbers

//Feel free to share your version of approaches.
class Solution {
public:
    int maximumProduct(vector<int>& nums) {
        int max1 = INT_MIN;
        int max2 = INT_MIN;
        int max3 = INT_MIN;
        int min1 = INT_MAX;
        int min2 = INT_MAX;

        for(int &num : nums) {
            if(num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if(num > max2) {
                max3 = max2;
                max2 = num;
            } else if(num > max3) {
                max3 = num;
            }

            //We can have negative numbers as well
            //{1, 2, 3, -4, -5}
            //here best answer is not 1*2*3 = 6
            //Best answer is 3*-4*-5 = 60 (two negatives made positive)
            if(num < min1) {
                min2 = min1;
                min1 = num;
            } else if(num < min2) {
                min2 = num;
            }
        }

        return max(max1*max2*max3, max1*min1*min2);
    }
};

mik approach in 0(n)


class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        

        return Math.max(nums[0]*nums[1]*nums[n-1], nums[n-1]*nums[n-2]*nums[n-3]);
    }
} my approach
 */

/* lc 1031: max sum of 2 non overlapping subarrays

more variations: lc 689 and lc 3956

class Solution {
    class Pair{
        int sum;
        int i;
        int j;
        public Pair(int sum,int i,int j){
            this.sum=sum;
            this.i=i;
            this.j=j;
        }
    }

    public boolean notOverlap(int i1, int j1, int i2, int j2){
        if(i1>j2 || j1<i2) return true;
        return false;
    }

    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int n=nums.length;
        PriorityQueue<Pair> pq1=new PriorityQueue<>((a,b)->b.sum-a.sum);
        PriorityQueue<Pair> pq2=new PriorityQueue<>((a,b)->b.sum-a.sum);
        int sum1=0;

        for(int i=0;i<firstLen;i++){
            sum1+=nums[i];
        }
        pq1.add(new Pair(sum1,0,firstLen-1));
        int left=0;

        for(int right=firstLen;right<n;right++){
            sum1+=nums[right];
            sum1-=nums[left];
            left++;
            pq1.add(new Pair(sum1,left,right));
        }

        int sum2=0;
        left=0;

        for(int i=0;i<secondLen;i++){
            sum2+=nums[i];
        }
        pq2.add(new Pair(sum2,0,secondLen-1));

        for(int right=secondLen;right<n;right++){
            sum2+=nums[right];
            sum2-=nums[left];
            left++;
            pq2.add(new Pair(sum2,left,right));
        }

        int maxA=0;

        Pair p=pq1.peek();
        maxA+=p.sum;
        int checki=p.i;
        int checkj=p.j;
        List<Pair> list=new ArrayList<>();

        while(!pq2.isEmpty()){
            Pair q=pq2.poll();
            list.add(q);
            if(notOverlap(q.i,q.j,checki,checkj)){
                maxA+=q.sum;
                break;
            }
        }
        for(Pair q: list){
            pq2.add(q);
        }

        list.clear();

        int maxB=0;
        p=pq2.peek();
        maxB+=p.sum;
        checki=p.i;
        checkj=p.j;

        while(!pq1.isEmpty()){
            Pair q=pq1.poll();
            if(notOverlap(q.i,q.j,checki,checkj)){
                maxB+=q.sum;
                break;
            }
        }

        return Math.max(maxA,maxB);


        

    }
}

bhamiya i used this approach was finding greedily: issue yee h (ni chlaa ye) kyuki m greedily dkhrha hu jabki possible hoskta h ki koi beech ka subarray both can give good value heina....so not necessary ye approach usee hogii
 
mik approach:
naive approach kya hoga bhaii ki phle ek subarray liaa and then uske bdd vala check krre jse len 0 to 4 and then baaki secondLen ke array 4 k bdd check krre basically jo isme naa ae....okyyy
but i can do this on the fly

broo good approach seekhii woww ekdumm:

dkhh main approach kyaa kehti h ki l and r subarray max hi honi chahie and non overlapping right....
so i first made l subaary 0 se and then us window ke aage se r subarray bdhata gya ek ek size krke...jse hi r window aage bdha to m l dkhuga ki aage vali window max h yaa purani hi sahi....if aage vali h to current r sum se vrna purana best h hi merpee mjhe to best chahiee naa
tu current r window ke sum ko l ke best sum se krdugaa karryakaram and then so on...basically l ka bestest subarray milega and hme r bhi best subarray milega

or sum prefixSum se nikaal lo: ksee nikaalte h sum of subarray in constant time? simple btt bhaii prefix sum
ab aisa bhi to hoskta h naa ki hum to abhi max right me dkhree ki l subraay ke left me bhi hojaeeee kch no?
so u have to try bothhh l and r ko interchange krkee.....iska function bnaloo and then keep on checkingggg

this will be approach 1:
class Solution {
    int prefixSum[];
    int n;

    public int func(int nums[], int l, int r){
        int ans=0;
        int lSumMax=0;

        for(int rEnd=l+r-1;rEnd<n;rEnd++){
            int lEnd=rEnd-r;
            int rSum=prefixSum[rEnd]-prefixSum[lEnd];
            int lSum=prefixSum[lEnd]-((lEnd-l)<0? 0: prefixSum[lEnd-l]);
            lSumMax=Math.max(lSumMax,lSum);

            ans=Math.max(ans,lSumMax+rSum);

        }
        return ans;
    }

    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        n=nums.length;
        prefixSum=new int[n];
        prefixSum[0]=nums[0];
        for(int i=1;i<n;i++){
            prefixSum[i]=prefixSum[i-1]+nums[i];
        }

        return Math.max(func(nums,firstLen,secondLen),func(nums,secondLen,firstLen));
    }
}


bhaii isme ek orr approach nikal kee aaskta h if u see:
appraoch 2:

vahi jo ap prefix sum se krre the u can do sliding window se and on the flyy krr skte h extra 0(n) space complexity ni lgegiii
class Solution {
    int n;

    public int func(int nums[], int l, int r){
        int ans=0;
        int lSumMax=0;
        int lSum=0;
        int rSum=0;
        for(int i=0;i<l;i++){
            lSum+=nums[i];
        }
        for(int i=l;i<l+r;i++){
            rSum+=nums[i];
        }

        lSumMax=lSum;
        ans=lSumMax+rSum;

        for(int rEnd=l+r;rEnd<n;rEnd++){
            rSum=rSum+nums[rEnd]-nums[rEnd-r];
            lSum=lSum+nums[rEnd-r]-nums[rEnd-r-l];
           
            lSumMax=Math.max(lSumMax,lSum);

            ans=Math.max(ans,lSumMax+rSum);

        }
        return ans;
    }

    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        n=nums.length;
        return Math.max(func(nums,firstLen,secondLen),func(nums,secondLen,firstLen));
    }
}
this will be sliding window approach bhaiiii
 */

/* lc 238: product of array except self: 4 approaches

brute simple: n^2 jb i!=j...thats ittt

second using division: jo aapne kiaa 

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product=1;
        int n=nums.length;
        int isZero=0;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                isZero++;
                continue;
            }
            product*=nums[i];
        }
        
        int ans[]=new int[n];
        if(isZero>1) return ans;

        for(int i=0;i<n;i++){
            if(nums[i]==0){
                ans[i]=product;
                continue;
            }
            ans[i]=isZero==1?0:product/nums[i];
        }
        return ans;
    }
}

but division not allowed:

somehow apke pss left and right product hota to kaam bnjata heinaa....abe simplee si btt left and right array leletaaa naa bss yahi to chahiee thaa
2 array lgegiii bss

iski tc:0(n) and sc:0(n)

more optimised?: without extra space

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];

        int product=1;
        for(int i=0;i<n;i++){
            ans[i]=product;
            product=product*nums[i];
        }

        product=1;

        for(int i=n-1;i>=0;i--){
            ans[i]=ans[i]*product;
            product*=nums[i];
        }

        return ans;
    }
}


 */

/* lc 525: contiguous subarray
similar: 560, 930, 1074

bhaii i thought ismee bhi sliding window lgakee dkhletee h kya pta hojaeee
but wont workk

class Solution {
    public int findMaxLength(int[] nums) {
        int n=nums.length;
        int left=0;
        int count0=0;
        int count1=1;
        int ans=0;

        for(int right=0;right<n;right++){
            if(nums[right]==0){
                count0+=1;
            }else{
                count1+=1;
            }
            while(left<right && (n-1)-right<Math.abs(count0-count1)){
                if(nums[left]==0){
                    count0-=1;
                }else{
                    count1-=1;
                }
                left++;
            }
            if(count0==count1){
                ans=Math.max(ans,right-left+1);
            }
        }
        return ans;
    }
}

cozz u never knoww kya pattern flww krre h yee...orr kitnaa max length h inkaaa so wontt apply heree
The two-pointer / sliding window approach fails because the count of zeros and ones is not monotonic—shrinking the window from the left doesn't guarantee you are moving closer to equal counts of 0 and 1.

therefore use hashmap in this
ab 0 se load bdhegii to 0 ko -1 se cumulative sum lee that would be much better vroo

class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int len=0;
        map.put(0,-1);

        for(int i=0;i<nums.length;i++){
            sum+=(nums[i]==0)? -1: 1;

            if(map.containsKey(sum)){
                len=Math.max(len,i-map.get(sum));
            }else{
                map.put(sum,i);
            }

        }
        return len;
    }
}
 */

/* lc 1074 same pattern
 */

/* lc 3345: easy one but good observation smallest divisible digit product

class Solution {

    public int last(int n){
        int count=0;
        int ans=1;
        while(n>0){
            if(count==0){
                n=n/10;
                count++;
                continue;
            }
            
            ans=ans*(n%10);
            n=n/10;
            count++;
        }
        return ans;
    }
    public int smallestNumber(int n, int t) {
        if(n<t) return t;
        int productRecent=last(n);
        int lastDigit=n%10;      
        int res=n/10; 
        for(int i=lastDigit;i<=9;i++){
            if((productRecent*i)%t==0){
                return (res*10)+i;
            }
        }
        return -1;
    }
}

i was thinking ki last digit change hogii bss last ko hi krloww but i was wrong aisa bhi hoskta h ki recent product me changes krne pdjaee how will u
eg 19 last 9 h return -1 krdegaaa but actual jwab tha 20 so just fall to brute approach

class Solution {
    public int product(int n){
        int ans=1;
        while(n>0){
            ans*=n%10;
            n=n/10;

        }
        return ans;
    }
    public int smallestNumber(int n, int t) {
        while(true){
            if(product(n)%t==0){
                return n;
            }
            n++;
        }
    
    }
}


 */

/* lc 1386: cinema seat allocation

bhaiii mene phle dimaag lgayaa ki array me daaldeta hu visited array and then ill keep on checking ki 2,3,4,5 ni h to hoskta h, 4,5,6,7 ni h to hoskta h and 6,7,8,9 ni h to hoskta h
m array me jaa jaake dkhrha thaa but bhaijiii u dont need thatt simple si btt apnaaa map me daalo...and then keep on checking in that listt ki h yaa ni if milta h to htaoo vrna niii bsss ittu si btt
so for learning main btt yee h ki aap apna....array bnane ki zrurt ni faltu me tc bdhegi, jo input diaa h uski terms me socho vahi chahiee naa to bss map me daldo and then check krloo jo krna h as simple as thattt bhaii

simple code here
class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        int result=0;

        for(int a[]:reservedSeats){
            int row=a[0];
            int seat=a[1];
            if(seat==1 || seat==10) continue; //as i dont need them
            map.computeIfAbsent(row,k-> new ArrayList<>()).add(seat); //i could have used simple putIfAbsent and then add
        }

        result+=(n-map.size())*2;

        for(Integer a:map.keySet()){
            List<Integer> temp=map.get(a);

            boolean grpA=!temp.contains(2) && !temp.contains(3) && !temp.contains(4) && !temp.contains(5);
            boolean grpB=!temp.contains(4) && !temp.contains(5) && !temp.contains(6) && !temp.contains(7);
            boolean grpC=!temp.contains(6) && !temp.contains(7) && !temp.contains(8) && !temp.contains(9);

            if(grpA || grpB || grpC) result++;
        }

        return result;



    }
}

another approach worth considering to optimise space complexity 

bhaii 4th seat book ho to integer ki jagah apnaa.....0000000001 aisa hogaa isko << 4 times krdoo apni position p ajaegaaa
and ese hi and then sbkaa krdoo or...orr jo result aegaaa uski ith bit set h yaa ni yee dkhloo bsss


class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Integer> mp = new HashMap<>(); //row -> bitmask of booked seats

        for(int[] reservedSeat : reservedSeats) { //O(10^4)
            int row  = reservedSeat[0];
            int seat = reservedSeat[1];
            mp.merge(row, (1 << seat), (a, b) -> a | b); //set bits are the booked seats
        }

        int result = (n - mp.size()) * 2;

        int maskA = (1 << 2) | (1 << 3) | (1 << 4) | (1 << 5); //set bits are the ones I need empty for Group A
        int maskB = (1 << 4) | (1 << 5) | (1 << 6) | (1 << 7); //set bits are the ones I need empty for Group B
        int maskC = (1 << 6) | (1 << 7) | (1 << 8) | (1 << 9); //set bits are the ones I need empty for Group C

        for(Map.Entry<Integer, Integer> entry : mp.entrySet()) { //min(10*n, 10^4)
            int bookedSeatsMask = entry.getValue();

            boolean groupA = (bookedSeatsMask & maskA) == 0;
            boolean groupB = (bookedSeatsMask & maskB) == 0;
            boolean groupC = (bookedSeatsMask & maskC) == 0;

            if(groupA && groupC)
                result += 2;
            else if(groupA || groupB || groupC)
                result += 1;
        }

        return result;
    }
}

thats itt good approach this is: so key takeaway jb bhi asisa ho ki limited size h and tjhe bss mark krna h usme idx to array ya list naa lee, mask bnalaee uskaa that would be much easier
 */

/* lc 2948: make lexographically smallest array by swapping elements

ek to brute approachh ezzz: arr[i] ko swap j se tbhi kroge jb arr[j] smaller hogaa....jse hi swap kiaa to dobara check krna pdega....shruu 0 se

class Solution {
    public void swap(int arr[], int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n=nums.length;

        for(int i=0;i<n;i++){
            int j=i+1;
            while(j<n){
                if(nums[i]>nums[j] && Math.abs(nums[j]-nums[i])<=limit){
                    swap(nums,i,j);
                    j=i+1;
                    continue;
                }
                j++;
            }
        }

        return nums;
    }
}

now: optimal one:
bhaii agar hum is gndi si loop se nikalna chahe to best hum yee krrskte h ki: dhyaan se dkhh family bnale jo jo limit ke under aate h ek sath and then unko sort krle as simple as that vahi anss aane vala h
sort krke yee ni ki sare ek sath dalde, phle dkhio vo element konsi family kaa h and then uss family me ek ek krkee iterate krtaaa bdha bdhake daltaa jaaa

so how can u implement this?
dekhh ek tu dsu vgraa lgane ki schrha h theek h but usee b better ek approach h janaab

sort krlee -> then sort krke family bnale 0 ki, 1 ki map mee int, list and then sbhi elements ko ek or map me store krlee ki konsee grp me h thats itt

class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n=nums.length;
        int arr2[]=new int[n];
        for(int i=0;i<n;i++){
            arr2[i]=nums[i];
        }
        Arrays.sort(arr2);

        HashMap<Integer,List<Integer>> map=new HashMap<>();
        HashMap<Integer,Integer> grpMap=new HashMap<>();

        map.computeIfAbsent(0,k->new ArrayList<>()).add(arr2[0]);
        grpMap.put(arr2[0],0);
        int idx=0;
        
        for(int i=1;i<n;i++){
            if(Math.abs(arr2[i]-arr2[i-1])<=limit){
                map.get(idx).add(arr2[i]);
            }else{
                idx++;
                map.computeIfAbsent(idx,k->new ArrayList<>()).add(arr2[i]);
            }
            grpMap.put(arr2[i],idx);
        }

        for(int i=0;i<n;i++){
            int grp=grpMap.get(nums[i]);
            nums[i]=map.get(grp).remove(0);
        }

        return nums;


    }
}


 */

/* lc 2094+ 3484 finding 3 digits even number

brute approach mjhe 3 digit number bnana h: from digits to normal brute lgaoo and n^3 code likhdooo.... 
3 loop lgakee taki sare numbers aajae orr ek digitt brr brr naa li jaee...and check lgadena ki if odd h and >=100 h to.....
also set me store krlenaa so that duplicates naa hoeeee

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int n=digits.length;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    if(i==j || i==k || k==j) continue;
                    int ans=digits[i]*100+digits[j]*10+digits[k];
                    if(ans>=100 && ans%2==0){
                        set.add(ans);
                    }
                }
            }
        }

        int ans[]=new int[set.size()];
        int idx=0;
        for(int a:set){
            ans[idx++]=a;
        }

        Arrays.sort(ans);
        return ans;
    }
}

but iski tc: n^3 jari and sc: 0(n)


but now appraoch 2: with tc: 0(1) and sc0(1)

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int n=digits.length;
        int freq[]=new int[10];
        List<Integer> ans=new ArrayList<>();

        for(int a:digits){
            freq[a]++;
        }

        for(int i=1;i<=9;i++){
            if(freq[i]==0) continue;
            freq[i]--;
            for(int j=0;j<=9;j++){
                if(freq[j]==0) continue;
                freq[j]--;
                for(int k=0;k<=8;k=k+2){
                    if(freq[k]==0) continue;
                    freq[k]--;
                    int a=i*100+j*10+k;
                    ans.add(a);
                    freq[k]++;
                    
                }
                freq[j]++;
            }
            freq[i]++;
        }

        int[] resArr = new int[ans.size()];
        for(int i=0;i<ans.size();i++) {
            resArr[i]=ans.get(i);
        }

        return resArr;
    }
}

 */

/* chessboard same color lc 1812+ lc 3274 : unthinkable interview

1812 me i used this approach

class Solution {
    public boolean squareIsWhite(String coordinates) {
        char ch=coordinates.charAt(0);
        char num=coordinates.charAt(1);
        int n=num-'0';

        if(((ch-'a')%2==0 && n%2==0) || ((ch-'a')%2==1 && n%2==1)) return true;
        return false;
    }
}

but here is more optimised version : convert into numbers and then look for pattern...add krke dkhegaa sb clear hojaegaa bhaii u dont need to check alg agl krkeee

class Solution {
    public boolean squareIsWhite(String coordinates) {
        int ch=coordinates.charAt(0)-'a'+1;
        char num=coordinates.charAt(1);
        int n=num-'0';
        int x=ch+num;

        if(x%2==1) return true; 
        return false;
    }
}

now lc 3274
class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int char1=coordinate1.charAt(0)-'a'+1;
        int num1=coordinate1.charAt(1)-'0';
        int char2=coordinate2.charAt(0)-'a'+1;
        int num2=coordinate2.charAt(1)-'0';
        int x=char1+num1;
        int y=char2+num2;

        if((x%2==0 && y%2==0) || (x%2==1 && y%2==1)) return true;

        return false;
    }
}

easy with this pattern


 */

/* rectangle overlap/ circle and reactangle overlap: lc 836 chotaa h but dimaag ghumgyaa, lc 1401

this wont workk
class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        int x1=rec1[0];
        int y1=rec1[1];
        int x2=rec1[2];
        int y2=rec1[3];
        int x3=rec2[0];
        int y3=rec2[1];
        int x4=rec2[2];
        int y4=rec2[3];

        if((((x3>x1 && x3<x2) && (y3>y1 && y3<y2)) || ((x4>x1 && x4<x2) && (y4>y1 && y4<y2)))
        || (((x1>x3 && x1<x4) && (y1>y3 && y1<y4)) || ((x2>x3 && x2<x4) && (y2>y3 && y2<y4)))) return true;
        
        if((x3==x1 || x4==x2)){
            if(y3<y2 && y4>y1) return true;
        }

        if((y3==y1 || y4==y2)){
            if(x3<x2 && x4>x1) return true;
        }

        return false;

    }
}

wrote this approach but only few test cases passes
main appraoch: they overlap onlyy if they have common area positive good approach h yee
               means common length and common height dono positive honi chahieee

class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        int x1=rec1[0];
        int y1=rec1[1];
        int x2=rec1[2];
        int y2=rec1[3];
        int x3=rec2[0];
        int y3=rec2[1];
        int x4=rec2[2];
        int y4=rec2[3];

        //common height and common weight should both be non negative
        if((Math.min(x2,x4)-Math.max(x1,x3)>0) && (Math.min(y2,y4)-Math.max(y1,y3)>0)) return true;

        return false;

    }
}

and mik approach:
x1 < x4 && x3 < x2 && y1 < y4 && y3 < y2 bss this condition lgalooo it will also work

RECTANGLE AND CIRCLE OVERLAP: lc 1401

bhaii simple si btt ki mene bhi same logic sochaa ki overlap rkhoow like rectangle things and just one case left

class Solution {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        //earlier i was doing a mistake i was checking only xCEnter+radius but if i want like rectange overlap then i need to consider both ends
        int xCircler=xCenter+radius;
        int xCirclel=xCenter-radius;
        int yCircler=yCenter+radius;
        int yCirclel=yCenter-radius;
        int xOverlap=Math.min(xCircler,x2)-Math.max(x1,xCirclel);
        int yOverlap=Math.min(yCircler,y2)-Math.max(y1,yCirclel);

        if(xOverlap>=0 && yOverlap>=0) return true;
        return false;
    }
}

but this approach will fail bhaiii: jo aap sochre ho ki xoverlap and y overlap aega like rectange but yee b to hoskta h ki aage ki circle northwest direction yaa vesi direction me itna overlap naa lee pae henceee not good approachh

now other approach mik bhaiya approach
intuition will be like this bhaiiji: aap rectangle kaa sbse closest point nikaaloge jo ki close h circle ke center kee and then if that is greater than radius to no overlap
else overlap yee h approach

class Solution {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
       int nx=0;
       int ny=0;

       if(x1>xCenter){
        nx=x1;
       }else if(x2<xCenter){
        nx=x2;
       }else{ nx=xCenter;}

       if(y1>yCenter){
        ny=y1;
       }else if(y2<yCenter){
        ny=y2;
       }else{
        ny=yCenter;
       }

       int dist=(int) Math.sqrt(((nx-xCenter)*(nx-xCenter))+((ny-yCenter)*(ny-yCenter)));
       if(dist>radius) return false;
       return true;
    }
}
 */


/* lc 835: image overlap

bhaiii brute approach see dkh and seekh...normal logic kyaa kehrha h its simpleee
u can go left,right,top, down to aisa krr naaa sare possible values nikaal and then check by doing offset thing offset ka loop n^2 and then i,j if in bounds then i+roffset j+coloffset count krdena kitne overlaps h
as simple as thattt

approach 1 coding:
class Solution {
    int n;
    public int solve(int a[][], int b[][], int ro, int co){
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if((i+ro)<0|| (i+ro)>=n || (j+co)<0 || (j+co)>=n) continue;
                count+=a[i][j]*b[i+ro][j+co];
            }
        }
        return count;
    }
    public int largestOverlap(int[][] img1, int[][] img2) {
        n=img1.length;
        int ans=0;

        for(int rOffset=-n+1;rOffset<=n-1;rOffset++){
            for(int cOffset=-n+1;cOffset<=n-1;cOffset++){
                ans=Math.max(ans,solve(img1,img2,rOffset,cOffset));

            }
        }
        return ans;
    }
}

normal brute approach : check for all possible changes

 */

/* lc 4054: max pulse value after one subarray rotation

observation: bhaiii even length array hogii to simple si btt h value change hogii but agar odd length h to that would be equal to odd-1 --> even length
             kyuki first value will always be sameee

hence we will try even length subarrays only

hmne check kiaa if we rotate left even length to jo change attaa h final-intial kaa vo if even h to -2 else 2 kaa ata h hence we made contribution array
and then us contribution array me hmne max gain dkhaa with even length ki kiska zyadaaa ara

by kadanes algo

startign with 0 and 1 indxxx particularly

class Solution {
    public long maxValue(int[] nums) {
        int n=nums.length;
        long actualVal=0;
        
        for(int i=0;i<n;i++){
            if(i%2==0){
                actualVal+=nums[i];
            }else{
                actualVal+=(-1)*nums[i];
            }
        }

        long contri[]=new long[n];

        for(int i=0;i<n;i++){
            contri[i]=(i%2==0)? -2L*nums[i]:2L*nums[i]; 
        }

        long maxValue=0;
        long curr=0;

        for(int i=0;i+1<n;i=i+2){
            long pair=contri[i]+contri[i+1];
            curr=Math.max(pair,curr+pair);
            maxValue=Math.max(maxValue,curr);
        }

        curr=0;

        for(int i=1;i+1<n;i=i+2){
            long pair=contri[i]+contri[i+1];
            curr=Math.max(pair,curr+pair);
            maxValue=Math.max(maxValue,curr);
        }

        return actualVal+maxValue;
    }
}
 */

/* lc 3524: find x value of array 1

sbseee naive approachh:

hme eventually number of possible subarrays dhundne h that caters to condition ki ye condition puri hojaee so how will u
normal si btt bhaii:

find all subarrays: i=0 to n 
                      j=i to n
                        find product if product%k then arr[x]++; k loop ki b zrurt ni simple n^3 dkhowww

but hum n^3 ni jaa sktee h not even n^2

so ek n loop htaaskte h with prefixArr jo hum sum me bnatee h ya fir mik bhaiya ki trh recursion ki prev=(i,j-1) and memoise this this will also be n^2
so amotized tc is 0(1) but vse 0(n) so vse n^3 hi jara h   

now optimal approach:
mjhe subarary konsa ara h farq ni pdtaa bss ye dkhna h ki i tk mee jitna product ka modulo k krne p 0,1,2,...k-1 tk aya thaa



//T.C : O(n^3)
//S.C : O(1)
class Solution {
    public int solve(int i, int j, int[] nums, int k) {
        long product = 1;
        for (int t = i; t <= j; t++) {
            product = (product * nums[t]) % k;
        }
        return (int) product;
    }

    public long[] resultArray(int[] nums, int k) {
        int n = nums.length;
        long[] result = new long[k];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int x = solve(i, j, nums, k);
                result[x]++;
            }
        }

        return result;
    }
}

//T.C : O(n^3)
//S.C : O(n^2) for memo - Causing MLE
class Solution {
    public int solve(int i, int j, int[] nums, int k, int[][] memo) {
        if (memo[i][j] != -1) return memo[i][j];

        if (i == j) {
            return memo[i][j] = nums[i] % k;
        }
        int prev = solve(i, j - 1, nums, k, memo);

        return memo[i][j] = (prev * (nums[j] % k)) % k;
    }

    public long[] resultArray(int[] nums, int k) {
        int n = nums.length;
        int[][] memo = new int[n][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        long[] result = new long[k];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int x = solve(i, j, nums, k, memo);
                result[x]++;
            }
        }

        return result;
    }
}

either u can use this or prefix sum approach with n^2 but both will give tle

means mjhe n ke usme dkhna thaa so i thought of somethinggg mjhe to bhamiyaaa subarray se lena dena hi ni tha mjhe to bss ye dkhna tha kitne total bn skte h
to m hrr element prr jauga and check kruga i idx tk kitne bnre h total subarrays with rem[0],rem[1],rem[2] if k=3 h
and then prev me store hogaa yee to jb m aage kruga i ko to rem*nums[i] mera new rem bnjaega and then usme m value dalduga ki bhaijiii ye valuee isme itni hori h

and at teh end jb sare pure array ke total bnjaege ki itne rem p itne count h then we store in result thats itt bhaijii

//kinda bottom up approach

class Solution {
    public long[] resultArray(int[] nums, int k) {
        int n=nums.length;
        long prev[]=new long[k];
        long res[]=new long[k];

        for(int i=0;i<n;i++){
            long curr[]=new long[k];

            int currRem=nums[i]%k;
            curr[currRem]++;

            for(int j=0;j<k;j++){
                int rem=(j*(nums[i]%k))%k;
                curr[rem]+=prev[j];
            }

            prev=curr;

            for(int j=0;j<k;j++){
            res[j]+=prev[j];
        }
        }

        

        return res;
        
    }
}
 */

/* lc 1658: min operations to reduce x to zero similar: lc 1432, lc 2479

i first thought to apply greedy logic but i wont give me optimum ans
class Solution {
    public int minOperations(int[] nums, int x) {
        int n=nums.length;
        int left=0;
        int right=n-1;
        int count=0;

        while(left<=right){
            if(x==0) return count;
            if(nums[left]>x && nums[right]>x) return -1;
            if(nums[left]>x){
                x-=nums[right];
                right--;
                count++;
            }
            else if(nums[right]>x){
                x-=nums[left];
                left++;
                count++;
            }else{
                if(nums[left]>=nums[right]){
                    x-=nums[left++];
                    count++;
                }else{
                    x-=nums[right--];
                    count++;
                }
            }
        }

        return -1;
    }
}

so dp needs to be used:
but isme b tle aegaaa as 3 state bnegi i,j,x aisaa kchhh

recursion code would be something like this :

class Solution {

    public int solve(int nums[], int i, int j, int x){
        if(x==0) return 0;
        if(x<0) return -1;
        int a=solve(nums,i+1,j,x-nums[i]);
        int b=solve(nums,i,j-1,x-nums[j]);
        if(a==-1 && b==-1) return -1;
        if(a==-1){
            return 1+b;
        }else if(b==-1){
            return 1+a;
        }

        return Math.min(1+a,1+b);

    }
    public int minOperations(int[] nums, int x) {
        return solve(nums,0,nums.length-1,x);
    }
}

nowww better approach:
bhaiii dusreee tarike se sochnaa pdegaa isko: if u are thinking ki left se lelu, right se lelu to msuhkil hogaa just think tjhe sum x bnaana h left and right subarray kaa vo b min length heinaa means left part would have
sum-x and yee length subarray ki bdii hogiii so now thinkinggg ki this can be solved with sliding windoww approach

lets try:

class Solution {
    public int minOperations(int[] nums, int x) {
        long sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }

        long needed=sum-x;
        if(needed<0) return -1;
        if(needed==0) return n;

        int ans=-1;
        long currSum=0;
        int left=0;

        for(int right=0;right<n;right++){
            currSum+=nums[right];
            while(left<=right && currSum>needed){
                currSum-=nums[left++];
            }
            if(currSum==needed){
                ans=Math.max(ans,right-left+1);
            }
        }

        return ans==-1?-1:n-ans;
    }
}

this is sliding window approach
if (currSum > needed) {
                currSum -= nums[left++];
            }
                could also usee thisss

mik bhaiya approach:
public int minOperations(int[] nums, int x) {
        int n = nums.length;
        int sum = 0;
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, -1);
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            mp.put(sum, i);
        }
        if (sum < x)
            return -1;
        int restSum = sum - x;
        int longest = Integer.MIN_VALUE;
        sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (mp.containsKey(sum - restSum)) {
                longest = Math.max(longest, i - mp.get(sum - restSum));
            }
        }
        return longest == Integer.MIN_VALUE ? -1 : n - longest;
    }
vahiii yrr hashmap valiii approach so both sorteddd


lc 1432:  

 */

/* lc 3551 min swaps to sort by digit sum

bhaiii isme tu direct to swap krega ni u need a reference so first sort the array new array bnaa and then linearly iterate krr....and logic ki u need ki iss jagah kya hota swap plus krdenaa and bss atleast ek to sahi position p hogaa hi vo krlenaa uskee bddd keep checking by changing in hashmap

class Solution {
    public int digitSum(int n){
        int sum=0;
        while(n!=0){
            sum+=n%10;
            n=n/10;
        }
        return sum;
    }

    public int minSwaps(int[] nums) {
        int n=nums.length;
        Integer arr[]=new Integer[n];

        for(int i=0;i<n;i++){ //making new array for checking
            arr[i]=nums[i];
        }

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        Arrays.sort(arr,(a,b)->{
            int x=digitSum(a);
            int y=digitSum(b);
            if(x==y){
                return a-b;
            }else{
                return x-y;
            }
        });

        int swap=0;

        for(int i=0;i<n;i++){
            if(arr[i]!=nums[i]){
                int expected=arr[i];
                int actual=nums[i];

                int idx=map.get(arr[i]);
                map.put(arr[i],i);
                map.put(nums[i],idx);

                nums[idx]=actual;
                nums[i]=expected;

                swap++;
            }
        }

        return swap;

    }
}
*/
