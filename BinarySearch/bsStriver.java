
/* INTRODUCTION:

searching algo in limited search spacee ek hoti h linear search....
binary search is alww on sortedd thingsss....likee ap logic lgake split and trim and keep on doing that

bs used when: wherever search space is sorted

 public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } 
            else if (arr[mid] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }

        return -1; // Target not found
    }


recursive implementation:

public static int binarySearch(int[] arr, int left, int right, int target) {

        // Base case: element not found
        if (left > right) {
            return -1;
        }

        int mid = left + (right - left) / 2;

        // Element found
        if (arr[mid] == target) {
            return mid;
        }

        // Search in right half
        if (arr[mid] < target) {
            return binarySearch(arr, mid + 1, right, target);
        }

        // Search in left half
        return binarySearch(arr, left, mid - 1, target);
    }

what will be its time complexity?
n/2...n/2...n/2 hoee jara h (overall) so tc log2(n)


overflow case?: imagine koi aisa eg ho like dictionary search space is 0 to int max...aisa bhi hoskta ki low and high as intmax hojaeee and low+high/2 krooo to int max+int max to overflow hojaegaaa
to mid ko eseee kia krooo...low+(high-low)/2 yaa fir bhaii another option long variable me lgaooo

 */

/* implement lower bound and upper bound

lower bound mtlb bhaii ki find that smallest idx in search space wheree arr[i]>=target

int lowerBound(int[] arr, int target) {
        // code here
        int n=arr.length;
        int low=0;
        int high=n-1;
        
        while(low<=high){
            int mid=low+(high-low)/2;
            
            if(arr[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        
        return low;
    }
}

i did this orr u could have done this way ki ans lelia with apna initialised n value and then binary search lgaii and jse jse >= ara to ans change krtee chleee
orr fir apna mid-1 krtee jaooo and end me return ans;

public int lowerBound(int[] arr, int x) {
        int low = 0;                  // Start index
        int high = arr.length - 1;    // End index
        int ans = arr.length;         // Default value if not found

        while (low <= high) {
            int mid = (low + high) / 2;  // Find mid index

            if (arr[mid] >= x) {
                ans = mid;            // Store possible answer
                high = mid - 1;       // Move left
            } else {
                low = mid + 1;        // Move right
            }
        }
        return ans;  // Return the lower bound index
    }

striver approach
tc: 0(logn)

upper bound: smallest idx same but > x not >=x yee hota h logic how will u

 int upperBound(int[] arr, int target) {
        // code here
        int n=arr.length;
        int low=0;
        int high=n-1;
        
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]<=target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return low;
    }

this will be its appraoch.....striver me >= to > change krloww bss thats itt hojaegaaa

search insert position lc 35:

public int searchInsert(int[] nums, int target) {
        int n=nums.length;
        int low=0;
        int high=n-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return low;
    }

floor and ceil in array:

floor--> largest number in array <=x
ceil --> smallest number in array >=x

public int findFloor(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] <= x) {
                ans = arr[mid];     // Potential floor
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans; //or just return high
    }

public int findCeil(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] >= x) {
                ans = arr[mid];     // Potential ceil
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans; //return low
    }

thats itt bhamiyaa hojaegaa apkaa anss issee
 */

