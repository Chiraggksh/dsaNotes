package dsaNotes.Arrays;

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

            while (left <= right) {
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

Brute -> arr[i] ka linear search krow and count++ and if(count>n/2) then return arr[i]
         tc: 0(n^2) kahi na kahi isse better sochna h heinaa?


         //learn about hashing,time complexity, space complexity every concept around this:
         

 */