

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

/* find the safest path in grid: 2812

mne normally socha dfs lgane kaa but tle agya

class Solution {
    int n;
    int vis[][];
    int directions[][];

    public int dfs(int r, int c, List<List<Integer>> grid, List<Integer[]> storedOnes,int minDist){
        if(r==n-1 && c==n-1){
            return Math.min(minDist,findMinDist(r,c,storedOnes));
        }

        vis[r][c]=1;
        int currentDist=findMinDist(r,c,storedOnes);
        if(currentDist<minDist){
            minDist=currentDist;
        }

        int max=Integer.MIN_VALUE;
        for(int i=0;i<directions.length;i++){
            int newRow=r+directions[i][0];
            int newCol=c+directions[i][1];

            if(newRow>=0 && newRow<n && newCol>=0 && newCol<n && vis[newRow][newCol]!=1){
                max=Math.max(max,dfs(newRow,newCol,grid,storedOnes,minDist));
            }
        }
        vis[r][c]=0;
        return max;
    }

    public int findMinDist(int r, int c, List<Integer[]> storedOnes){
        int min=Integer.MAX_VALUE;
        for(Integer[] a:storedOnes){
            int row=a[0];
            int col=a[1];
            int dist= Math.abs(row-r)+ Math.abs(col-c);

            min=Math.min(min,dist);
        }

        return min;
    }

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int max=Integer.MIN_VALUE;
        n=grid.size();
        List<Integer[]> storedOnes=new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid.get(i).get(j)==1){
                    storedOnes.add(new Integer[]{i,j});
                }
            }
        }

        vis=new int[n][n];
        directions=new int[][]{{0,-1},{-1,0},{0,1},{1,0}};
        int ans=dfs(0,0,grid,storedOnes,Integer.MAX_VALUE);

        return ans;
        
    }
}

mik bhaiya approach : aree bhaii mere cant we do like thiss ki hum 0,0 se chlre h ek ek krke check krege phle 1 safeness factorpossible h? orr then 2,3,4 ese esee isse hmari tc km aegii
and thenn safenesss factor kyuki fixed range h cant we do binary search here?
heinaa so yee direction hui puri nowww distance theif se kse calculate kroge?

if u thinking ki bfs lgaduga and jse hi 1 miljaega m ans return krdugaa so u are wrong bhaii mere n*m*bfs tc lgjaegiii would be costly think for other approach
bhaii next level ki theif se bfs lgaado andd pss vale pointss dhundloo isse hrr cell p ni lgana pdegaa hrr theif simultaenously, at the same timee apna kaam krege vo orr ek hi baari me hojaegaaaa bhaii brr brr krne ki need ni hogii
prepopulate krdia hmneee

class Solution {
    int n;
    int manhattanDist[][];
    int directions[][];

    class Pair{
        int r;
        int c;
        public Pair(int r,int c){
            this.r=r;
            this.c=c;
        }
    }

    public void prepopulate(List<List<Integer>> grid){
        Queue<Pair> q=new LinkedList<>();
        int vis[][]=new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid.get(i).get(j)==1){
                    q.add(new Pair(i,j));
                    vis[i][j]=1;
                }
            }
        }

        int counter=-1;
        while(!q.isEmpty()){
            int sz=q.size();
            counter+=1;
            for(int i=0;i<sz;i++){
                Pair p=q.poll();
                int r=p.r;
                int c=p.c;

                manhattanDist[r][c]=counter;

                for(int j=0;j<directions.length;j++){
                    int newRow=r+directions[j][0];
                    int newCol=c+directions[j][1];

                    if(newRow>=0 && newRow<n && newCol>=0 && newCol<n && vis[newRow][newCol]!=1){
                        vis[newRow][newCol]=1;
                        q.add(new Pair(newRow,newCol));
                    }
                }

            }
        }
    }

    public boolean isPossible(int dist,int row,int col,int vis[][]){
        if(row==n-1 && col==n-1) return true;
        vis[row][col]=1;
        for(int i=0;i<directions.length;i++){
            int newRow=row+directions[i][0];
            int newCol=col+directions[i][1];

            if(newRow>=0 && newRow<n && newCol>=0 && newCol<n && manhattanDist[newRow][newCol]>=dist && vis[newRow][newCol]!=1){
                 if(isPossible(dist,newRow,newCol,vis)) return true;
            }
        }

        return false;

    }

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        n=grid.size();
        manhattanDist=new int[n][n];
        directions=new int[][]{{0,-1},{-1,0},{0,1},{1,0}};
        

        prepopulate(grid);

        int low=0;
        int high=800;

        while(low<=high){
            int mid=low+(high-low)/2;
            int vis[][]=new int[n][n];
            if(manhattanDist[0][0]>=mid && isPossible(mid,0,0,vis)){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }

        return high;

    }
} 

this is our code bhaijiii
 */


