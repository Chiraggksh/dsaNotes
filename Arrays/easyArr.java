package dsaNotes.Arrays;
import java.util.*;

//ARRAYS
// vahi yrr arrays mtlb contiguous memory allocation and bcz we are dealing with arrays so dhyaan rkh isme same datatype hi hoga -> ya to sare integers ya fir sare chars, ya string
//if main me array define krte ho to garbage value vrna globally toh 0 value
// globally i can make 10^7 and main me 10^6 ki size meinn

//Largest element in the array:
/*
Dekh saaf seedhi baat brute force agar dkhe toh hmari array me integers h simple si baat h sort krdo and sort krne ke baad last element nikaal lo -> this will take around 0(nlogn)
If i want to optimise this i can use -> take arr[0] is maximum then loop through array and if max<arr[i] then max=arr[i] then return max simpleee -> 0(n)
 */


//Second largest element in array without sorting
 /*
BRUTE (sorting)-> kch ni array jo dee rkhi h usko sort kro (nlogn) and then second last element prr check kro agar uske aage vala samee h toh ni vrna thats the ans

so can say after sorting toh mtlb isme bhi worst case me (agar largest ke same hoga) hm pura traverse krege hence 0(n) -> total is : 0(nlogn) + 0(n)


BETTER (using 2 pass)-> isme ek kaam kro jse hmne phle vaaale me kia tha usi code se largest nikaal lo and then again vahi loop chlao with condition if max<arr[i] && arr[i]!=firstLargest -> then only change
isse terko pura traverse krke second largest element miljaega 0(2n)

OPTIMISED (using 1 pass)-> vahi bcc pure loop me check kro and largest ko maanlo arr[0] and smallest for the time be -1 jse hi largest change hoga means vo number ab second largest hojayga and if vo largest se chota h toh check again kahi second largest se toh bdaa ni h naa bss -> 0(n)
 */

//code
class SecondLargest {
    public int getSecondLargest(int[] arr) {
        // code here
        int firstLargest=arr[0];  //first largest
        int secondLargest=-1;    //second largest
        
        for(int i=1;i<arr.length;i++){
            if(arr[i]>firstLargest){
                secondLargest=firstLargest;
                firstLargest=arr[i];
            }
            else{
                if(arr[i]>secondLargest && arr[i]!=firstLargest){  //ye important h as this is our edge case man and ye bhi check krr ki aage jake agar fl ke equal koi aajata h toh vo sl change na krle kyuki vo same hi hojae bss equality me edge case check krna hotaa h
                    
                    secondLargest=arr[i];
                }
            }
        }
        
        return secondLargest;
    }
}
//second smallest bhi same hi rhga bss usko initialise -1 se naa krio dimaag lga max se initialise krle kyuki converge hme minimum p krna h so sorted sbb


//CHECK IF THE ARRAY IS SORTED
/*
vahi loop through the array agar arr[i+1] < arr[i] -> then kehdio false;
 */

//Remove duplicates in place of sorted array
/*

First Appraoch :- Bhai duplicates ki jaha bhi baat ajae simple si baat h set use krege toh u can use that 
for(i=0 to n){set.add(arr[i])} (n)->>> and then after traverse on all set elements and arr[i++]=set(a) therefore- total time complexity: 0(nlogn) + 0(n)

Optimised Approach :- 
2 ptr approach lga skte h
ki bhai i and j jaata reh agar arr[i]!=arr[j] toh m keh skta hu alg hi number h so i can add it by j pointer and i hmara iterate krta rhega
 
 */


//isme unique numbers ka count bhi generate krke dena h
 class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        int j=0;
        int count=1;  //purane vala element bhi count kroww ki ek element toh already in the array h naa brother
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[j]){
                nums[++j]=nums[i];
                count++;
            }
        }
        return count;
        
    }
}


