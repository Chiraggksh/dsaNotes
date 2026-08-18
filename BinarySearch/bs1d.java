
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