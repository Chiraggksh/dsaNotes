package dsaNotes.Arrays;
import java.util.*;

//random check for pushing

//2 SUM PROBLEM:
/*

arr=[2,6,5,8,11] and target=14

bhai dkh isme problems ki mainly 2 variety hoti h -> first one is ye btado bss ki 2 numbers possible h ya ni (yes/no)
                                                     second ki index dedo....numbers toh surely exist krte hi h

Brute: vahi sbhi elements lelo ek ek krke and then check kiska sum target k brabr h -> 0(n^2)
       i=0 to n and j=0 to n bhi krr skta h but ek btt bta agar shuru me hi phle ke elements check hgye h then why to check again previous
       so we can do j=i+1 to n this would reduce to some complexity


Better: bhaiii tarika to dkh accha h hashing me 0(n) complexity soch ki ksee krr skta h -> array leliaa agar and agar koi element h toh m hashmap me store krr skta hu and thus can check ki bcc target-element kya exist krta h?
        if krta h means yess possible h hi

        tc: 0(n*logn) -> depends on which map u using
        sc: 0(n)


        import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];

            // Check if needed partner exists
            if (map.containsKey(needed)) {
                return new int[] { map.get(needed), i };
            }

            // Store current value with index
            map.put(nums[i], i);
        }

        return new int[] {};  // no solution case (though LC guarantees one)
    }
}


OPtimal: this can be solved more better by using 2 ptr approach but vahi vaali btt isme ki sorted honi chahiee vo
         and agar sort krdiaa to indexes saare kho jayegee hm so whats the best approach?
         yehi sort krlo and indexes ka pair daldo and then sort kro but not optimal for other variety as spacee bdhega hiii

         public int[] twoSumSorted(int[] nums, int target) {
            int left = 0, right = nums.length - 1;

            while (left < right) { 
                int sum = nums[left] + nums[right];

                if (sum == target) {
                    return new int[]{nums[left], nums[right]};
                } 
                else if (sum < target) {
                    left++;
                } 
                else {
                    right--;
                }
            }

            return new int[]{};  // no pair found
        }


        if array sorted na ho toh:


    public int[] twoSumTwoPointer(int[] nums, int target) {
        int n = nums.length;

        // Pair = value + original index
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        // Sort pairs by value
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        int left = 0, right = n - 1;

        while (left < right) {
            int sum = arr[left][0] + arr[right][0];

            if (sum == target) {
                return new int[]{arr[left][1], arr[right][1]};   // return original indices
            } 
            else if (sum < target) {
                left++;
            } 
            else {
                right--;
            }
        }

        return new int[]{};
    }


    tc: 0(n) + 0(nlogn)
    sc:0(1) /0(n)

 
 */


//Sort an array of 0,1,2
/*
arr=[0,1,2,0,1,2,1,2,0,0,0,1]
inko sort krna h

brute: koi bhi sorting algo lgalo jse merge sort, quick sort ya something like that but usse complexity: 0(nlogn) and sc:0(n)
better: for(i=0 to n) we can have count0,count1 and count2 yaa fir hashmap mee store----> 0(n)
        and then loop from 0 to count0 ; i=count0 to count0+count1; i=count0+count1 to n ---------> 0(n)
        so overall it will be 0(2n) complexity

optimal: in 0(n) complexity?
will blow your mind: Dutch national flag algorithm (see diagram on register for rules) -> it revolves on 3 rules
                     [0 to low-1] -> 0
                     [low to mid-1] -> 1
                     [high+1 to n-1] -> 2 

    Bhai mzaa agyaa yrr yee approach seekhkee tooo bkcc wowww likee wowww : 
    dekh bhaiii saaf seedhi bttt laws ydd rkh bss 0 to low -1 hmesha 0 rhege
    low se mid -1 hmesha 1 rhege
    mid se high hmesha random rhegee (original array)
    and high+1 se n-1 tkkk 2 rhegee

    ab we start with array hmari jahaa mid=0 and high=n-1 right? isi prr low bhi 0 h and baaki sb sorted
    now if (arr[mid]==0) ---------> toh me swap krduga arr[mid],arr[low] {see register} and then low++ and mid++
           (arr[mid]==1) ---------> then no change already sorted h bss mid++;
           (arr[mid]==2) ---------> then swap arr[mid],arr[high] and then high--; wowww kyaaa mstt baatcheet hojaegiii dheere dheere sbb sort hota jaara h

    tc: 0(n) kyuki in any case araam se hrrr element hoga hi at the end 

           
*/

