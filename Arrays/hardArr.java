package dsaNotes.Arrays;
import java.util.*;

//pascals triangle
/*

            1
          1   1
        1   2   1
      1   3   3   1
    1   4   6   4   1
  1   5  10  10   5   1
1   6  15  20  15   6   1

it is of the form this now 3 questions can be asked:
row x, col y pee konsa element h
nth row print krke dedo
ya fir pura pascals triangle till nth row dedo

1-> best tarika ye hota h yrr formula hota h iska ki nth row and rth col pe number hmesha (n-1)C(r-1) hota h = n!/((r!)*(n-r)!)
    so think like patterns do u need to do this? turns out this can be simplified as for eg 10C3=> 10*9*8/3*2*1
    so func(n,r) mein loop from i=0 to 3 -> res=res*(n-i); res=res/(i+1); isse simplify hojaegaa
    tc:0(r)

2-> to calculate whole row: 
    
    vahi approach bhai for (col=1 to n){
            print(nCr(n-1,c-1));
    } -----> isse iski tc: 0(n*r) karib

    how to better it?
    think of pattern every element for eg if u take 5th row: 1,5,10,10,5,1 to for every thing
    first me to aaya 1, second me hoga 1*(5)/1 .........5*(4)/2........prevAns*(3)/3 pattern numerator bdh rha h and denominator ghat rha h
    thats our approach to simplify it to 0(n) tc:
    
    ans=1;
    print(ans);
    for(i=1 to n){
      ans=ans*(n-i);
      ans=ans/i;
      print(ans);
    }


3 -> to print whole pascal triangle brute force u can think of is ki for (row=1 to n) nested me make temp list col=(1 to row)---> print nCr(row-1,col-1): isko temp list me dalo and then add krdo temp list ko ans mee after every col loop
    tc:  0(n*n*r) --> n^3 ke around

    to make it better?
    vahi purane vala approach ki 0(n) me row generate krdega and 0(n) for all rows toh total tc: 0(n^2) hojaegii good approach

 */

class Pascals {

    public List<Integer> generateRow(int row){
        List<Integer> temp=new ArrayList<>();
        temp.add(1);
        int ans=1;

        for(int i=1;i<row;i++){
            ans*=row-i;
            ans/=i;
            temp.add(ans);
        }

        return temp;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=1;i<=numRows;i++){
            List<Integer> temp=new ArrayList<>();
            temp=generateRow(i);
            ans.add(temp);
        }
        return ans;
        
    }
}


//majority element >n/3
/*
arr di hogi: [1,1,1,3,3,2,2,2] vo vo element dede jo n/3 se zyada are h here [1,2] ans

solun: at max ans will have 2 answers

so brute force: vahi bkc simple hrr ek element prr jao and check kroww kitni freq h
            new list array [2] size ki
            for (i=0 to n):
               if(list.size==0 || list[0]!=arr[i]):
                  count=0;
                  for(j=0 to n):
                     if(arr[j]==arr[i]){count++;}
                  if(count>n/3)--> list.add(arr[i])
                  if list.size==2--> break
            return list;

    so isme tc: 0(n^2) and sc:0(1)
    
better: vahi hashing ka tarika but a good variation isme bjae pehele traverse krke hashmap me store krow and then tum hashmap p traverse kroww keep a check
        if freq uski >n/3 hojati h means ans me add hoga hi so simple add krdoww
        tc:0(n) and sc:0(n) for hashmap so better kse krr sktee ho?

optimal: vahi h yrr moores voting algo but just with little checks so that dikkt na rhee
         hmne vahi logic liya h cancellation vala and if number element 1 ya element 2 ke braabrr h toh add hoga and if ni h toh dono me se -- hoga means different element cuts their domination
         and thats how we do and just check if aage tum new element1 ya element 2 lete ho toh check krlena ki vo element alternate element me na hoee

         and at the end just do a manual check ki vo element h bhi ya niii

         okay so revision krte vakt: i had a question like why are we -- from both whenever other element comes....now i got the intuition i was thinking in wrong direction but now i got it clear sbse pehele think for n/2
         in n/2 case bhai: jb bhi hum kehrhe h ek element will be greater than n/2 means uskaa count hmesha greater hoga than other element so we just do cutting numbers and seeing ki konsa esa element h jo bchrha h at the end and then we verify
         similarly like this in n/3: hmne dkha ki koi bhi size ki array ho n/3 greater than dkhna h toh means 2 hi element hoga jiska count greater than n/3 and baaki rest elements count would always be less than n/3 toh hum jse hi dusra element aata h toh sbme se kaat dete h and if ni aata toh ++ krdete h uss element se
         by this way we are able to find the 2 major elements bs dhyaan rhe dono element must be different vrna pura logic khrbb hojaegaa

         tc:0(2n) lgegi isme 0(n) for checking as well islie
*/