/* lc 34 : first and last occurence in an array

0(n) mee 2 variabless leeskta h

but binary search algo...
i did using recursive appraoch

class Solution {
    public int[] binarySearch(int low, int high, int target, int nums[]){
            if(low>high) return new int[]{-1,-1};
            int mid=low+(high-low)/2;
            if(nums[mid]<target){
                return binarySearch(mid+1,high,target,nums);
            }else if(nums[mid]>target){
                return binarySearch(low,mid-1,target,nums);
            }else{
            
                int left[]=binarySearch(low,mid-1,target,nums);
                int right[]=binarySearch(mid+1,high,target,nums);
                int first=left[0]==-1?mid:left[0];
                int last=right[1]==-1?mid:right[1];
                return new int[]{first,last};

            }        
    }
    public int[] searchRange(int[] nums, int target) {
        return binarySearch(0,nums.length-1,target,nums);
    }
}

but this was the error: Lines 11-12: The code performs two recursive calls when the target is found, which can lead to O(n) time complexity in cases where all elements are the target.

optimal: are bhaii terko equal ans chahiee heinaa...like arr[mid] k brabrr how would u? simple si btt h just return lower bound (<=target) and upper bound(>target)-1 ke smallest idxx
isse hojaegaaa...but some edge cases
hoskta h ki lb and ub -1,-1
lb -1 and ub x, or lb x ub -1, or both some valuee

or ki lb==ub hojaee jb ==target naa mile

code for lb and ub concept

public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
    
        int x=lowerBound(nums,target);
        int y=upperBound(nums,target);
        
        if(n==0 || x==n || nums[x]!=target) return new int[]{-1,-1};
        return new int[]{x,y-1};
        
    }


ANOTHER APPROACH : i thought ki ceil and floor k indexes nikaal lu and then i do floor+1 and ceil-1 with edge cases
class Solution {
    public int findFloor(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] < x) {
                ans = mid;    // Potential floor
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans; //or just return high
    }

    public int findCeil(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > x) {
                ans = mid;    // Potential ceil
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans; //return low
    }

    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int x=findFloor(nums,target);
        int y=findCeil(nums,target);
        int first=0;
        int last=0;
         if((n==0) || (x==-1 && y==0) || (x==n-1 && y==-1) || (Math.abs(y-x)==1)) return new int[]{-1,-1};
        if(x==-1 && y==-1) return new int[]{0,n-1};
       
        if(x==-1) return new int[]{0,y-1};
        if(y==-1) return new int[]{x+1,n-1};
        return new int[]{x+1,y-1};
        
    }
}


without all these concepts: simple normal binary search is here:
alg alg function bnaalo for first occurence and last occurence thats itt


class Solution {
   public int last(int[] arr, int target) {
        // code here
        int n=arr.length;
        int low=0;
        int high=n-1;
        int ans=-1;
        
        while(low<=high){
            int mid=low+(high-low)/2;
            
            if(arr[mid]==target){
                ans=mid;
                low=mid+1;
            }else if(arr[mid]>target){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        
        return ans;
    }

    public int first(int[] arr, int target) {
        // code here
        int n=arr.length;
        int low=0;
        int high=n-1;
        int ans=-1;
        
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                ans=mid;
                high=mid-1;
            }else if(arr[mid]>target){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }



    
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
    
        int x=first(nums,target);
        if(x==-1) return new int[]{-1,-1};
        int y=last(nums,target);
        
        return new int[]{x,y};
        
    }
}
 */

/* search element in rotated sorted array 1 nd 2 lc 33 and 81

sorted array 1 me h distinct elements

class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int left=0;
        int right=n-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target) return mid;
            if(nums[left]<=nums[mid]){
                if(target<nums[mid] && target>=nums[left]) right=mid-1;
                else left=mid+1;
            }else{
                if(target>nums[mid] && target<=nums[right]) left=mid+1;
                else right=right-1;
            }

        }

        return -1;
        
    }
}

code for 2nd part: isme zruri ni ki distinct values ho bhaiii
bhaii isme bhi purane vala code chal jaegaa sahi se...like rotated array me search krna naa to ek part to sorted hoga hi that we know heina...main thing ka issue ye h (jb case aaegaa ki mid==left==right elements not idx)

class Solution {
    public boolean search(int[] nums, int target) {
        
        int n=nums.length;
        int left=0;
        int right=n-1;
    

        while(left<=right){
            // while(left<right && nums[left]==nums[left+1]){
            //     left++;
            // }
            // while(left<right && nums[right]==nums[right-1]){
            //     right--;
            // }
            int mid=left+(right-left)/2;
            if(nums[mid]==target) return true;
            if(nums[mid]==nums[left] && nums[mid]==nums[right]){
                left++;
                right--;
                continue;

            }
            if(nums[left]<=nums[mid]){
                if(target<nums[mid] && target>=nums[left]) right=mid-1;
                else left=mid+1;
            }else{
                if(target>nums[mid] && target<=nums[right]) left=mid+1;
                else right=mid-1;
            }

        }

        return false;
    }
}

why not while loop instead of if?:
kyuki while loop mid calculate ni krr para hence continue krado and bhr vala while loop krdega calculate and while loop lgaogee to idx out of bounds bhi jaa skta h
my question iss why my previous approach wont work?: kyuki bhaii meri previous appraoch me finding the sorted half was crucial but the thing iss jse hi duplicates ajaegeee how would i know ki sorted half konsa h for eg: if mid bhi 3 h low bhi 3 and high bhi 3 h
toh tu compare kse krega?? orr kse btaegaa ki left jaa yaa rightt jaa smjhraa?....jse btaegaa ki iss half me h tera ans yaa dusre half me h 
hence try to trimm down....problem arr[low]=arr[mid]==arr[high] it will boil donw to 0(n)

but if i have to reduce tc more i can do tc0(n/2) by just one condition now this but if arr[mid]==arr[low]==arr[high] tb m left++ and right-- kruga and then continue krugaa thats itt bhaiii


while se bhi hojaegaa bhaii vsee bss checks zyadaa lgaane pdegee

class Solution {
    public boolean search(int[] nums, int target) {
        
        int n=nums.length;
        int left=0;
        int right=n-1;
    

        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target) return true;
            while(left<=right && nums[mid]==nums[left] && nums[mid]==nums[right]){
                left++;
                right--;

            }
            if(left<=right){
            if(nums[left]<=nums[mid]){
                if(target<nums[mid] && target>=nums[left]) right=mid-1;
                else left=mid+1;
            }else{
                if(target>nums[mid] && target<=nums[right]) left=mid+1;
                else right=mid-1;
            }}

        }

        return false;
    }
}

on avg: o(logn) and worst: 0(n/2) near

note : jb bhi duplicates aae naa think if unique hote to kse krtee and then try to eliminate duplictes
 */