class SortColors {

    public void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

    }

    public void sortColors(int[] nums) {
        int mid=0;
        int high=nums.length-1;
        int low=mid;

        while(mid<=high){
            if(nums[mid]==0){
                swap(nums,mid,low);
                mid++;
                low++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                swap(nums,mid,high);
                high--;
            }
        }
        
    }
}


//count special triplets:
/*
bhai dkh A special triplet is defined as a triplet of indices (i, j, k) such that:

0 <= i < j < k < n, where n = nums.length
nums[i] == nums[j] * 2
nums[k] == nums[j] * 2
Return the total number of special triplets in the array.

Example 1:

Input: nums = [6,3,6]

Output: 1

Explanation:

The only special triplet is (i, j, k) = (0, 1, 2), where:

nums[0] = 6, nums[1] = 3, nums[2] = 6
nums[0] = nums[1] * 2 = 3 * 2 = 6
nums[2] = nums[1] * 2 = 3 * 2 = 6
Example 2:

Input: nums = [0,1,0,0]

Output: 1

Explanation:

The only special triplet is (i, j, k) = (0, 2, 3), where:

nums[0] = 0, nums[2] = 0, nums[3] = 0
nums[0] = nums[2] * 2 = 0 * 2 = 0
nums[3] = nums[2] * 2 = 0 * 2 = 0
Example 3:

Input: nums = [8,4,2,8,4]

Output: 2

Explanation:

There are exactly two special triplets:

(i, j, k) = (0, 1, 3)
nums[0] = 8, nums[1] = 4, nums[3] = 8
nums[0] = nums[1] * 2 = 4 * 2 = 8
nums[3] = nums[1] * 2 = 4 * 2 = 8
(i, j, k) = (1, 2, 4)
nums[1] = 4, nums[2] = 2, nums[4] = 4
nums[1] = nums[2] * 2 = 2 * 2 = 4
nums[4] = nums[2] * 2 = 2 * 2 = 4
 

so brute: m hrr element p check kru uske left and right if arr[i]*2 exists or not and then count++ but isse tc: 0(n^2) hojaegii

better: hashing-> hashmap me values store krlooo.....we just want numbers right so we can store frequencies ki left ki values to traverse krte krte pta chljaegi ki haa left me yee element h
                  right me kse kroge? hence we will traverse pehle hi and usko map me stored rkhegee so overall 0(2n)
                  as 2 passes lgenge hme code ko krne meinn

    code for this->

    class Solution {
    public int specialTriplets(int[] nums) {
        HashMap<Integer,Integer> left=new HashMap<>();
        HashMap<Integer,Integer> right=new HashMap<>();
        int n=nums.length;
        int result=0;

        for(int i=0;i<n;i++){
            right.put(nums[i],right.getOrDefault(nums[i],0)+1);
        }

        for(int i=0;i<n;i++){
            right.put(nums[i],right.getOrDefault(nums[i],0)-1);
            int cal=nums[i]*2;

            if(left.containsKey(cal) && right.containsKey(cal)){
                result+=left.get(cal) * right.get(cal); //multiply islie kyuki pairs ke combination bnte h janaab
            }

            left.put(nums[i],left.getOrDefault(nums[i],0)+1);
        }

        return result;
    }
}

now optimal approach: how we can reduce this 0(2n) to 0(n)?? this is one pass approach
         dekh saaf seedhi btt h mjhe sbse pehle ye to check krna hi hoga ki i,j ka koi pair bnskta h kya ni vo to vse bhi pta chal rha tha
         but here is this thing ki kyaa k ka koi pair h means soch ke dkh agar m element prr jaata rha -> valid_i mein elements store hore h like left array and for every element m check kru ki kya vo valid_j bnskta h kyaa
         means if valid_i mein nums[i]*2 exist krta ho jse hi exist krega toh m valid_j mein na value store rkhuga ki i<j ka pair to milchuka h
         valid_j mein uss number ki frequency store hojaegi jo valid_i se uthai jaegiii

         fir m aage future me check kruga ki kyaa vo element k bnskta h? -> kse check hoga agar maanle nums[i]/2 exist krta ho valid_j mein means i<j ka pair to tha hi mne k ka pair b dhundlia and then i can add it in result
         andd side by side apna valid valid_i bhi hota rhega ki j ka pair bhi chlta rheee

         lets code this:

         class Solution {
    public int specialTriplets(int[] nums) {
        HashMap<Integer,Integer> valid_i=new HashMap<>();
        HashMap<Integer,Integer> valid_j=new HashMap<>();
        int n=nums.length;
        int result=0;

        for(int i=0;i<n;i++){
            if(valid_i.containsKey(nums[i]*2)){
                valid_j.put(nums[i],valid_i.get(nums[i]*2));
            }

            if(valid_j.containsKey(nums[i]/2)){
                result+=valid_j.get(nums[i]/2);
            }

            valid_i.put(nums[i],valid_i.getOrDefault(nums[i],0)+1);
        }

        
        return result;
    }
}

                  
 */