//Rotate array by K places
/*
LEFT ROTATE BY 1 place -
bhai saaf seedhi baat h rotate left krna mtlb first element last jayga to loop chala from (1 to i<n) : where arr[i-1]=arr[i] and after loop arr[n-1]=arr[0] simple sorteddd therefore 0(n) time complexity
and 0(n) space complexity as array has been used in the process

LEFT ROTATE BY k place-
vahi same uper vala logic ki i=k se start krr and i chlega n-1 tk and arr[i-k]=arr[i] isse rotate ke first elements aajayegee hhmaree pss

for eg: [1,2,3,4,5,6,7] -> rotate by 3 -> [4,5,6,7,1,2,3]
        so after this logic we can say it will be i-k so [4,5,6,7] ab aage kse kre so we can store those first elements in a temporary array or list
        and iterate krke we can add that like for(i=n-k;i<n;i++) //kyuki ab jb sare elements agyee h toh isi index se toh shuru hoga we can say
        arr[i]= temp[i-(n-k)] thats a w approach 

        therefore, total time complexity: 0(d) for pushing into temporary array
                                          0(n-d) for starting ans
                                          0(d) for last ans array hence total we can say 0(n+d)
        extra space-> 0(d)

What if interviewer puche ki how can you do in 0(1) extra space tb kse kroge?
OPTIMAL TAREEKA?
bhai gaand faad tarikaa h yee toh beshhetsttt dkhhh sbse phle reverse krr array from 1 to k-1 -> 3,2,1
                                         now reverse the second part which is from k to n-1 -> 7,6,5,4
                                         now jse hi reverse hojae we can reverse the whole ans now and get the actual ans
                                         [3,2,1,7,6,5,4] -> [4,5,6,7,1,2,3] this is the answer we are waiting for huihuihui
HERE time complexity will become 0(2n)

//rotate left smjhgyaa naa ab rotate right ka code lele or enzoi krr
rotate right me ek cheez seekhi i can do 

class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        int temp[]=new int[k];

        for(int i=n-k;i<n;i++){
            temp[(i-(n-k))]=nums[i];
        }
        for(int i=n-k-1;i>=0;i--){ //reverse coding is beshht kyuki vse kroge toh actual values lost hoajegiii
            nums[i+k]=nums[i];
        }
        for(int i=0;i<k;i++){
            nums[i]=temp[i];
        }
    }
}


and optimal one: 
class Solution {

    public void reverse(int arr[],int start, int end){
        while(start<end){ 
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
    }
    
    public void rotate(int[] arr, int k) {
        
        int n=arr.length;
        k=k%n;
        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);

        
    }
}

 */



class RotateBetter {
    public void rotate(int[] arr, int k) {
        
        int n=arr.length;
        k=n-(k%n); //this is must bhaii ye edge case bhulgya tha tuuu here big numbers agar ajae ya same rotate horha ho toh kse check krega hence this
        int temp[]=new int[k];

        //this loop is for adding shuru ke elements in temporary
        for(int i=0;i<k;i++){  
            temp[i]=arr[i];
        }
        
        //ye mere after rotation jo starting elements honge na unko le ayegaa fas fas tarike se
        for(int i=k;i<n;i++){  
            arr[i-k]=arr[i];
        }

        //ye un starting elements jo store kie the hmne vo laake dedega
        for(int i=0;i<k;i++){ 
            arr[i+(n-k)]=temp[i];
        }
    }
}

class RotateOptimal {

    public void reverse(int arr[],int start, int end){
        while(start<=end){ //yehi tarikaa best h bcc vo vala logic mt lgadio ki end se traverse krke start me add krne vala gnda chudega as value keep on changing
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++; //ye naa bhuljanaa 
            end--;
        }
    }
    
    public void rotate(int[] arr, int k) {
        
        int n=arr.length;
        k=n-(k%n); //ya toh m left me convert krke kr skta hu or either i can use other approach : first reverse the arr and then reverse 0 to k-1 and then k to n usse b same jwab aegaa ;-)
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);


        
    }
}