class MooresOptimised {
    public List<Integer> majorityElement(int[] nums) {
        int el1=0,el2=0;
        int cnt1=0,cnt2=0;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(cnt1==0 && nums[i]!=el2){
                el1=nums[i];
                cnt1=1;
            }
            else if(cnt2==0 && nums[i]!=el1){
                el2=nums[i];
                cnt2=1;
            }
            else if(nums[i]==el1){cnt1++;}
            else if(nums[i]==el2){cnt2++;}
            else{
                cnt1--;
                cnt2--;
            }
        }

        List<Integer> ans=new ArrayList<>();
        cnt1=0;
        cnt2=0;

        for(int i=0;i<n;i++){
            if(nums[i]==el1){cnt1++;}
            else if(nums[i]==el2){cnt2++;}
        }
        
        int mm=(n/3)+1;
        if(cnt1>=mm){ans.add(el1);}
        if(cnt2>=mm){ans.add(el2);}

        return ans;


        
    }
}

//3 sum
/*
bhai array di gyi hui h = [-1,0,1,2,-1,-4] inme se all unique triplets nikaalke do such that sum is 0 and i!=j!=k aisa hona chahiee wokyy and ye bhi dhyaan rkhna ki number repeat naa horha ho jse 1,-1,0 ho toh 0,1,-1 na hojaee aisa kchh so indexes and numbers ka dhyaan rkhna h?

Brute force: triplets nikaal le all possible and then vo return krde jiska sum 0 aarha ho
question iss how to get the triplets? thought process ---> [a,b,c,d] then form all the pairs first with a,b,c -> a,b,d -> a,c,d ye 3 bnege ese ek ek element p jake triplets bna

bhaiii vhi logiccc for(i=0 to n) : 
                     for(j=i+1 to n):
                       for(k=j+1 to n):
                          if(arr[i]+arr[j]+arr[k]==0){list me add}
and for unique u can sort them and then can store in sets isse pta krna bht aasan hoga

public static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueTriplets = new HashSet<>();
        int n = nums.length;

        // Ensure all indices are different: i < j < k
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {

                    if (nums[i] + nums[j] + nums[k] == 0) {

                        // Create triplet
                        List<Integer> triplet = Arrays.asList(
                                nums[i], nums[j], nums[k]
                        );

                        // Sort to maintain order & uniqueness
                        Collections.sort(triplet);

                        // Set ensures no duplicate triplets
                        uniqueTriplets.add(triplet);
                    }
                }
            }
        }

        return new ArrayList<>(uniqueTriplets);
    }
iski time complexity time limit exceed: 0(n^3 * log n for set) and sorting is just for 3 elements so add good as constant
sc: (2*no of triplets)

better: bhaiii n^3 se kamm me ana h na n^2 krna h so k loop htade how can we? saaf seedhi btt third element hoga -(arr[i]+arr[j]) ye dhundna h right?
        this we can store in hashmap and check krr skte h ki vo element exist krta h ya ni if krta h to triplet me add krdw

        public static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            // HashSet for the current i
            HashSet<Integer> seen = new HashSet<>();

            for (int j = i + 1; j < n; j++) {

                int third = -(nums[i] + nums[j]);

                // Check if third element exists
                if (seen.contains(third)) {

                    List<Integer> triplet = Arrays.asList(
                            nums[i], nums[j], third
                    );

                    // Sort to avoid duplicates
                    Collections.sort(triplet);

                    result.add(triplet);
                }

                // Add current element to set
                seen.add(nums[j]);
            }
        }

        return new ArrayList<>(result);
    }
tc:0(n^2) * O(logn)
sc: 0(n) for hashset seen + 0(2* no of triplets) : array and set apna


optimal: set zyada space lera tha so simple h sorted krleee array ko now here is 3 pointer approach!
        listen clearly --> hm shanti se sort krte h array ko  -1,0,1,2,1,-4 --> -4,-1,0,1,1,2 ye h new array kyuki isse hmare unique triplets nikl aaege...abhi tk set use krr rhe thee na janaab ab set ki zroort ni pdegii huihui
        now i is fixed at 0 and j =i+1 and k=arr[n-1] and then we calculate if i+j+k=0 then add it in result, j us element se ni bnega so even if same element ho change and find new element.....until j<k
        why are we moving i, j and k vala intuition?: as dkh agar -2 se sare triplets mil chuke h toh dobara -2 p jake same triplets hi niklege right? u need somewhat different from first position hence we did continue
        and in left and right vala while loop islie kyuki agar left agya h to i need somewhat different than left and right ki alg hii aaeee....hence dono ko move kiaa hmne
        and similarly same process applied for i=0 to n 

        (full diagram in register for array : [-2,-2,-2,-1,-1,-1,0,0,0,2,2,2,2]) see that

        there fore tc: nlogn + n*n (dono loop mngaake)
        sc:0(no of triplets)


 */

 class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1]){continue;}
            int j=i+1;
            int k=n-1;

            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum<0){j++;}
                else if(sum>0){k--;}
                else{
                    List<Integer> temp=Arrays.asList(nums[i],nums[j],nums[k]);
                    ans.add(temp);
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1]){j++;}
                    while(j<k && nums[k]==nums[k+1]){k--;}
                }

            }
        }

        return ans;
        
        
    }
}