/* count occurences in sorted array

same bhaii like above first and last occurence nikaalo and then find length
 */

/* lc 153: find min in rotated sorted array
class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        int i=0;
        int j=n-1;

        while(i<=j){
            if(nums[i]<=nums[j]) return nums[i];
            int mid=i+(j-i)/2;
            if(nums[i]>nums[mid]){
                j=mid;
            }else{
                i=mid+1;

            }
        }

        return -1;
    }
}

easy h intuition bhaii if first part sorted h means mid kbhi ni hoskta ans aage aaegi min to mid+1 krdoo
nd if first part not sorted to hoskta h ki mid bhi anss hoee....ki min kahi b aaskta in that part except first element thatss it

 */

/* find out how many times array rotated

minEl ka index nikaalo same above concept se and return that 
 */

/* single el in sorted array: lc 540

brute appraoch : vahi hashmaps, orr simple apna traverse whole array and look for that idx jisme -1 and +1 me koi idx naa ho thats itt

phle striver ka code smjhooo:
mne binary search lgane ki sochi but problem ki bhaiii m kis basis p low and high chlauga kis basis p mid ko aage piche krugaaa....dikkt aegii hence what i did was a simple observation
breakpoint dkhh and uske left half dkhhh uska first instance number ka is even and second is odd and on right half it is ulta....
to m bss isko check krkee dkh skta hu breakpoint ke left side hu yaa right side and can modify my breaking logic no?

but one more thing check jse hi m left and right multiple cases hote h toh try to eliminate those conditional casess usse fydaa hogaa
henceee we wrill start with low=1 and high=n-2 and first, last and single element ki check phle hi 

toh basically summarise kruu to first and last separate check (kyuki vo mid+1 and mid-1 nikaalne me dikkt denge....) and portion elimination by odd even way thats itt as simple as that bhaiii

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        else if(nums[0]!=nums[1]) return nums[0];
        else if(nums[n-1]!=nums[n-2]) return nums[n-1];

        int low=1; //0 bhi chlega
        int high=n-2; //n-1 bhi chlegaaa

        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1]) return nums[mid];

            if((mid%2==0 && nums[mid+1]==nums[mid]) || (mid%2==1 && nums[mid-1]==nums[mid])){
                low=mid+1;
            }else{
                high=mid-1;
            }

        }

        return -1;

        
    }
}

purana code tha yeee

i wrote this new code and it worked well: main logic bss yee tha janaab ki left and right me bss yee dkhloo ki odd and even length kaha h
jaha odd vahi single element hoga

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        int left=0;
        int right=n-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            if((left==right || nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1])) return nums[mid];
            int high=mid;
            int offSet=0;
            if(nums[mid]==nums[mid+1]){
                high=mid+1;
                offSet=1;
            }
            if((high-left+1)%2==0){
                left=(offSet==1)? mid+2:mid+1;
            }else{
                right=(offSet==1)? mid-1: mid-2;
            }

        }

        return -1;
    }
} bs tahts it
 */

