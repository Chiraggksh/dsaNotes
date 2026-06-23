
//SDE sheet questions challenge

/* nth root of a number btana h hmee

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

/* single element in sorted array 
mtlb sorted array h mjhe vo element dkhnaa h jo sirf ek brr aegaa baaki sare duplicate h 

n^2 approach and n approach hashmap vali and also xor approach with 0(1) sc se hojaegaa and also 0(n) me m neighbours ko check krta krtaa return krduu aisa bhi hoskta h separate check for first and last el and baaki ke lie aage and piche check and also if size ==1 return that element simpleee
nowww ourr rest work: 

mne binary search lgane ki sochi but problem ki bhaiii m kis basis p low and high chlauga kis basis p mid ko aage piche krugaaa....dikkt aegii hence what i did was a simple observation
breakpoint dkhh and uske left half dkhhh uska first instance number ka is even and second is odd and on right half it is ulta....
to m bss isko check krkee dkh skta hu breakpoint ke left side hu yaa right side and can modify my breaking logic no?

but one more thing check jse hi m left and right multiple cases hote h toh try to eliminate those conditional casess usse fydaa hogaa
henceee we wrill start with low=1 and high=n-2 and first, last and single element ki check phle hi 

toh basically summarise kruu to first and last separate check and portion elimination by odd even way thats itt as simple as that bhaiii

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        else if(nums[0]!=nums[1]) return nums[0];
        else if(nums[n-1]!=nums[n-2]) return nums[n-1];

        int low=1;
        int high=n-2;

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
thats ittt

 */

/* search in rotated and sorted array 1 and 2 lc 33 and lc 81

lc 33:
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
core logic: ek part to partition k bdd sorted hoga bss uspe binary search lgaoo bhaii thatss itt

secdon part bhaii isme sb same bss duplicates agye h and not distinct nowww so we will apply same logic: if same elements h tooo shrink krtee rhoww thats it

class Solution {
    public boolean search(int[] nums, int target) {
        
        int n=nums.length;
        int left=0;
        int right=n-1;
    

        while(left<=right){
            while(left<right && nums[left]==nums[left+1]){
                left++;
            }
            while(left<right && nums[right]==nums[right-1]){
                right--;
            }
            int mid=left+(right-left)/2;
            if(nums[mid]==target) return true;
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

my question iss why my previous approach wont work?: kyuki bhaii meri previous appraoch me finding the sorted half was crucial but the thing iss jse hi duplicates ajaegeee how would i know ki sorted half konsa h for eg: if mid bhi 3 h low bhi 3 and high bhi 3 h
toh tu compare kse krega?? orr kse btaegaa ki left jaa yaa rightt jaa smjhraa?....jse btaegaa ki iss half me h tera ans yaa dusre half me h 
hence try to trimm down....problem arr[low]=arr[mid]==arr[high] it will boil donw to 0(n)

but if i have to reduce tc more i can do tc0(n/2) by just one condition now this but if arr[mid]==arr[low]==arr[high] tb m left++ and right-- kruga and then continue krugaa thats itt bhaiii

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


 */

/* median of row wise sorted array

bhai simple si baat h : row sorted h terko array di hui h 2d noww u have to find median in all the elements and yes it is given that n and m would be odd so n*m would also be odd so good baat
brute appraoch hoga: 1d me store krow and then sort and then apply binary search middle value nikaal
n*m + n*mlog(n*m) + 

orr i can do like merge function and count++ krrkee....and like thoda sa complex lgega but uss direction me b soch skte h 

or rather sorted array h think in terms of binary search: so mne search space dkhaaa min to max ke beech hi hoga el heina?
search space se midd element dkhaa and usse sare chote check krlieee and also equal to bhi kyuki kya ptaa mid ke duplicates hoo.....

bhaii kch kch smjh ayaa u have n*m elements to ye to pakka h n*m/2 +1 median element hogaaa and one thing abhi dkhii ki eg total 15 elements hoe toh m unme se mid nikaaluga and here is 8 means 7 left me honge and
7 right me honge heina?....toh m ye dkhrha hu number of el <=median would be greater than 7 heina? manta h yaa ni tohh m bsss 

find the first occurence jiski <= value more than 7 hoee thats itt 

dekhh puri optimal approach terko summarise krke btaraa hu:
mjhe pta h mere pss n*m elements h odd one....mjhe yee bhi pta h middle element inme se koi hoga to mne kyaa kiaa col[0] se to min element leliaa and col[n-1] se max element leliaa as i knoww in me se hii hogaa hmaraaa element
firr mneee binary search lgaii and usme se middle element kaa count check krrliaa ki <= elements kitne h uskee....mjhee is count ka first occurence dkhna h kyuki median element vahi occurence hoga first jiska <= numbers ka count around n*m/2 se zyadaa hi hogaa heinaa....


so code ki tc: 0(log(n*m)*0(n*logm))

class Solution {
    
    public int boundedBinarySearch(int arr[],int target){
        int low=0;
        int high=arr.length-1;
        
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
    
    public int countLessEqual(int mat[][],int mid,int n){
        int count=0;
        for(int i=0;i<n;i++){
            count+=boundedBinarySearch(mat[i],mid);
        }
        return count;
    }
    
    
    public int median(int[][] mat) {
        // code here
        int m=mat[0].length;
        int n=mat.length;
        
        int low=mat[0][0];
        int high=mat[0][m-1];
        
        for(int i=0;i<n;i++){
            low=Math.min(low,mat[i][0]);
            high=Math.max(high,mat[i][m-1]);
        }
        
        int req=(n*m/2)+1;
        
        while(low<=high){
            int mid=low+(high-low)/2;
            if(countLessEqual(mat,mid,n)<req){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        
        return low;
    }
}
 */