//4 sum same problem
/*
[1,0,-1,0,-2,2] can have ans: [-2,-1,1,2]....[-2,0,0,2]....[-1,0,0,1] h hmaara ans bs index alg alg hone chaahie

brute vahi same: as before i,j,k,l loop so tc:0(n^4) and sc:0(nof quads)*2

better: hashset vala logic lgao: array me kyu ni dkhre seedha hashset me kyu dkhre h bcz taaki duplicates naa aajae hmare ans mee ans soch if array me search krega and k p vo value h to index kse dkhega ki alg alg h vo taken element
        hence take only that element that is already visited means that is not part of other 3 elements i,j,k

        tc:0(n^3) * 0(log(no of elements))
        sc: 0(n) + 0(no of quads *2)

optimised: same approach ab i,j ko fix krle and k and l 2 ptr ki trhh kaam krege simpelll

note: koshish rkho ki sum me long long rkhoww 

tc: 0(n^3) sc:0(no of quads) but using just to use it


*/

class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1]){continue;}
            for(int j=i+1;j<n;j++){
                if(j>i+1 && nums[j]==nums[j-1]){continue;}

                int k=j+1;
                int l=n-1;

                while(k<l){
                    long sum=nums[i]+nums[j];
                    sum+=nums[k];
                    sum+=nums[l];

                    if(sum<target){
                        k++;

                    }
                    else if (sum>target){l--;}
                    else{
                        List<Integer> temp=Arrays.asList(nums[i],nums[j],nums[k],nums[l]);
                        ans.add(temp);
                        k++;
                        l--;

                        while(k<l && nums[k]==nums[k-1]){k++;}
                        while(k<l && nums[l]==nums[l+1]){l--;}
                    }
                }
            }
        }

        return ans;
        
    }
}

/* largest subarray with 0 sum
largest btana h bhai assume array: [1,-1,3,2,-2,-8,1,7,10,23] ye h so we need to find max sum 0
either fall to brute approach: 0(n^2) or 0(n^3) aisa kch
or use hashing concept: same vahi approach or if any other variation dikhau to ye h

map bnaya, sum=0, maxi=0
for(i=0 to n){
sum+=arr[i];
if(sum==0){maxi=i+1};
else{
    if(map.get(sum)!=null){then max add krdoww: i-get}
    else{map.put(sum,i)}
    }
}
thats it essentially same approach


 */

/* count subarrays with xor as k
bhai subarrays btani h with xor k aae for eg: arr=[4,2,2,6,4] ab isme total 4 subarrays: [4,2] [6] [2,2,6] [4,2,2,6,4] yee hoga 
4,2 kse? because 100^010 = 110 gives 6 

brute: vahi same approach 0N^2 and n^3 tk bhi jaa skta h 
better b yehi tha now what will be optimal?

optimal best way h vahi hashing ka tarika lgaoo bhai: jse usme prefix sum rkhrhe the isme tjhe prefix xor rkhna h and now think for eg 0 to n tk xor h xr and hme dkhna h ki konsa subarray ka xor k h
so we can do xr^k and if koi milta h means vo subarray possible h
bhaiii bhtt easy h are lala jse prefix sum lera thaa naa vse hi tunee xor lena h hrr array kaa now tu 0 se ek position k tk phochgyaa uske sare elements ka xor hoga lets say xr= x (first element) ^ k(all elements except first in that subarray) manta h?
okay soo jse hi tune ye kiaa double ^k and ^k krdee so u can do xr^k and if yee hashmap me miljataa h means kaam bngyaa mkccc terko tera element milgyaa ni?

why xr^k because we know x(subarray start) ^k (if exists)=xr so XOR k both sides ---> x^k^k=xr^k -----> x=xr^k thats whyy

tc:0(nlogn ) depend on map and sc:0(n) thats itt
 */