/* find peak element lc 162

aisa arr[i] such that arr[i-1]<arr[i]<arr[i+1]..increasing sorted me first el ans and decreasing me last el

brute: do linear traversal and checkkk
for i=0 to n if (i==0 || arr[i-1]<arr[i]) && (i==n-1 || arr[1+1]>arr[i])

but if we need to find in logn to kya dimaag lgaoge binary search (as search krna h and something like sorted tendenxy show krra ye peak element)

binary search:
think if 1 peak and then multiple peak
1 peek element me kbhi valley condition ni aaegi but multiple peaks me aegiii

for 1 peak
phle first and last check krlo for easee....(so that out of bound na jaeee and then low=1 and high=n-1)
if one element hota to vo hmeshs peakk hotaa...
if more el to mid peak hoskta tha, mid left p, or mid right p of peak

first check kya mid peak h? 
then check if mid on left or right.....if a[mid-1] chota h than mid to zaahir si btt h peak aage hogaa to mid+1 krdo vrna mid-1 thatss it for 1 peak

now what if multiple peaks?
yee bhiii same code work krrjaegaaa bhaiijii....kyuki hme to ek peak denaa h naa to left and right dono side dhund degaaa
and then u will fall back by trimming search space with 1 peak
 
class Solution {
    public int findPeakElement(int[] nums) {
        int n=nums.length;
        if(n==1) return 0;
        if(nums[0]>nums[1]) return 0;
        if(nums[n-1]>nums[n-2]) return n-1;
        int low=1;
        int high=n-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]) return mid;
            if(nums[mid]>nums[mid-1]) low=mid+1;
            else high=mid-1;
        }
        return -1;
    }
}

u might have valley condition: so just go either to left or either to right: coz dono me se ek jagah bhi peakk hi aegiii thats it

thats itt bhaii... 
 */

/* pattern binary search on answers: find sqrt of integer

normal linear loop dkhega to kse hoga: for loop if exceeds to return i-1 thats itt for i=1 to i<=n

binary search kyu lgayaa kyuki bhaii m dkhrha hu ki till certain point ans is possible and max chahie hmee and jb aage valaa kbhi ans ni hoskta h so means u aree just trimming
hence u can apply binary search tahts itt

class Solution {
    public int mySqrt(int x) {

        int low=0;
        int high=x;
        int mid=low;

        while(low<=high){
            mid=low+(high-low)/2;
            long val=1L*mid*mid;
            if(val==x) return mid;
            else if(val<x){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }

        return high;


        
    }
}

u can write something like thisss....low high ka system yee h bhaii ki low possible to impossible jara h and high impossible to possible aara h hencee yee high return krega
now u can also write high=n/2

bs on answers yee pattern tb use hogaa jb u knww range of the answers, max integer which on sq is less than n min possible or max possible and whenever min and max ans range hoo to always binary search

*/

/* nth root of a number btana h hmee

linear search would be super simple just apna for loop lgaoo and keep on finding to that power 

tera dimaag khega but binary search to element dhoodne me kaam ata h isme kseee aegaaa so it also helps in search space monotonic in nature either inc or decreasing
iska mtlb yee h for eg 1 cube hoga 1, 2^3 is 8, 3^3 is 27 so jse hi value bdhti jariii h vse hi hmara function bhi bdhte jaara h hence this is monotically increasing and decreasing func b ese hi hote h

search space dhoondo ab: eg n=3 and m=27 to search space hoga 1 to 27 .....and this will be higher and lower bound and simple binary search bss ek change rkhnaa bhaii ki mid-1 ya mid+1 ni krnaa
mid ko bhi include krnaa orr kb tk shrink krna h ? jb tk diff bw high and low  high-low>1e-6

why?: kyuki isme hum equal check ni krre bhaii rather we are just having check ki bsss hmara ans converge hora ho left and right ka diff km hora ho if +1 krdega to value bht aage chli jaegiii and suppose 3 ni h value to zruri thodi 4 hogi
aisa bhi to hoskta h ki 3.122 hojaee hence just focus on minimising difference agar normal numbers hotee to krletee bhaii hm

//code for normal numbers
class Solution {

    public long power(long base, int n, long m) {
        long ans = 1;

        for (int i = 0; i < n; i++) {
            ans *= base;

            // prevent overflow and unnecessary multiplication
            if (ans > m) {
                return ans;
            }
        }

        return ans;
    }

    public int NthRoot(int n, int m) {

        int low = 1;
        int high = m;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long val = power(mid, n, m);

            if (val == m) {
                return mid;
            } 
            else if (val < m) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}


//for double one

class Solution {

    public double nthRoot(int n, int m) {

        double low = 1;
        double high = m;

        double eps = 1e-7; // precision

        while (high - low > eps) {

            double mid = low + (high - low) / 2.0;

            if (Math.pow(mid, n) < m) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        System.out.println(obj.nthRoot(3, 27)); // 3.0
        System.out.println(obj.nthRoot(3, 10)); // 2.154434...
        System.out.println(obj.nthRoot(2, 50)); // 7.071067...
    }
}

tc: 0(n (multiply function) * logm*10^d --- d based on number of decimal places if .1 check krre yaa 6 decimal krre aisa kchh) hogaa and also

lc 69 --> class Solution {
    public int mySqrt(int x) {

        int low=0;
        int high=x;
        int mid=low;

        while(low<=high){
            mid=low+(high-low)/2;
            long val=1L*mid*mid;
            if(val==x) return mid;
            else if(val<x){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }

        return high;


        
    }
}

good question it was taught me how to handle 0, and how to handle floor one it was lc 69
 */