//Majority Element
/*
arr di gyi h terko more than n/2 times jo element aaya h vo nikaalke denaa h : arr=[2,2,3,3,1,2,2] -> ans is 2

Brute -> for(i=0 to n) arr[i] ka linear search krow and count++ and if(count>n/2) then return arr[i]
         tc: 0(n^2) kahi na kahi isse better sochna h heinaa?


         //learn about hashing,time complexity, space complexity every concept around this:
         
Better -> vahi hashmap me frequence store krlo and then iterate over that hashmap to return the element jiska count zyada h good approach

        class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        for(Integer a: map.keySet()){
            if(map.get(a)>n/2){
                return a;
            }
        }
        return -1;
        
    }
}
    iski time complexity : 0(nlogn) //based on which map u using + 0(n)
    and sc: 0(n) for worst case

Optimal: how you can minimise the additional space complexity?
        Theres this beautiful algorithm bhaii to count the number of occurences ki maximum chahie?
        MOORES VOTING ALGORITHM!

        ye krti kyaa h ye simple 2 cheeze leti h element and its count, agar vo count dominate krr rha h to well and good lkin agar vo count dusre elements se dominate ni krr para means count kmm hoe jara h 
        so hm dusra element check krte h and find krte h end tk konsa element ni chuda means konsa element end tkk barkaraar rha
        and jb hme miljata h then we verify ki vo element schmee n/2 greater h naa

        verify kyu??
        consider this array: [7,7,5,7,5,1,5,7,5,5,7,7,5,5,5,5];
        consider first element 7 and now count ++ kro jb 7 mile and -- jb koi orr element ae
        agar manle end me [1,1,1,1] hota jo ki cut ni hota hm usko maanlete ki yehi maximum h but actually noiii vo sirf end me hi aaya h not in full array hence we need to verify


        tc: 0(n) if statting ki always majority element then no need to verify okay? agar might h to verify krloww

 */

class MooresVoting {
    public int majorityElement(int[] nums) {
        int element=0;
        int count=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(count==0){
                element=nums[i];
            }
            if(nums[i]==element){
                count++;
            }else{
                count--;
            }
        }

        int count1=0;

        for(int i=0;i<n;i++){
            if(nums[i]==element){count1++;}

        }   

        if(count1>n/2){
            return element;
        }

        return -1;
    }
}
 //Maximum subarray sum
 /*
 bhai simple h ek array di hui h we need to find subarray jiska sum maximum hoeee -> [-2,-3,4,-1,-2,1,5,-3];

 Brute: vahi purana brute force ka tarika -> 0(n^3) lgegi and maxSum initialise krna blkl loww se Integer.MIN_VALUE:
 Better: vahi ki k loop na use krke hum isko 0(n^2) tk lejaa skte h thats itt
 Optimal : kadanes algorithm bhaiiii 
           iska main funda dkh yee h ki maximum ko update krte jao and if sum gets <0 then discard that sum kyuki negative aage subarray me degrade hi krega it wont add any value to my maximum sum
           hence better yehi rhega ki phle hi discard krdow useyy

           hence tc: 0(n) and sc: 0(1) 
                class Solution {
                    public int maxSubArray(int[] arr) {
                        int sum=0;
                        int max=Integer.MIN_VALUE;

                        for(int i=0;i<arr.length;i++){
                            if(sum==0){start=i;} //for printing subarrays
                            sum+=arr[i];
                            if(sum>max){
                            max=sum;
                            ansStart=start; //for printing subarrays
                            ansEnd=i;
                            }
                            if(sum<0){sum=0;}
                        }
                        return max;

                        

                    }
                    
                }   
                    
                }


  */ 
 