//MOVE ZEROES TO THE END
/*

arr=[1,0,2,3,2,0,0,4,5,1] -> [1,2,3,2,4,5,1,0,0,0] me change krna h

Brute:-> bhai saaf seedhi baat h pure array p traverse krr and non zero numbers ko temp array me store krle 0(n) and then array start me vo dalde and baaki bchi jagah 0 put krde bs
         hence tc: 0(n)(for finding non zero and adding) +0(x) (for adding non zero to start) + 0(n-x) (for adding left as zero) -> so we can say overall tc= 0(2n)
         sc : 0(n) hoskta h koi zero ho hi naa hence this

Optimal :-> use 2 pointer approach without storing in a new array and bss work sorted

 */

 //code for 2 ptr with tc: 0(n)

 //dekh iscode ki complexity zyada h 
 class ZeroesPass1 {
    public void moveZeroes(int[] arr) {
        int j=0;
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[j++]=arr[i];
            }

        }
        for(int i=j;i<n;i++){
            arr[i]=0;
        }
        
    }
}

//to minimise tc more we can do one thing ki jaha bhi zero aae usko aage vale i jaha number aae usse swap krdo that will be much better
class ZeroesPass2 {

    public void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public void moveZeroes(int[] arr) {

        int j=-1;
        
        for(int i=0;i<arr.length;i++){
         if(arr[i]==0){
            j=i;
            break;
         }
                   
     }
       if(j==-1){return;}
        for(int i=j+1;i<arr.length;i++){
            if(arr[i]!=0){
                swap(arr,i,j);
                j++;
            }
            
        }
            
        }
    }


//code for rotated and sorted check : https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/
/* yee jo mne likhaa h vo to khre optimal h code lets see orr brute approaches kon konsi hosktii h 

bhaii sbse brute with tc:0(n^2) and sc:0(n) ki ek ek krkee 0 to n sare rotations check krr and then loop chlaake dkhhh see ki kyaa krr sktaa h tuu
class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;

        int[] sorted = new int[n];

        for (int r = 0; r < n; r++) {

            int idx = 0;
            for (int i = r; i < n; i++) {
                sorted[idx] = nums[i];
                idx++;
            }

            for (int i = 0; i < r; i++) {
                sorted[idx] = nums[i];
                idx++;
            }

            // check if sorted;
            boolean isSorted = true;
            for (int i = 0; i < n - 1; i++) {
                if (sorted[i] > sorted[i + 1]) {
                    isSorted = false;
                    break;
                }
            }

            if (isSorted) {
                return true;
            }
        }

        return false;
    }
}

approach 2: sort krlee array ko  and then isko ek base array maan and then r =0 to n again check krr ki koi element break to ni krra naa if ni krra to sorted baatcheeet h vrnaaa nii

class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        for (int r = 0; r < n; r++) {
            boolean isSorted = true;
            for (int i = 0; i < n; i++) {
                if (sorted[i] != nums[(i + r) % n]) {
                    isSorted = false;
                    break;
                }
            }

            if (isSorted) {
                return true;
            }
        }

        return false;
    }
}
 */
class SortedCheck {
   
    public boolean check(int[] nums) {
        boolean breakPoint=false;
        int n=nums.length; 
        
        for(int i=0;i<nums.length;i++){   //best question h bhaiii isme last vaala bhi to check krega janaab first vaale see hence think logically 
            if(nums[i]>nums[(i+1)%n]){
                if(breakPoint){return false;}
                else{
                    breakPoint=true;
                    continue;
                }
            }



        }
        return true;
        
        
    }
}

//Linear search to terko pta hi h -> normal loop and keep on searching target equals
//first occurence (start from first occurence), last occurence (start from last) and all occurence (store all in array)

//Union of 2 sorted arrays
/*
Bhai question h ki 2 arrays h 1->[1,1,2,3,4,5]
                              2->[2,3,4,4,5,6]
                              If i want its union toh ans would be :- [1,2,3,4,5,6] this will be ans full of all unique elements
Brute force approach :
Yehi bhai unique chahie first array me jake set me daal (nlogn) then dusre array me same kaam kr (nlogn) and then set p traverse krke dede value ->(n1+n2)
space complexity: 0(n1+n2) : for our set and 0(n1+n2) for array to store new

Optimal: 2 ptr approach : jb bhi sorted naam ajae naa then think ki 2 ptr approach ksee lga skta h 
isme vahi merge sort me merge function jo lgate h na vmro vahi logic lgega bss thats it -> tc: 0(n1+n2) and sc:0(n1+n2)
 */