/* lc 875: kokoo eating bananas

bhai ek approach to yee kehti extreme naive ki ek ek krke check krr ki ye number possible h ya ni and all
but isme notice krr range se kaam chlra h to seedha apnaa binary search on answers lgaa naa bhaiiii
linear approach tc: 0(max * n)

class Solution {
    public boolean check(int hours, int piles[], int h){
        int sum=0;
        for(Integer a:piles){
            sum+=(a+hours-1)/hours;
            if(sum>h) return false;
        }
        return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int high=Arrays.stream(piles).max().getAsInt();
        int low=1;

        while(low<=high){
            int mid=low+(high-low)/2;
            if (check(mid,piles,h)){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}

normal code for thiss bss thats it tc: 0(n*log(max))
 */

/* lc 1482: min days to make m bouquets

min days chahiee bhaiii...and likee array di hui h mne normal brute appraoch se dkhaa to range jaisaa lgraa h ki day1, day 2 so simplee apnaa range lgaii
min day and max day ki itna mee hoskta h anss and then check krtaa rhaa thats itt

class Solution {
    public int check(int day, int bloomDay[], int k){
        int count=0;
        int ans=0;
        for(Integer a:bloomDay){
            if(a<=day){
                count++;
            }else{
                count=0;
            }

            if(count==k){
                ans++;
                count=0;
            }
        }

        return ans;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int low=Arrays.stream(bloomDay).min().getAsInt();
        int max=Arrays.stream(bloomDay).max().getAsInt();
        int high=max;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(mid,bloomDay,k)>=m){
                high=mid-1;
            }else{
                low=mid+1;
            }

        }

        return low==max+1? -1: low;


    }
}

this is what i wrote at first


striver case: dkh impossible kab hoga jb n (all flowers at blooming day) < m*k to phle yee check krleee 
linera approach me tc : 0(max-min+1)*n

public int check(int day, int bloomDay[], int k){
        int count=0;
        int ans=0;
        for(Integer a:bloomDay){
            if(a<=day){
                count++;
            }else{
                ans+=count/k;
                count=0;
            }
        }
        ans+=count/k;
        return ans;
    } optimised check func


tc: 0(n*log(max-min+1))
 */

/* find smallest divisor given a threshold lc 1283

class Solution {
    public int check(int x, int nums[]){
        int ans=0;
        for(Integer a:nums){
            ans+=(a+x-1)/x; //ceil (double me lelo num and deno) //typecast and divide
        }
        return ans;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1;
        int high=Arrays.stream(nums).max().getAsInt();

        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(mid,nums)<=threshold){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}

this will be our code and iski tc: 0(n*log(max))
is question ki assumption h ki hmesha return krega anss what if ans ho hi na?...

if(threshold<n) thats it return -1
 */