//Rearrange array elements by sign
/*
array di hui h mix and equal number (n/2) of + and - elements you task ki alternatively bethana h positive and negative elements ko
arr=[3,1,-2,-5,2,-4] ye h array terii

Brute -> bhai saaf seedhi btt ki 2 array bnale 0(n/2) sc each and traverse krr whole array and positives jayege pos array me and negative jayege neg array me thats it
         then traverse krr whole array i=0 to n -----> arr[i*2]=pos[i]  
                                                       arr[2i+1]=neg[i]
         simple so overall tc: 0(n+n/2) and sc: 0(n)

Q-> can we remove extra space? no bcz chahie hi hoga space to store
how about we reduce it to 0(n)??

Optimal -> vahi bkc teri vali approach pos 0 se start and count+2 krna and negative b 1 se count+2 krna thats itt and apne ptr change krte rhoww

 */

class Arrange {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n];

        int pos=0;
        int neg=1;

        for(int i=0;i<n;i++){
            if(nums[i]>0){
                arr[pos]=nums[i];
                pos+=2;

            }else{
                arr[neg]=nums[i];
                neg+=2;

            }
        }

        return arr;
        
    }
}

//Alternate followup for above
/*
What if number of positives and negatives are not equal then how will u take care?
arr=[-1,2,3,4,-3,1]; ye h hmarii array and hme arrange krna h so the best we can do is fall back to brute force and then follow the pattern jitna jara h
for eg 2 arrays pos and neg hmne bnai and daali values-> jo small array h utna iterate krow for eg negative small thats itt
for(i=0 to neg.size)-> arr[2*i]=pos[i]
                       arr[2*i+1]=neg[i]
idx=2*neg.size;
then for left positive items u do for (int i=neg.size to pos.size)-> arr[idx]=pos[i]; idx++;

tc: 0(n) {for putting pos and neg array} + 0(n) for worst case agar sare hi positive ya sare hi negative hoe toh //leftovers me count honge kyuki
                                          else 0(n/2) if all equal
 */

//Buy and sell Stocks
/*
arr is given: [7,1,5,3,6,4] give the best time to buy and sell stocks in other words -> give me the maximum profit you can have in this 
soln: saaf seedhi baat bhai jb b selling day hoga tu uske previous day me minimum dkhega na ki left me minimum kitna h so simplee bsss minimum phle arr[0] ko maan and then 1 to n traverse krr and try ki minimum h konsaa
 */

class Stocks {
    public int maxProfit(int[] arr) {
       int min=arr[0];
       int profit=0;
       for(int i=1;i<arr.length;i++){
        int cost=arr[i]-min;
        profit=Math.max(profit,cost);
        min=Math.min(min,arr[i]);
       }


       return profit;
    }
}

//Next Permutation
/*
bhai terko array di gyi h u just need to find its next permutation in dictionary order
arr=[3,1,2] -> ka next hoga 3,2,1
if end one then fall back to first

Brute: bhai saaf seedhi btt ki generate kralo sare permutations, and then linear search ki kaha h vo element and then u can return the next index
       how to generate all permutations? watch the lecture 12-13
       tc: 0(n!*n)

Optimal: areee bhaii mza agyaa wowww jisne bhi socha ye tarikaa genwinn wayy
         aaja btata hu terko just learn about this:
         1) jb bhi permutation we try to have longest match possible jse 1,2,3 kaa next hogaa 1,3,2 -> means we are trying ki jitni lmbi sequence bnpae utni rkho
            how we can find it? ki kaha se check krna h ye? -> just find the breakpoint means koi aisa element jisme arr[i]<arr[i+1] iska mtlb ye hoga ki last se chale and minimum possible length ye hoskti h
            as aage toh sare sorted hi h, means chote hi honge even if i arrange them i need something jo ki bdi value ho
            so better find the breakpoint
        2) after you find the breakpoint, tu koshish krega ki aage vale elements me se jo sbse chota h and us element se bda h vo ajae taki u get just the next element not the element jo just next na ho right?
           so iterate form last and find number greater than element ---> last se islie kyuki chote se bde me sorted hoga vo already
        3) then after that u swap the elements then next elements shd be sorted from small to big right? -> so last se traverse krke element daldo and hence u can get the next permutation vala element wowwww

tc: 0(3n) thats itt 3 loop
 */