class XORsubCount {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1); //index store ni hoga so dont put -1 rather 1
        int xor=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            xor=xor^nums[i];
        
            if(map.containsKey(xor^k)){
                count+=map.get(xor^k);

            }
            map.put(xor,map.getOrDefault(xor,0)+1);
        }

        return count;
        
    }
}

/* overlapping subintervals
bhai subintervals die honge unko overlap me krke total intervals btane h
for eg (1,3) (2,6) (8,9) (9,11) (8,10) (2,4) (15,18) (16,17) yee to h hmaree subintervals noww:

inka anss hoga (1,6) (8,11) (15,18)

dkh brute force ka way: just sort the arrays and if arr[i][0] equal hojate h then sort by [i][1] jse hi sorted ajate h to kaam sorted
ek current array le int curr[]=interval[0] and then from i=1 to n: 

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
                list.add(current);
                current=intervals[i];
            }
            

        }
        list.add(current);

        return list.toArray(new int [list.size()][]);
        
    }
}

aisa kch sochskte h tc:0(nlogn) + 0(n) kehskte h

striver vala tha approach ki 0(2n) lera tha ki every element prr jao and start,end update krow: after updating u can and then check if(list.size!=0 && end<=backarr[1])
 */

/* merge 2 sorted arrays without using extra space:
arr1=[1,3,5,7] and arr2=[0,2,6,8,9]

ans kya hoga iska? 0,1,2,3,5,6,7,8,9 ye hoga right so shuffle them in such a way ki sorted way me arr1 and arr2 ajaeee

first approach : use extra space: same as merge function and then again traverse the array and store in arr1 and arr2 thats it

public static int[] merge(int[] a, int[] b) {
        int n = a.length;
        int m = b.length;

        int result[] = new int[n + m];

        int i = 0, j = 0, k = 0;

        // Merge while both arrays have elements
        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        // Copy remaining elements of a
        while (i < n) {
            result[k++] = a[i++];
        }

        // Copy remaining elements of b
        while (j < m) {
            result[k++] = b[j++];
        }

        //to put in the given arrays:
        for(i=0 to m+n){
        if(i<n){arr1[i]=temp[i]}
        else{
            arr2[i-n]=temp[i];
            }
        }
    }
} 

this will be brute force with tc: 0((2)n+m) and sc will be 0(n+m)

optimal: to get rid of the extra space

way1: bhai ye vala b best h dkhhh 2 arrays h naa first array pr ek pointer rkhde to the last and ek pointer rkhde to the first of second array and then compare: if left<=right then toh sahi h mtlb positioning if ni h toh swap krdooo and apna left-- hoga and right++ hoga
      and agar positioning ek ki bhi sahi ati h means ab aage no need as left side sare chote honge and right side sare bde hi honge as already sorted
      so ab tk hmne kya kia sare elements jo jo hone chahie the particular arrays me vo leliaa: and now rest work is sort both of the arrays mstt baatcheet doneee :))

      so left=n-1 and right=0
      while(left>=0 && right<m){
      if(arr1[left]>arr2[right]){
      swap both; left--; right++;}
      else{
        break;
        }
      }

      sort arr1
      sort arr2 

      tc: while loop chlega min(n,m) as jitna min hoga utna hi to compare hoga so nlogn + m logm
      sc:0(1)


way2: shell sort ka method h gap method vo lenge hm bhaii isme kchni krna bht pyara concept h sbse pehle n+m lo and then n+m divided by 2 ka ceil version leloo: vo tumhara gap hoga
      then start left with 0 and right with left+gap and compare kro jse krre the agar ni h toh swap krdo bss jse hi one of the pointers (for sure right) out of the bounds chle jaata h then stop and start again
      then again gap nikalo byy gap/2 krke and ceil version lo and then left right jb tkkk tmhraraaa gap ek brr 1 naa ajaeee thats itt:
      fir sbb correct version milegaaa u can check it yourself: [1,3,5,7] and [0,2,6,8,9] ye check krnaa

      now code it up: //modulo vala jo tune socha h naa usko code krke dkhio and check krio if u are thinking in right direction or where u are lacking okay?

      code krdooo

      function swapIfGreater(arr1,arr2,n,m){
      if(arr1[n]>arr2[m]){swap both}
      }

      f(arr1,arr2,n,m){
      int len=n+m;
      int gap=(len/2)+(len%2);

      while(gap>0){
      int left=0;
      int right=left+gap;

      while(right<len){
      //arr1 and arr2
      if(left<n && right>=n){
      swapIfGreater(arr1,arr2,left,right-n)
      }

      //arr2 and arr2
      elseif(left>=n){
      swapIfGreater(arr2,arr2,left-n,right-n);
      }
      

      //arr1 and arr1
      else{
        swapIfGreater(arr1,arr1,left,right)
        }


      left++;
      right++;

      }

      if(gap==1){break;}
      gap=gap/2 + gap%2;

      }
      }


      tc: gap=len/2 then /2 etc etc so log2(len) * O(n+m)

ek isme ek leetcode variation h bhaiii genwinn one ki array1 me extra elements die hue h to accomodate: lc 88

Example 1:

Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.


class Solution {
    
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int end=m-1;
        int start=0;
        int idx=m;

        if(m==0){
            for(int i=0;i<n;i++){
                nums1[i]=nums2[i];
            }
            
        }

        while(end>=0 && start<n){
            if(nums1[end]>nums2[start]){
                int temp=nums1[end];
                nums1[end]=nums2[start];
                nums1[idx++]=temp;     
            }else{
                nums1[idx++]=nums2[start];
                
            }
            start++;
            end--;
        }
        
    }
}

ye theek tha butt bhaii isme mjhe again sort krna pdjaegaa hence better approach would bee this below




yee rha examplee so i did :
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1;int j=n-1;int k=m+n-1;

        while((i>=0) && (j>=0)){
            if(nums1[i]>nums2[j]){
                nums1[k--]=nums1[i--];
            }
            else{
                nums1[k--]=nums2[j--];
            }
        }
        while(i>=0){
            nums1[k--]=nums1[i--];
        }
        while(j>=0){
            nums1[k--]=nums2[j--];
        }

        
    }
} reverse merging thats good one 

 */