/* lc 1011: capacity to ship packages within d days

mera logic ye h ki cap dhundni h mne normal approach dkhi min aap max el days tk to dkhoge hi and high jaegaa apkaa sum of elements tkk...so thats itt
iske bdd binary search lgaoo

class Solution {

    public int check(int weights[], int cap){
        int sum=0;
        int ans=0;
        for(Integer a: weights){
            sum+=a;
            if(sum>cap){
                ans++;
                sum=a;
            }
        }
        return ans+1;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low=Arrays.stream(weights).max().getAsInt();
        int high=0;
        for(Integer a:weights){
            high+=a;
        }

        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(weights,mid)<=days){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}

tc: n* log(sum-max+1)
  */

/* lc 1539 : kth missing positive number

kth integer that is missing from array ye nikaalna h
normal brute approach we all knoww ki new array bnao and then return k

but good appraoch in less than 0(n) tc?
bhaii yee seekhne ko bhtt h mjhsee ni nikl paaya khudsee....

dkhh ek logic to ptaa h na ki array me agar kth eleemnt se chota milgyaa h means k++ hojaegaaa uski position aage fit hojaegiii heinaa

so iteratively bhi krr skte h in 0(n) tc iss uprr vale ideaa se

class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n=arr.length;
        for(Integer a: arr){
            if(a<=k) k++;
            if(a>k) break;
        }
        return k;
    }
}

now logn tc?:
but isme typical bs nii lgegaa, bs on answers? no kyuki vo hm tb use krte h jb max/min nikaalna ho and also where some portion iss possible some is not possible something like that
means array p hi bs lgaana pdegaa 

to bhaii m h naaa apnaa lgataa hu given array p binary search mne nikalaa midd and niklaa.....ab jse eg

2,3,4,7,11 if im at idx 3 and ans is 7 to technically ek bhi missing ni hota to 4 hona chahiee thaa but udhrr ab 7 h means 3 phlee aachuke h so tu khud btaa
how much missing? obvv 4....heinaaa

thats itt bss yahi chahieeee m apna binary search lgaa lgaakee check krugaa....low=mid+1 kiaa then i reached at 11 fir dkhaa bda aayaa so noww low>high and opposite hgyee h
means bw this low and high meraaa niklegaa ansss

to m high kaa check krleta hu ki 7 tk 4 missing h and 11 pe 6 missing h ...... 4 7 tk aa chuke h means i need 2 more heinaa so bsss 7+2=9 anss aegaa 9 bss itna hi krnaa thaa janaab thats itt
bss ek check bht zruri h ki arr[0] bdaa ara h to return krdoo simple k


class Solution {
    public int findKthPositive(int[] arr, int k) {
        if(arr[0]>k) return k;
        int low=0;
        int high=arr.length-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            if((arr[mid]-(mid+1))>=k){
                high=mid-1;
            }else{
                low=mid+1;
            }

        }
        int needed=k-(arr[high]-(high+1));
        return arr[high]+needed; //or just return high+1+k thats ittt kyuki arr[high] cancel hora eqn krke dkhhh or simply k+low thats itt
    }
} thats itt bhaiijiii good appraoch
 */

/* aggressive cows problem
new pattern where it is asked min(max) or max(min) till now we did normal 1d bs or bs on answers 
bhaii question yee h terko number of cows di hui h and for every to settle u are given 1d array jisme tjhe esee place krnaa h such that min distance bw any 2 cows is always maxx
ek aisi position dhundniii h 

for eg: 0,3,4,7,10,9....sort krloo 0,3,4,7,9,10 and then u have to findd issmeee
 
so how can we?
we will just need consequtive as min chahiee hme....so phlee sort krdoww
tohhh mnee kya kiaa mne dkhaa ki bhaii min distance 1,2,3,4,5 ese iteratively chcek krta rhugaa ki if i maintain this much minimum distance to kya possible h yaa ni
and same jaha tk possible hora vaha tk kroww and fir sort hojaegaa

agar linear search se dkhega to for i=1 to max-min ....if(canbePlaced) to continue else return i-1;
iski tc: range*0(n) and sc:0(1)

now we will move to binary search solution:
vahi bhaii jo tu range vala check krra h kyu na simple usi me binary searach lgadee and can be placed ka function algg h hii....
isse tc: log(range)*0(n)

one polarity method: low is good pt, high is not suitable pt so high comes to good pt viable one and low goes to impossible point hence return high

so code:

class Solution {
    // Function to check if cows can be placed with distance d
    public boolean canPlace(int[] stalls, int cows, int d) {
        // Place first cow at first stall
        int count = 1;
        int lastPos = stalls[0];

        // Loop through stalls
        for (int i = 1; i < stalls.length; i++) {
            // If stall is at least d away from last placed cow
            if (stalls[i] - lastPos >= d) {
                // Place cow here
                count++;
                // Update last position
                lastPos = stalls[i];
            }
            // If all cows are placed successfully
            if (count >= cows) return true;
        }
        // Could not place all cows
        return false;
    }

    // Function to maximize minimum distance
    public int aggressiveCows(int[] stalls, int cows) {
        // Sort stalls
        Arrays.sort(stalls);

        // Define search space
        int low = 1; //or can also min(all diff array me check krkee)
        int high = stalls[stalls.length - 1] - stalls[0];
        int ans = 0;

        // Binary search
        while (low <= high) {
            // Find mid distance
            int mid = low + (high - low) / 2;

            // If placement possible
            if (canPlace(stalls, cows, mid)) {
                // Store answer
                ans = mid;
                // Try bigger distance
                low = mid + 1;
            }
            else {
                // Try smaller distance
                high = mid - 1;
            }
        }
        // Return result
        return ans; // or can return high by polarity method as well
    }
}

 */