class NextPermutation {
     public void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public void reverse(int arr[],int i,int j){
        while(i<=j){
            swap(arr,i,j);
            i++;
            j--;
        }


    }

    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int idx=-1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                idx=i;
                break;
            }
        }
        if(idx==-1){
            reverse(nums,0,n-1);
            return;
            }

        for(int i=n-1;i>idx;i--){
            if(nums[i]>nums[idx]){
                swap(nums,i,idx);
                break;
            }
        }

        reverse(nums,idx+1,n-1);


        
    }
}
    
//number of smooth decent period of stock -> leetcode 2110
/*
You are given an integer array prices representing the daily price history of a stock, where prices[i] is the stock price on the ith day.

A smooth descent period of a stock consists of one or more contiguous days such that the price on each day is lower than the price on the preceding day by exactly 1. The first day of the period is exempted from this rule.

Return the number of smooth descent periods.

 

Example 1:

Input: prices = [3,2,1,4]
Output: 7
Explanation: There are 7 smooth descent periods:
[3], [2], [1], [4], [3,2], [2,1], and [3,2,1]
Note that a period with one day is a smooth descent period by the definition.
 */

class SmoothDescent {
    public long getDescentPeriods(int[] prices) {
        int count=1;
        long result=1;
        for(int j=1;j<prices.length;j++){
            if(prices[j-1]-prices[j]==1){
                count++;
            }
            else{
                count=1;
            }
            result+=count;
            
        }
        return result;
        
    }
}


//Leaders in an array
/*
arr given: [10,22,12,3,0,6] i have to find elements jinke right me usse bda element na ajae
for eg: 22,12,6 

Brute force: vahi 0(n^2) for(i=0 to n) mein j=i+1 to n tk jauga and check kruga if arr[j]>arr[i] then return leader=false;
             if(leader after loop)=true means no bigger so add that in list thats it
Optimal : bhai best tarikaa terko right me check krna h naa to loop kyu lgara h just have maximum stored somewhere and if maximum se bda h element means leader h saaf seedhi btt sorted

          int max=Integer.MIN_VALUE;
          for(i=n-1 to 1){
          if(arr[i]>max){
          ans.add(i);}
          max=Math.max(max,arr[i])
          }
 */

//Longest consequtive sequence
/*
arr[]={102,4,100,1,101,3,2,1,1};
find the longest sequence for eg: 1,2,3,4 exists 
and also 100,101,102 also exists so longest is 1,2,3,4 thats the ans

Brute: bhai vahi saf seedhi btt ek ek element lo and check kro while(linear search true hota jara h )-> count++ krte jao and longest me save krlo thats itt
      
        class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;

        int longest = 1;

        for (int i = 0; i < n; i++) {
            int current = nums[i];
            int count = 1;

            // Check for next consecutive numbers
            while (contains(nums, current + 1)) {
                current++;
                count++;
            }

            longest = Math.max(longest, count);
        }

        return longest;
    }

    // Linear search function
    private boolean contains(int[] nums, int target) {
        for (int num : nums) {
            if (num == target)
                return true;
        }
        return false;
    }
}


tc: 0(n^2) hogi time complexity iski

BEtter way: bhai ye bhi tarika acha h sort krlow array ko for eg: arr=[100,102,100,101,1014,3,2,3,2,1,1,1,2]
            sortedd: [1,1,1,2,2,2,3,3,4,100,100,101,101,102] this is sortedd 
            then we have 3 things : count, longest and lastMinimum so that can check if minimum utna h ya ni
            class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int longest=1;
        int count=1;
        int lastMin=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]-1==lastMin){
                count++;
                lastMin=nums[i];
            }
            else if(lastMin!=nums[i]){
                count=1;
                lastMin=nums[i];
            }
            longest=Math.max(longest,count);
        }

        return longest;
        
    }
} tc:0(nlogn) + 0(n) 
 if ye smjh ni aaya toh yee code dkh simple and sober

 public static int func(int arr[]){
        Arrays.sort(arr);
        int count=1;
        int longest=1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i+1]==arr[i]) continue;
            if(arr[i+1]==arr[i]+1){
                count++;
                longest=Math.max(longest,count);
                
            }else{
                count=1;
            }
        }
        return longest;
        
    }


Optimal: bhaiii ye bhi tarikaa accha h ki set me daldo phle elements for(i=0 to n check kro) if arr[i]-1 exists means optimal phle milega so leaveee and jse hi ni hota then aage check krte jao and count++ krte jao and then longest me add thats itt
         tc:  0(n) for checking in set + 0(longest only in minimum) == 0(2n) and 0(n) for adding in set ==0(3n)

 */