/* find the missing and repeating number

arr di hui h for eg: [4,3,6,2,1,1] so missing number: 5 and repeating is 1 and given that array number would be 1 to n unique

extreme brute force kya hoskta h ? bhai vhi ki 1 to n tkk check kro agar number hota h to count ++ krdo ---- and if count==2 so repeating and if count 0 so missing thatsitt

for(i=1 to n){
count=0;
for(j=0 to n-1){
if(arr[j]==i){
count++;
}
}

if(count==0){missing number=i;}
elseif(count==2){repeating number=i;}
}


if(repeating && missing !=-1){break;}


tc: 0(n^2) and sc=0(1)


better one to reduce tc?
by using the concept of hash array : 

int arr[]=new int[n+1];
for(i=o to n){arr[a[i]]++;}

for(i=0 to arr){
if(arr[i]==0){missing=i;}
elseif(arr[i]==2){repeating=i;}

if both!=-1:::: break...
}

return {repeating,missing};



tc:0(2n) and sc:0(n) ye hoga


2 optimal solution:
mathematical solution and XOR methoddd....

1) sum vala tarikaa: bhai best h ye bhi usi problem ki variation hi manle kykii: dkhh sbse pehle jo arr h uske elements ka sum lele and subtract krde with n(n+1)/2 se koi negative me number aega righttt
                     so we can say ki if we consider x as repeating and y as missing so it would be x-y= that number??
                      
                     ab bss hme ek equation orr chahiee so aisa krleee elements ka square or lele (of whole array) ....so x^2-y^2= number which iss
                     x+y equation bnke aegi which will be number/x-y.....jo hme pta hi h

                     so we have 2 equations : x+y and x-y so we find the element value x and y so simple sum itt up and 2x aegi so divide by 2...
                     now you have got the x value and u can get the y value as well so sorted baatcheet

                     code krke dikhauga but first tc:0(n) and sc hogi 0(1)


    codE: 
    class Solution {
    public int[] findTwoElement(int arr[], int n) {
        
        long S = (long)n * (n + 1) / 2;
        long P = (long)n * (n + 1) * (2 * n + 1) / 6;
        
        long sum = 0;
        long sqSum = 0;
        
        for(int num : arr){
            sum += num;
            sqSum += (long)num * num;
        }
        
        long diff = S - sum;           // M - R
        long sqDiff = P - sqSum;       // M² - R²
        
        long sumMR = sqDiff / diff;    // M + R
        
        long missing = (diff + sumMR) / 2;
        long repeating = missing - diff;
        
        return new int[]{(int)repeating, (int)missing};
    }
}

now 2nd optimal solution:

2) XOR method: [4,3,6,2,1,1] n=6
dkh mere bhai sare elements lee arr ke and uske elements ke xor ^ total xor from 1 to n:::: isse ek number aega jo ki hoga xor of repeating^missing right?
in this case it will be 1^5 which will be 4 ......now what u do is find the least bit just 1 bit (will be different at 1 bit minimum if 2 different number ) that tells that dono number ki bit yahaa different h...jo ki hogi hi hogii as numbers are different....as this is 100 (4) so bit is 2.....how to find? first go from right bss hrr ek bit ka and krde 1 ke sath jse hi 1 aaya means that is 1 vrna ni 0 h voo simpell
iska mtlb ye h bhaii jis bit prr answer vale me 1 aara h toh hum kehskte h naa ki usme numbers alg honge so right se bss vahi dkhnaa h thats itt

ab iska logic ye h bhaiii ki agar m xor operator kr rha hu, 1^5 ka and changed bit 2 se h so this means changed bit pe ek 1 hoga and ek 0 hoga ye toh sure hi h
so what we do hum dkhte h from all those arr elements and elements from 1 to 6 kon konse elements kis category ko belong krte h isse ye hoga ki hmare repeating and missing one will be differentiated and hm aram se number nikaal skte h ki konsa h missing and repeating h 
jse hi hmpe 0 and 1 ki category agyi (made byy ki hrr number from arr and mainarr uski 2nd bit ki kya value h) so we know ki baaki elements toh even times aegeee bss missing or repeating hi hoga jo 1 nd 3 brr aare h means odd times: so what we can do ki dono categories (0 and 1 bit) ka xor lelo and then u can check ki kon konse number h

abhi hme bss number mile h ye ni pta chla ki konsa missing h and konsa repeating h so now: 1 agya jse to apni array me verify krlo ki 1 twice aara h naa so sortedd bss ye repating h or dusra missing

MAIN SUMMARY: hmne arr jo di thi and 1,2,3,4,5,6 jo actual array hoti hmne uska xor kia and turns out it is repeating^missing so hmne vo bit dhundi jisse hum dono ko differentiate krrskte h ki alg alg aae taki result aa pae as we just noticed ki
              dono ka occurence odd h so xor krege to maybe result aa pae so simply we differentiated and then found xor and verified the solution thats it

code:

f(int nums[]){
int xor=0;

for(int i=0;i<n;i++){
    xor=xor^arr[i];
    xor=xor^(i+1); //xor toh end me krna hi penda to abhi hi krdooow
}

//to find the bit from right hum ye krrskte h ki bhaii 1 ka left shift krta reh agar value 0 hi ari h means nhi h agar 0 ni aai means h 
int bitNo=0;
while(1){
   if((xor & 1<<bitNo !=0){break;}
   else{bitNo++;}

}

int zero=0;
int one=0;
for(int i=0 to n){
    
    //part of 1 club
    if((arr[i]& 1<<bitNo)!=0){
        one=one^arr[i];
      
    }else{//part of 0 club 
        zero=zero^arr[i];
        }
   
}
 
//xor hme bhaiii actual array elements ka bhi krna h naa isliee
for(i = 1 to n){
same logic lgaoo upar valaa
}

then count=0;
for(int i=0 to n){
if(arr[i]==zero){count++;}
}

if(count==2){return {zero,one}};
else{return {one,zero}}
}


thats itt: u can change number= xor & ~(xor-1) : this generated a number wuth 1 at differentiating bit
tc:  0(4n) and sc:0(1)

 */