/* allocate books / books allocation

books arr h jisme hrr books[i] me pages likhe hue h and m students: allocate to m each must one book, each book allocated to only 1 student 
book allocation shd be in contiguous manner onlyyyy......

task h ki max nu of pages assigned to any student is min

eg: arr= [25,46,28,49,24] sare split krleee 25,46,28,49 nd 24
 or ksee hi sbse best split ye hoga: 25 + 46, 28,49,24 with min number of pages 71

how will u?
bhaii terko pages ki array di hui h ki uss book me itne pages h, ye sare ki sare m students me deni h st every student has atleast 1, sbko baantni h ek book to each and in contiguous manner
find min of maxi pages a student can get

edge case if size<m to -1 return...ab hm agar normal linear way me soche ki ans 1 se lekee aage tk jara h tu yee bta do u need 1?
yaa fir shdn't we start from min in all the arrays kyuki sbko milegi to hmara ans vaha se shuru hoga but waitt bhaii u are wrong tera actual anss h max dhundnaa and alr bht sare max honge hi so your ans shd start from max of all array taki ye rheeee ki ye possible solution hoskta h
and max? --> bhaii jo tu sliding wali approach sochra h usme time jaega why not just take summation of the whole array?

so linear search low to high and then apna count students and if count==n hgya to we can say return pages and func jo studnets count kregaaa
so bhaii meree ye to normal binary search se bhi hojaegaaa no?

public class Solution {
    public static int countStudents(ArrayList<Integer> arr, int pages) {
        int n = arr.size(); // size of array
        int students = 1; //Students are initially 1
        long pagesStudent = 0;
        for (int i = 0; i < n; i++) {
            if (pagesStudent + arr.get(i) <= pages) {
                // add pages to current student
                pagesStudent += arr.get(i);
            } else {
                // add pages to next student
                students++;
                pagesStudent = arr.get(i);
            }
        }
        return students;
    }

    public static int findPages(ArrayList<Integer> arr, int n, int m) {
        // book allocation impossible
        if (m > n)
            return -1;

        int low = Collections.max(arr);
        int high = arr.stream().mapToInt(Integer::intValue).sum();
        while (low <= high) {
            int mid = (low + high) / 2;
            int students = countStudents(arr, mid);
            if (students > m) {
                low = mid + 1;  //Trim down the left part of the arry
            } else {
                high = mid - 1; //Trim down the right part of the array
            }
        }
        return low;
    }

    hmne equal islie ni kia kyuki bhai its possible left array me min pagee orr arraa hooo heinaa hosktaa h so sorted yee b
 */