class LCS {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        
        int longest=1;


        for(Integer a: set){
            if(!set.contains(a-1)){
                int count=1;
                while(set.contains(a+1)){
                    count++;
                    a++;
                }

                longest=Math.max(longest,count);
            }
        }

        return longest;
    }
}


//set matrix zero
/*
m*n matrix di hui h ek element se sari rows and cols zero krdo uske jaha jaha zero h dhyaan rhe orr kch change ni hona chahiee
Input: matrix = [[1,1,1],[1,0,1],[1,1,1]]
Output: [[1,0,1],[0,0,0],[1,0,1]]

Input: matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]

Striver matrix: 1,1,1,1
                1,0,1,1
                1,1,0,1
                0,1,1,1

Brute force: dekh saaf seedhi btt puri array me traverse kro if arr[i][j]==0 then uske rows and cols p agar 1 h toh usko -1 krdo 2 function bnao mark row(i) and mark col(j) thats itt(0 islie ni kr rhe kyuki fir aage future me confuse krdega vo ki ye question ka dia hua zero h ya hmne zero bnaaya h)
so we will treat it as -1 and vahi jaha jaha zero h usko krdo change and then again traverse and change all -1 to 0  saaro ko simplee
tc: 0(n*m)* n+m (kyuki row and col mark) + 0(n*m) ==== somewhere to power cube

better: better dkh n^3 se n^2 tk leekee aana h right? so better we can do iss traverse and mark where where 0 aarha h -> row[] and col[] 2 array bnao and mark krdo unko whenever 0 comes
        then traverse again and check if row || col pe marked ho toh vo 0 bnega hi simpleee 
        tc: 0(n*m*2) and sc:0(n)+0(m) ye hogi teri space

tc ko zyada km ni kr paegaa can u reduce the space complexity?

class Solution {
    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        int row[]=new int[n];
        int col[]=new int[m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    row[i]=1;
                    col[j]=1;
                }
            }
        }

        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(row[i]==1||col[j]==1){
                    matrix[i][j]=0;

                }
            }
        }

        
        
    }
}

optimal solution: aree bkcc mzaa agya wowww tjhe extra space ni chahiee naa what if we take row0 and col0 as marker of your 0s and it wont change your matrix -> and row0 ka [0] element ka variable bnalo taki clashes na hoee elements mein
                  jahaa bhi zero h traverse krte vakt un col0 and row0 ko zero krdoonow hmne unko to zero krdiaa tha now next iteration me convert all the 1s to 0 who are marked and when u iterate again dont start from those numbers only kyuki bdl jaege numbers vo first start from endd 3*3 bchi hui ko mark kro and then start with row0 end se and then can traverse col0 kyuki row 0 depends on 0,0 and col 0 depends on that variable 
                  we dont want ki arr 0,0 change hojae phle so row0 ko change krlowwww thats itt
                  this would complete and this would be our thought process



 */

    class SetMatrixZero {
    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        int col0=1;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    if(j!=0){
                    matrix[0][j]=0;}
                    else{
                        col0=0;
                    }
                }
            }
        }

        
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[0][j]==0 || matrix[i][0]==0){
                    matrix[i][j]=0;
                }
                
                
            }
        }

        if(matrix[0][0]==0){
            for(int j=0;j<m;j++){
                matrix[0][j]=0;
            }
        }
        if(col0==0){
            for(int j=0;j<n;j++){
                matrix[j][0]=0;
            }

        }

        
        
    }
}