class Union {
    public static ArrayList<Integer> findUnion(int a[], int b[]) {
        // code here
        int n1=a.length;
        int n2=b.length;
        
        ArrayList<Integer> list=new ArrayList<>();
        
        int i=0;
        int j=0;
        
        while(i<n1 && j<n2){
            if(a[i]<=b[j]){
                if(list.size()==0 || list.get(list.size()-1)!=a[i]){
                    list.add(a[i]);
                }
                i++;
            }else{
                if(list.size()==0 || list.get(list.size()-1)!=b[j]){
                    list.add(b[j]);
                }
                j++;
                
            }
        }
        
        while(i<n1){
            if(list.size()==0 || list.get(list.size()-1)!=a[i]){
                    list.add(a[i]);
                }
                i++;
            
        }
        while(j<n2){
            if(list.size()==0 || list.get(list.size()-1)!=b[j]){
                    list.add(b[j]);
                }
                j++;
            
        }
        return list;
    }
}

//Intersection of 2 sorted arrays:
/*
Problem ye kehri h janaab ki corresponding match hona chahie pairs ka even same hoskti h: 
eg: arr1=[1,2,2,3,3,4,5,6] and arr2=[2,3,3,5,6,6,7] -> inka ans intersection se aana chahie : [2,3,3,5,6]

BRUTE : brute way would be ek ek element uthao from array 1 and usko check kro in array 2 -> if exists toh visited mark krdo (taaki bdd me naa include krdo) and list me add krdo 
tc: 0(n1*n2) and sc:0(n2)

optimal: means vahi 2 ptr as sorted h tohh dimaag lga: tc:0(chotu array) haan worst case me 0(n1+n2) hoskti h ki phle i bdhrha h kbhi j bdh rha h ek ek alternatively thats it
 */

class Intersection {
    public ArrayList<Integer> intersection(int arr1[], int arr2[]) {
        // code here
        int n1=arr1.length;
        int n2=arr2.length;
        
        int i=0;
        int j=0;
        
        ArrayList<Integer> list=new ArrayList<>();
        
        while(i<n1 && j<n2){
            if(arr1[i]==arr2[j]){
                list.add(arr1[i]);
                i++;
                j++;
                
            }else{
                if(arr1[i]<arr2[j]){i++;}
                else{
                    j++;
                }
            }
        }
        
        return list;
    }
}

//FIND MISSING NUMBER
/*
terko n dia jaega and an array from 1 to n-1 sizee ka means uss me ek element missing h terko vahi dhundna h for eg n=4 and arr=[1,2,4] so missing element is 3

BRUTE : vahi ki check from 0 to n-1 if linear search krke element ni milta means vahi missing tha and return kradoo
         tc: 0(n^2) sc: 0(1)
        
         for(int i = 0; i <= n; i++){
            boolean flag = false;

            for(int j = 0; j < n; j++){
                if(arr[j] == i){
                    flag = true;
                    break;
                }
            }

            if(!flag){
                return i;
            }
        }


BETTER : hash array ka use krr skte h ki bhai dkhh -> array declare krle [n+1] size ki then iterate from 0 to n-1 and hash[arr[i]]=1;
         means we have marked all those indexes jo jo array me ae h then again loop and jonsa 0 h means vo element ni tha so return that index
         we could also use set and hashmaps for this purpose
         now tc: 0(2n) and sc: 0(n)

how we can reduce space complexity?
OPTIMAL: now here is this beautiful concept dhyaan se smjhio we can use 2 things :- sum and xor
    
1) sum : saaf seedhi btt h n(n+1)/2 krke sum nikaalde jo natural numbers ka hota h and then iterate over the array and find sum of those elements
         at the end do sumNatural-sumArray -> isse terko tera missing element miljaegaa
         tc: 0(n) but isme ye h agar manle n=10^5 hojae to bcc natural number ka sum nikaalne me hi overflow hojaegaaa therefore we use XOR operation

2) xor: concept ye kehta h ki xor with the same number gives always 0 and xor of number with 0 gives numberitself
        means 1 xor 1 = 0
              3 xor 3= 0
              4 xor 0 = 4
        toh hum yee krskte h 1 to n ka xor nikaalo and then array vale elements ka xor nikaalo and then in dono ka xor krdo baaki elements jitne bhi honge xor hooke kat jaegee and then we will be getting rest element only
        isse overflow ni hoga 10^5 hi rhegaaa

Input: nums = [3,0,1]

Output: 2

 */

