package dsaNotes.BinarySearch;

/* lc: 1665 hard questions: min intial energy to finish tasks

yee bhaii binary search on ans se hojaegiii notice that i cant use dp here kyuki 0(n^2) tkk jaaskta h dp ka solution but hum yee ni krrskte h
so we will stick to nlogn ka tarikaaa......koi bhi value lee and check krrr usse sare kaam possible ho pare h...if hoparee h tohh kam krtaa jaa and check krtaa jaa jb sb hojaee then results ko return krdee simplee

but ek problem h is possible function me order bhi bht matter kregaa bhaiii toh vo pattern kse nikaalogee ?
check  krooo kiska diff bht zyadaaa h .....usse maxx chahee kitna hoo apna kaam jldi hojaegaa


this was my greeedy logic :
class Solution {
    public int minimumEffort(int[][] tasks) {
       int n=tasks.length;
       long actualCostSum=0;
       Arrays.sort(tasks,(a,b)-> {
        int diff0=a[1]-a[0];
        int diff1=b[1]-b[0];
        return diff1-diff0;
       });
       int extraSum=0;

       for(int i=0;i<n;i++){
        actualCostSum+=tasks[i][0];
       } 

       long remainder=actualCostSum;

       for(int i=0;i<n;i++){
        if(tasks[i][1]>remainder){
            int diff=(int) ((long) tasks[i][1]-remainder);
            extraSum+=diff;
            remainder=tasks[i][1]-tasks[i][0];
        }else{
            remainder-=tasks[i][0];
        }
       }

       return (int) actualCostSum+extraSum;
    }
}

however this can be solved by binary search too :

class Solution {

    public boolean isPossible(int[][] tasks, int mid) {

        for(int[] task : tasks) {
            int actual  = task[0];
            int minimum = task[1];

            if(minimum > mid) {
                return false;
            }

            mid -= actual;
        }

        return true;
    }

    public int minimumEffort(int[][] tasks) {

        int n = tasks.length;

        int l = 0;
        int r = (int)1e9;

        int result = Integer.MAX_VALUE;

        Arrays.sort(tasks, (task1, task2) -> {
            int diff1 = task1[1] - task1[0];
            int diff2 = task2[1] - task2[0];

            return diff2 - diff1;
        });

        while(l <= r) {

            int mid = l + (r-l)/2;

            if(isPossible(tasks, mid)) {
                result = mid;
                r = mid-1;
            } else {
                l = mid+1;
            }
        }

        return result;
    }
}

 */

/* lc 153: min in rotated sorted array
normal si baat h zruri ni mid-1 na krow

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
 */

/* lc 154: search min in rotated duplicated sorted array 2

iska main logicc yehi h bhaii jb bhi duplicates ajaee means n[i]==n[j] then just shrink the windoww and then find the answer


class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        int left=0;
        int right=n-1;
        int ansIdx=0;

        while(left<=right){
            while(left<right && nums[left]==nums[left+1]) left++;
            while(right>left && nums[right]==nums[right-1]) right--;
            int mid=left+(right-left)/2;

            if(nums[mid]<nums[ansIdx]){
                ansIdx=mid;
            }

            if(nums[mid]>nums[right]){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }

        return nums[ansIdx];
    }
}

//main cheez yee seekhi jb bhi duplicates ajaee try to shrink your answer
 */

/* search in sorted 2d matrix: lc 74

okay so bhaii brute approach hoskti h ek which is 0(n*m)
or u can search each row ki first and last range me h yaa ni iff h toh bs lgado uspe hoga to miljaegaa vrna false
but isme tc: 0(nlogm)

but to reduce it further more we will do like this: treat whole 2d matrix as 1d and then apply binary search it will be much easier 

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        int m=matrix[0].length;
        int left=0;
        int right=n*m-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            int row=mid/m;
            int col=mid%m;

            if(matrix[row][col]==target) return true;
            else if(matrix[row][col]>target) right=mid-1;
            else left=mid+1;
        }

        return false;
    }
}
 */