/* count inversions in an array: 

arr=[5,3,2,4,1] terko pairs dene h unka count bss jo ki such thatarr[i]> arr[j] aisa hona chahiee where i<j
isme total 8 honge: 53, 52, 54, 51, 32, 31, 21, 41

brute: normal n^2 vala loop i =0 to n and j=i+1 to n and then arr[i]>arr[j] then count++
tc:0(n^2) AND SC:0(1)

if another concept
ek scenario lio to understand this optimal solution:

suppose if 2 sorted arrays h terpe --> [2,3,5,6] and [2,2,4,4,8] so how can we find pairs in this?? 
ek to normal brute force lga skte h ki ek ek array 1 p jake pure array 2 p traverse krr rhe h and pairs check krr rhe h or either use sorted array ka faydaa

left ptr and right ptr and arr1 and arr2 and then check arr[left]>arr[right] agar h toh bht bdhiaa vo bda h to arr 1 k aage sare bhi bde hi honge soo jitne aage elements h utna count++ krdeee
and apna right aage bdhaade.....agar chota h toh left aage bdhadeee bss ese sare count aajaegeee

dry run for this: 2 se chala left check kiaa koi bda ni h so left++
                  3 check kia as 3 big so count+=3 (3,5,6)
                  now right++ hua and 2 aya dobara so again count+=3 (3,5,6) then right++ and huaa 4 as 3<4 so 3 aage bdhaa and 5 agya
                  as 5 big so count+=2 (5,6) and then again rightt++ -> count+=2 --> 5<8, 6<8 so exhaustedd
                  hence we got count full
                  
how did we come to this approach :: dekh bhai simple btt brute se toh krdiaa solve but the thing is we wanted ki kam time me hojae so ydd aaya this comparison agar sorted arrays me hoti naa toh bht asan hoajtiii -> so simple sorted ki baat ai to merge sort lgadooo
now how can we use this in finding pairs for this concept?
so we can do merge sort and apply this same algorithm there: merge sort ka pura function same rehna chahiee as tbhi hi work krr paegaa vsee wont be able to 

for eg: [5,3,2,4,1]: baat ta jaega ek ek element na hojae jb tk and then count bhi krega plus merge bhi kregaa tmharaa code--- so for eg arr1 and arr2 sorted hongi means unke beech me jitne bhi pairs possible the vo mil chuke h hmee in lower merge tree thats it
tc: 0(nlogn) whatever merge sort takes and sc:0(n) thats ittt

 */