class MissingNumber {
    public int missingNumber(int[] nums) {
        int xor1=0;
        int xor2=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            xor2=xor2^nums[i];
            xor1=xor1^i; //as starting from 0
        }
        xor1=xor1^n;
        return xor1^xor2;
        
    }
}


//chintistart
//Maximum consequtive ones
/*
nothing much array me 1s kittni brr aare h consequtively bss ye dkhna h simple approach
[1,1,0,1,1,1,0,1,1]
 */

class MaxOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
                max=Math.max(max,count);
            }else{
                count=0;
            }
        }

        return max;
        
    }
}

//Find element that appears once?
/*
[1,1,2,3,3,8,8] -> ans is 2
dekh mere bhai ek element btana h to optimal tarika yehi h xor operation se sbka xor krdee mkcc sb 0 hojaegaa fir jo aakhiri bchaa vahi tera anss huihuihui

but interviewer ko acche se btane ke liee aise krr skta h

Brute : ek ek element pkdenge and uska linear search krke counter rkhege if(count==1) means vo ek hi brr h so vahi number return krdo
        tc: 0(n^2) and sc:0(1)

Better: better vahi bhai hash array ka concept lga skta hu ki bcc sbse pehle loop me max element find kro (0(n)) then hash array bnake usme hash[max+1] krke element ko add kro
        0(n) iska bhi and then again loop krow and check jiska bhi count =1 ajae vahi return krdo 0(n) -> total tc: 0(3n) and sc: 0(max) depends on input kya di h hme

        now question: can hash array be used in this? what if lmbe integers hoteee long 10^7,10^9 me tb kyaa krta so you can use hashmap<long,int>

Optimal: simple si baat h xor operator krdo and jo bcha vahi mera number hoga -> 0(n)
 */

class OnesHashmap {
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Find the number that appears once
        for (int num : map.keySet()) {
            if (map.get(num) == 1) {
                return num;
            }
        }

        return -1; // Should not happen for valid input
    }
}

//tc: 0(n/2+1) -> for looping in hashmap and 0(nlogm) for putting into hashmap and traversing in array
//sc: 0(n/2+1)

class OnesXor {
    public int singleNumber(int[] nums) {
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor=xor^nums[i];
        }
        
        return xor;
    }
}

//Longest subarray with sum k [positives]