//Rotate a matrix
/*
rotate krni h matrix given to right
Input: matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]

Input: matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
Output: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]

brute force: hrr ek row ke elements lo and new matrix bnake usme uski positioning k sath daldo
             for(i=0 to n){
             for(j=0 to n){
             ans[j][(n-1)-i]=matrix[i][j];
             this will be our answer
             }}

tc: 0(n^2) and sc: 0(n^2) how can we minimise the space complexity?

optimal tarika: matrix di h na uska transpose krde and then transpose krke rows ko reverse krdee sort hojaegaa
               now how to trnspose? -> diagonal same rhege to right half ko swap krdo bss thats itt and then reverse
               kyuki hme same space me hi kaam krna h toh thoda dhyaan se observe krna pdega diagonal toh same hi rhege dkhh right?
               main iss baaki elements swap krne h taki unnecessary swap na hojae then we apply transpose on only one halff
               and then we just reverse
               

 */
class Rotate {
    
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<m;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }

        for(int i=0;i<n;i++){
            int start=0;
            int end=matrix[i].length-1;

            while(start<end){
                int temp=matrix[i][start];
                matrix[i][start]=matrix[i][end];
                matrix[i][end]=temp;

                start++;
                end--;
            }
        }
        
    }
}

//4 divisors: lc 1390 --> main to learn how to find divisors by sqrt method looping tc:0(n*root n)
class FourDivisors {

    public int helper(int a){
    int divisor=0;
    int sum=0;

    for(int i=1;i*i<=a;i++){
        if(a%i==0){
          int div=a/i;
          if(div==i){
            divisor++;  //to check if divisor same hi hogye honn
            sum+=i;
          }else{
            divisor+=2;
            sum+=div+i;
          }
          
        }
        if(divisor>4){return 0;}
        
    }
    return (divisor==4) ? sum:0;

    }


    public int sumFourDivisors(int[] nums) {
        int result=0;
        for(Integer a:nums){
            result+=helper(a);
        }
        return result;
        
    }
}

/*spiral traversal of matrix
prblem: n*m matrix h usko spiral way me krna h : isme ek hi solution h bss it will check your implementation skills and how clean you write

 */

class Spiral {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list=new ArrayList<>();

        int m=matrix.length;
        int n=matrix[0].length;

        int left=0;
        int right=n-1;
        int top=0;
        int bottom=m-1;
       
       //isme edge case yehi h ki if [1,2,3,4,5] row wise ya column wise ae to kse kroge hence add additional checks
        while(top<=bottom && left<=right){ //jab jab top piche hoga yaa left piche hoga means there are some elements that we need to add 
            for(int i=left;i<=right;i++){
                list.add(matrix[top][i]);
            }
            top++;
            for(int i=top;i<=bottom;i++ ){
                list.add(matrix[i][right]);
            }
            right--;
            if(top<=bottom){
            for(int i=right;i>=left;i--){
                list.add(matrix[bottom][i]);
            }}
            bottom--;
            if(left<=right){
            for(int i=bottom;i>=top;i--){
                list.add(matrix[i][left]);
            }}
            left++;
        }

        return list;
        
    }
}


/* find number of subarrays with sum k?
brute force: vahi n^2 loop like in max subarray thing: bss max mt lena bss count++ krlenaa thatss it tc:0n^2 and sc:0(1) 

better/optimal: ek bht sahi approach seekhi ki bhaii abhi tk m schrha tha ki prefix sum same concept and apna add krte jao counter but the thing is ki mkcc agar prefixsum-k jitne ho utne 2 subarrays ho to? means hme required 2 add hojaegee na
        jo meri approach h usme sare subarrays ni dega bss ad krdega thats itt so we need to think of some good approach jse eg deta hu

        consider array: [1,2,3,-1,1,1,1,4,2,-3] ab dkh agrr tu schrha ki prefix sum add hote rhega to soch agar same key ajati h map ki agar sum 3 already h to merko usme max length chahie thi islie ni cheda
        but isme to sari chahiee na hence we can take count of sums not their indexes as hme indexes ki zrurt hi ni
        so thats itt yehi approach h bhai mere

class SubarrayCount {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> countMap=new HashMap<>();
        countMap.put(0,1); //index store ni hoga so dont put -1 rather 1
        int sum=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int needed=sum-k;
            if(countMap.containsKey(needed)){
                count+=countMap.get(needed);

            }
            countMap.put(sum,countMap.getOrDefault(sum,0)+1);
        }

        return count;
        
    }
}

NOTE: if u thinking ki number of subarrays h apna sliding window lgaleta hu to vahi rukjaa....u shd know ki isme negatives value bhi h so vo fail krrjaegiii hence wont be worth itt

*/