class CountInversion{
    public int merge(int arr[], int low,int mid,int high){
        int left=low;
        int right=mid+1;
        int temp[]=new int[(high-low)+1];
        int k=0;
        int count=0;

        while(left<=mid && right<=high){
            if(arr[left]<=arr[right]){
                temp[k++]=arr[left++];
            }else{
                //means right is smaller
                count+=(mid-left)+1;
                temp[k++]=arr[right++];
            }


        }

        while(left<=mid){
            temp[k++]=arr[left++];
        }
        while(right<=high){
            temp[k++]=arr[right++];
        }

        for(int i=0;i<temp.length;i++){
            arr[i+low]=temp[i];
        }

        return count;
    }

    public int mergeSort(int arr[],int low,int high){
        if(low>=high){return 0 ;}
        int count=0;
        int mid = low + (high - low) / 2;
        count+= mergeSort(arr, low, mid);
        count+= mergeSort(arr,mid+1,high);
        count+= merge(arr,low,mid,high);

        return count;
    }
}

/* Reverse pairs:
bhai kchni h arr di gyi h terko : [40,25,19,12,9,6,2] ab terkoo ismee pair bnanee h and such that arr[i]>2*arr[j] ye hona chahieee.....
total aegee 15 vahi same like brute force 0(n^2) and sc0(1)

now think from the perspective of countINversion
sorted arrr di gyi h [6,13,21,25] and [1,2,3,4,4,5,9,11,13] thatsss ittt now how will youuu

tu *2 vlaa logic sochra h thats good do it in your wayy test case mee but the thing is it will disturb the logic of merge sort which is greater than 1 thing hence wont work

milgya test case first consider [2,3,4] and [1,5] agar tu merge vale function s jaega to dhyaan rkh bhaii terko sort bhi krne h elements vo kse krega? 
2 and 1 me compare huaa to 1 chlagya temp me and right++ hgya but think ki 1 could have actually formed pairs with 4 and 3 as well lkin ni bnaa paaya hence as striver said with this logic u will miss out on a lot of things
so how can we make it work?? ki agar ek se hgyaa to aage vaalo se bhi hojaegaaa we cant compare with left so we do it with rightt

normal logic iss ki 2 ptr approach ko variation me dalde 
consider=[ 6,13,21,25] and [1,2,3,4,4,5,9,11,13] abb 6 ke elements dkh ki right me kon konse element bnaskta h : 1,2 bnskta h then traverse to right from that point only kyuki aage vale elements vse bhi bnaegeee....so aage check krr
         and 0 se add krdio simple as that......

         dry run (might wrong): dekh bhaiii sbse phle 1 check kiaa as 1*2<6 so right++ hua and same 2 me bhi right ++ huaa and 3 prr ake rukgyaa hence count+=2
         then left hua ++ and 6 changed to 13.....now 3 se check (not from 1 kyuki vo toh vse bhi pair me aegaa hi naa)....so hmne check kiaa and 3,4,4,5 tkk chla hence count+=(2 purane vala + 4 new vla)
         then 13 se agya left 21 p and then again from right 9 then again count+=puri length which is 7 so(7+6=13) then 25 and again 11 hua to +8 which is 23 sortedd maamla and jse hi hmara left ya right out of bound gya to loop ended

         so merge sort and merge jse kaam krr rha h use vse hi krne do and rest ek logic orr lgadee jo ki teraaa ye compute krdega ki count kitna arah h
         ek edge case [6,9] and [2] hota to merge vaala kse krta normal merge to chlega but function me 2 forms pair with 6 and then hme dono ka check krna hoga even if right pointer is away from 2 dhyaan rkhio ye btt
         like for eveery element of left hme pairs bnanee h dhyaan rkhio

tc:0(logn * n(merge vala) but this function mee same merge thing krre h and as optimise 0(n1+n2) this is the complexity) -> 0(2nlogn)
 */