/*
subarray mtlb hota h contiguous part of an array -> jse [2,3,4] in [1,2,3,4,5] as thy are continuous 
baaki alg alg hon to subsequence bhi boldete h unhee

array=[1,2,3,1,1,1,1,4,2,3] if sum =3 find the longest subarray and return its length ki itni length hogii

Brute force: vahi bkcc sare subarrays ka sum calculate krr and then keep on checking can go from 0(n^3) -> if u keep on k loop and calculate sum again
             or just can focus on 0(n^2)

            //function for this brute force
            int longestSubarray(int[] arr, int k) {
            int n = arr.length;
            int maxLen = 0;

            for (int i = 0; i < n; i++) {
                int sum = 0;
                for (int j = i; j < n; j++) {
                    sum += arr[j];
                    if (sum == k) {
                        maxLen = Math.max(maxLen, j - i + 1);
                    }
                        //sum>k ka logic naa hi lgao to behtrr h kyuki possibility is ki aage jake negative numbers aane ke baad sum deduce hojae huihuihui
                }
            }
            return maxLen;
        }
            
Better : Hashing ka concept -> prefix sum krr skte h bhaii jse array ke 0 to sum btara ho kitna hua so if beech me koi subarray chahie ho toh there must be prefixSum-k=diff (agar diff kahi aaya h means beech me subarray exists and thus we can find the index)
         thats itt bss yehi concept h iskaa

         //function for hashing
         import java.util.*;

class Solution {
    public int longestSubarray(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0;
        int maxLen = 0;

        // Store prefix sum = 0 at index -1
        map.put(0, -1);

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            // Check if prefixSum - k existed before
            if (map.containsKey(prefixSum - k)) {
                int len = i - map.get(prefixSum - k);
                maxLen = Math.max(maxLen, len);
            }

            // Store prefixSum only if it doesn't exist (to keep earliest index)
            if (!map.containsKey(prefixSum)) { -> ye best edge case h jb0 elements bhi honge so yess cutee edge case
                map.put(prefixSum, i);
            }
        }

        return maxLen;
    }
}

but ye naa unhi elements prr chlega jisme positives honge -> what if manle kch elements 0 ho toh kya chlega? yes this given code will work
amd tbh yee positives+negatives elements me tohh orr mst chlegaa -> usme toh optimal h janaab huihuihui lets dryrun from our end
tc: 0(n*logn) sc:0(n)

Optimal: used when asked to enhance space complexity acche vali from 0(n) to 0(1)
         but if arrays me positives and zeroes hi h bss not negatives so we can use 2 ptrs approach what exactly is that?
         simple si btt h keep on moving forward (see register for dryrun) and after moving forward jb tk sum kmm h to aage hi bdho - if it gets equal note down krow and agar sum bdh rha h
         toh piche se kaat te chalo ki dkh yee vali subarray me hona ni h sum aage (as bdhega hi ya constant reh skta h) so we can do one thing ki ab dusri sub array me check kre agar sum zyada h
         toh keep until sum is less or equal and then note again thats the main concept so pretty approachh

         eg: [1,2,3,1,1,1,1,3,3] k=6
         ab dkh first -> [1,2,3] -> k=6 ayaa so maxlen update hojaegi to 3
         then            [1,2,3,1] -> sum bdha so new subarray check by trimming : [2,3,1] again sum 6 then notes
         ese 2 ptr rhege see the diagram on registerr

         public int longestSubarraySlidingWindow(int[] nums, int k) {
                int left = 0, sum = 0, maxLen = 0;

                for (int right = 0; right < nums.length; right++) {
                    sum += nums[right];

                    // shrink window if sum exceeds k
                    while (left <= right && sum > k) {
                        sum -= nums[left];
                        left++;
                    }

                    // check when sum = k
                    if (sum == k) {
                        maxLen = Math.max(maxLen, right - left + 1);
                    }
                }

                return maxLen;
            }

tc: o(n^2) lgri hogi ki 2 while loop h but actually nott -> isme 0(2n) kyuki pehli bttt inner while loop hrr element ke lie ni chlrha and the step it is taking is actually so low
    so overall keh skte h ki iski complexity o(n) hogi therefore, 0(2n)
sc: 0(1)


 */

//plusone-lc66
/*array me +1 krke dena h keep in mind corner cases jb 9 hojaega yaa jb 99 hojaega then how do u solve those cases */

class PlusOne {
    public int[] plusOne(int[] digits) {
        int i=digits.length-1;
        int len=digits.length;

        while(i>=0){
            if(digits[i]!=9){
                digits[i]+=1;
                return digits;
            }

            digits[i]=0;
            i--;
        }

        int arr[]=new int[len+1]; //yee acha tarikaa h bhaii yee terko looping ke fundamentals strong kra rha h good approach
        arr[0]=1;
        return arr;
        
    }
}

//N repeated element in size 2n array: lc 961
class Nrepeated {
    public int repeatedNTimes(int[] nums) {
        for(int i=2;i<nums.length;i++){
            if(nums[i]==nums[i-1]|| nums[i]==nums[i-2]){
                return nums[i];
            }
        }
        return nums[0]; //good edge case to check
    }
}