/* lc 1901 : find peak element 2

class Solution {
    int n;
    int m;

    public boolean check(int i, int j, int mat[][]){
        if(j-1>=0 && mat[i][j-1]>=mat[i][j]) return false;
        if(j+1<m && mat[i][j+1]>=mat[i][j]) return false;
        if(i-1>=0 && mat[i-1][j]>=mat[i][j]) return false;
        if(i+1<n && mat[i+1][j]>=mat[i][j]) return false;
        return true;
    }

    public int[] findPeakGrid(int[][] mat) {
        n=mat.length;
        m=mat[0].length;

        for(int i=0;i<n;i++){
            int low=1;
            int high=m-2;
            if(check(i,0,mat)) return new int[]{i,0};
            if(check(i,m-1,mat)) return new int[]{i,m-1};

            while(low<=high){
                int mid=low+(high-low)/2;
                if(check(i,mid,mat)){
                    return new int[]{i,mid};
                }else if(mat[i][mid-1]>mat[i][mid]){
                    high=mid-1;
                }else if(mat[i][mid+1]>mat[i][mid]){
                    low=mid+1;
                }
            }
        }

        return new int[]{-1,-1};
    }
}

isme main dikkt ye h ki aap left k basis p hi logic lgaaree ho jbki checkk to 4 direction me dkhegaa naa bhamiyaa
Incorrect Logic (Missing Vertical Information): You are attempting binary search inside a for loop across every row. Even if a row has a peak horizontally, that element might not be greater than its top or bottom neighbors. 
Binary searching horizontally across each row individually does not guarantee finding a peak that satisfies both horizontal and vertical conditions.
Time Complexity Issue: Running binary search $O(\log n)$ for every row $m$ gives a complexity of $O(m \log n)$. While this matches the time bound on paper, the underlying logic is flawed because binary search on a single row doesn't tell you which direction to go vertically if a vertical neighbor is larger.

striver approach:
brute : scan through every element 0(n*m*4)

better: ki sbse largest nikaal le element that would be easy isse teri complexity 0(n*m) hojaegiii

more good: n*m ko optimise krna means sare el ko ni jaaskta means skip/delete krnaa h hence binary search comes it


bhaii striver yee bolraa ki low=0 and high=m-1 p rkho midd nikaalo and then uss column ka maxx dhundoo kyuki uska peak element hone ki prob zyadaa h heinaa
so m check krugaa top and bottom se to hojaegaa m left and right se kdhugaaa....and dkhaa ki right se to bda h but left se chota h means usse b bdaa element left side h heina?
so mne search space trim krdiaa rigth valaaa and left me hi search kiaaa

and thats howw i keep doing and eventually find ans

but some doubts: how u are so sure trimming gives ans + why we taking max element + we thought 7 might be peak and how we are managing vertical alignment

max kyu lere?: we knww sure h top nd bottom me pkka hogaa hi, so boils down to 1d....and another part ki 7 ki jagah 9 peak hota to? are to hone too bhaii mjhee kyaa right part se to bdaa hi hogaa naa mjhe bss left part kaa dkhnaa h maal paani thats itt

so tc: 0(nlogm)

code: 

class Solution {
    int n;
    int m;

    public boolean check(int i, int j, int mat[][]){
        if(j-1>=0 && mat[i][j-1]>=mat[i][j]) return false;
        if(j+1<m && mat[i][j+1]>=mat[i][j]) return false;
        if(i-1>=0 && mat[i-1][j]>=mat[i][j]) return false;
        if(i+1<n && mat[i+1][j]>=mat[i][j]) return false;
        return true;
    }

    public int maxIdx(int arr[]){
        int idx=-1;
        int max=-1;
        for(int i=0;i<m;i++){
            if(arr[i]>max){
                idx=i;
                max=arr[i];
            }
        }
        return idx;
    }
    public int[] findPeakGrid(int[][] mat) {
        n=mat.length;
        m=mat[0].length;

        int low=0;
        int high=n-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            int idx=maxIdx(mat[mid]);

            if(check(mid,idx,mat)) return new int[]{mid,idx};
            else if(mid>0 && mat[mid-1][idx]>mat[mid][idx]){
                high=mid-1;
            }else{
                low=mid+1;
            }
            
        }
        return new int[]{-1,-1};
    }
}
 */

/* lc 410: split array largest sum/ painters parition/ same as book allocation


class Solution {
    public int check(int mid, int nums[]){
        int n=nums.length;
        int sum=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(sum+nums[i]<=mid){
                sum+=nums[i];
            }else{
                count++;
                sum=nums[i];
            }
        }

        return count+1;

    }

    public int splitArray(int[] nums, int k) {
        int low=Arrays.stream(nums).max().getAsInt();
        int high=0;
        for(Integer a:nums){
            high+=a;
        }

        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(mid,nums)<=k){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return low;
    }
}

or aap boolean function me check ka logic daalskte hoo


 */