/* lc 2528 maximise the minimum powered city

jb bhi maximise the min ya minimse the max hoee think in terms of binary search bhaiii

thought pattern: means hme bs lgani h on answer heina...power p lgana h binary search mee low and high hoga minElement of array and max value hoskta h sumStations + k

while(low<=high) mid nikaalo and then if check mid...result=mid, low=mid+1;....else high=mid-1;
ye sb to thaa khandaani templateeee

but main thingg iss check function?
sbsee phle to range jitni bhi h power array bnalo phle nikaal lo....and then checkk ki mid hmara valid h ya ni....kse kroge? just see if for eg mid 2 nikla to k add krne k bddd possible h ?
mtlb basically mid se chotu koi element ni hona chaheieee uss power array me vrna messup hojaga....but ek porblem h yrr chal manlia ek chotu milta h jse 1 and i have k left to m add krta hu stationss and then mjhee jitni range me elements
h utne mee or changes krne pdegeee hence it would take around n*(2r+1) and binary searach ki alg tc lgriii so this might not work result in tlee

ab ek btt bta range update krni h tooo we know ek to hoti h segment tree and other approach hoti h difference array technique

we knw DAT is used jb range query krni ho: add/subtract...iske binaaa 0(n) tc lgti h but iske sath 0(1) me hojata h
suppose array ho 2,4,1,6,8 and queries yee aee

1) Add 5 to indices [1,3]
2) Add 2 to indices [2,4]
3) Add 3 to indices [0,2]

naive me tu queries tk jaega and then multiply kregaa means q*r overall but idea is instead of telling every city ki add krr itne elements why not just maintain indexes for this
and then later apna....running total lo and check overall kitna active huaaa

to phle diff of i-1 element kaa array bnaoo....diff[i]=arr[i]-arr[i-1];
diff why? coz if we take prefix sum....and add to vahi purani array bnjaegiii

now diff array me hum diff[1] me +1 krdege coz vahaa se diff begins and after idx 3 effect ends to subtract -5 there.....
and hence tu constant time me change krr paegaaa apni cheeze.....

hence in this  diff[i-r]+=stattion[i]....and diff[i+r+1]-=stations[i] and bss baaki bounds check krlenaaa
now thing is k extra add me kyaa kree.....

ek cheez to pakki h ki uss power array (transformed to diff array) uska minn naa hmare mid se chota ni hona chahieee ek cheez pakki h and if hoga tooo mjhe power dal dalke check krna....
and if m power station k dalra hu to i would expect ki zyada se zyada power bdheeee hence m koshish kruga max range tk phoch paeee

toh aap greedy khelo eg: 1,2,4,5,0 station h to 1 p add krne se better h i+r th city p jitni min ko need thi (isse zyada kia to range se bhr hojaega min min hi rhega firr) utna daal dunga....
usse bdh jaegaaa
so diff array meeee fydaa ye hgoaa: ki right and left i+2*r right h and left h i .....bss firrr
diff array se pwoer b leloge and range change me bhi help hogi....
 

so overall tc: n*log(sum);
//for copy Arrays.copyOf(diff, n) or diff.clone()


class Solution {
    long diff[];
    int n;

    public boolean check(long mid, int r, int k){
        long temp[]=diff.clone();
        long cumSum=0;

        for(int i=0;i<n;i++){
            cumSum+=temp[i];
            if(cumSum<mid){
                long need=mid-cumSum;
                if(need>k) return false;
                k-=(int)need;
                cumSum+=need;
                if((i+2*r+1)<n)temp[i+2*r+1]-=need;
            }
        }
        return true;
    }

    public long maxPower(int[] stations, int r, int k) {
        n=stations.length;
        long low=Integer.MAX_VALUE;
        long high=0;
        long result=0;

        diff=new long[n];
        for(int i=0;i<n;i++){
            low=Math.min(low,(long)stations[i]);
            high+=stations[i];
            diff[Math.max(0,i-r)]+=stations[i];
            if((i+r+1)<n) diff[i+r+1]-=stations[i];
        }
        high+=k;

        while(low<=high){
            long mid=high+(low-high)/2;
            if(check(mid,r,k)){
                result=mid;
                low=mid+1;
            }else{
                high=mid-1;
            }
        }

        return result;
    }
}

this will be our approach bhaiii 
 */