class ReversePairs {

    public void merge(int arr[], int low,int mid,int high){
        int left=low;
        int right=mid+1;
        int temp[]=new int[(high-low)+1];
        int k=0;

        while(left<=mid && right<=high){
            if(arr[left]<=arr[right]){
                temp[k++]=arr[left++];
            }else{
                temp[k++]=arr[right++];
            }


        }

        while(left<=mid){
            temp[k++]=arr[left++];
        }
        while(right<=high){
            temp[k++]=arr[right++];
        }

        for(int i=0;i<temp.length;i++){
            arr[i+low]=temp[i];
        }
    }

    public int countPairs(int arr[],int low,int mid,int high){
        int right=mid+1;
        int count=0;
        for(int left=low;left<=mid;left++){
            while(right<=high && (long)arr[left] > 2L * arr[right]){
                right++;
            }
            count+=right-(mid+1);
        }
        return count;
    }

    public int mergeSort(int arr[],int low,int high){
        if(low>=high){return 0 ;}
        int count=0;
        int mid = low + (high - low) / 2;
        count+= mergeSort(arr, low, mid);
        count+= mergeSort(arr,mid+1,high);
        count+= countPairs(arr,low,mid,high);
        merge(arr,low,mid,high);

        return count;
    }

    public int reversePairs(int[] nums) {
        return mergeSort(nums,0,nums.length-1);
        
        
    }
}


/* maximum product subarray
arr di gyi h usme subarray ka maximum product jo hoskta h vo dena h bss for eg: [2,3,-2,4] ye array h isme max product will be 6

brute: normal i,j,k loop lgaloo and apna product leloo bss and max me daal lo thats it tc:0(n^3) and also n^2 tk lejaa skte h hum

optimal: bhai 2 approach h ek intuitive observation based and ek h kadanes algo so go for intuitive onee

observation kya kehti h bhai agarrr sare positives h tohh sortedd maamla h sabhi elements ka product dedo and if even negatives h toh bhi mstt chl jaegaa kaam
dikkt tb ati h jb odd number of negatives ho - tab kya kroge: tb bhaii mjhe max laane k liee ek negative ko htana h rightt ab swal ata h konsa htauu and konsa dkhu andd kesi shape bnri h array ki ksee subarray bnri h kyuki at the end lena to hme contiguous part hi h array ka

ek htauga to ek side bnegi prefix and ek side bnegi suffix its quite obvious bhaii ki ek negative hatne ke baad array hmari 2 parts me batjaegi now answer lies in ki max mjhe konse part me milskta h right?

ek edge case orr bhulgya what if 0 vale elements hote to? toh bhaii 0 ko htake jitne bhi subarrays hore h unka maxx legaa tu jsee phle lera thaa as ans to unhi me se aaega as subarrays cant have 0 in their answers

so overall approach yee h bhaii once u go from front and once you go from end: dono mee se calculate kroww ajaegaa jwbb and edge case if zero aata h to product 1 krdo simpleee

ndd ye sb ek hi loop me chl skte h bhaiji
so to sum up hm pura array traverse krege and then product krte rhege and max me store krte rhege but ye bhi hoskta h ki dusra part me max number ho
so we do prefixproduct and suffixproduct and keep on updating values

tc:0(n) sc:0(1) much much better than thisss
 */

class maxProduct {
    public int product(int[] nums) {
        int prefix=1;
        int suffix=1;
        int n=nums.length;
        int max=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            if(prefix==0){prefix=1;}
            if(suffix==0){suffix=1;}

            prefix=prefix*nums[i];
            suffix=suffix*nums[n-i-1];

            max=Math.max(max,Math.max(prefix,suffix));

            
        } 

        return max;
    }
}