/* median of 2 sorted array:

purana matrix vala fails bcz of: even indices and violates 0(log(m+n)) tc 

dekhh brute approaches will take 0(n1+n2) but usme b tle aara tha and likee hme means log ya sqrt appraoch dkhni h heinaaa
soo....sorted h to logg krkee dkhowww....

phle even ka case seekhte h : bhaiii soch there are 10 elements to obv 5 left me honge and 5 right me and then we will find median heina....so mneee main work yehi krna h i have to formulate the left half
orr vo kseee ki arr1 and arr2 me dkhoww kon konse elements left me aege and kon kon se right mee orrr uk what sirf ek hi valid option hogaaa jisme x number of arr 1 aege and y number of arr 2 aegee orr koi ni hoskta, hme bss yahi dkhna h ki n/2 elements kon konse
aaskte h so that there is left half created

now how will i check? simple bhaiii arr i tk lekrr gyaa to arr2 i+1 element must be smaller than that and same arr 2 and arr 1 me comparison krogee to get the element
orr apnaaa hoga median max(l1,l2) and min(r1,r2) thatss itt

soo bss arr 1 kaa dkhloww arr 2 ka to minus krke hojaegaaa agar linear kia to linear complexity hojaegii hence isme binary search lgegaa but elimination logic kse lgauga?
bhaii good logic building hojaegii simplee vahi cross check if l1>r2 tooo high=mid-1 and if l2>r1 low=mid+1 yee aisa logic rkhna h

apply bs onn mini size array taki more less tc....
and what iff odd hota to? to bss symmetric max in left half and then apnaa max(l1,l2) krlowww

code for thsi:


class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int n=n1+n2;

        if(n1>n2) return findMedianSortedArrays(nums2,nums1);
        int half=(n1+n2+1)/2;

        int low=0;
        int high=Math.min(half,n1);

        while(low<=high){
            int mid1=low+(high-low)/2;
            int mid2=half-mid1;

            int l1=Integer.MIN_VALUE;
            int l2=Integer.MIN_VALUE;
            int r1=Integer.MAX_VALUE;
            int r2=Integer.MAX_VALUE;

            if(mid1<n1) r1=nums1[mid1];
            if(mid2<n2) r2=nums2[mid2];
            if(mid1>0) l1=nums1[mid1-1];
            if(mid2>0) l2=nums2[mid2-1];

            if(l1<=r2 && l2<=r1){
                if(n%2==1){
                    return (double) Math.max(l1,l2);
                }else{
                    return (double) (Math.max(l1,l2)+Math.min(r1,r2))/2.0;
                }
            }
            if(l1>r2) high=mid1-1;
            else low=mid1+1;
        }

        return 0.0;
    }
}
 */

/* similar like above: kth element of 2 sorted arrays

just odd vaala logic isme lgadowww
public int kthElement(int[] a, int[] b, int k) {
        int m = a.length;
        int n = b.length;

        // Ensure 'a' is the smaller array for optimization
        if (m > n) {
            return kthElement(b, a, k);
        }

        int left = k; // Number of elements in the left partition
        int low = Math.max(0,k-n) //kyuki aisa bhi hoskta h even if u take all elements from arr2 u are still short on array thats why, high = Math.min(k, m);

        while (low <= high) {
            int mid1 = (low + high) >> 1;
            int mid2 = left - mid1;

            int l1 = (mid1 > 0) ? a[mid1 - 1] : Integer.MIN_VALUE;
            int l2 = (mid2 > 0) ? b[mid2 - 1] : Integer.MIN_VALUE;
            int r1 = (mid1 < m) ? a[mid1] : Integer.MAX_VALUE;
            int r2 = (mid2 < n) ? b[mid2] : Integer.MAX_VALUE;

            if (l1 <= r2 && l2 <= r1) {
                return Math.max(l1, l2);
            } else if (l1 > r2) {
                high = mid1 - 1; // Move left
            } else {
                low = mid1 + 1; // Move right
            }
        }

        return -1; // Should never reach here if inputs are valid
    }
}

this will be code 
 */

/* aggressive cows problem
new pattern where it is asked min(max) or max(min) till now we did normal 1d bs or bs on answers 
bhaii question yee h terko number of cows di hui h and for every to settle u are given 1d array jisme tjhe esee place krnaa h such that min distance bw any 2 cows is always maxx
ek aisi position dhundniii h 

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

/* allocate min number of pages: one of the hard questionss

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
