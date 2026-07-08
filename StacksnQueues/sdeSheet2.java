
/* next smaller element:

class Solution {

    // Function to find next smaller element using stack
    public int[] nextSmallerElement(int[] arr) {
        int n = arr.length;

        // Stack to keep potential next smaller elements
        Stack<Integer> st = new Stack<>();

        // Initialize result array with -1
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Pop elements from stack that are not smaller
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }

            // If stack not empty, top is the next smaller element
            if (!st.isEmpty()) {
                ans[i] = st.peek();
            }

            // Push current element to stack
            st.push(arr[i]);
        }

        // Return result
        return ans;
    }
}

nge ki hi trhhh h yee qosan

 */

/* largest rectangle in histogram

brute approach kya hogii bhaii hrr ek indx p jaa and keep on checking till the smallest number is encountered from both left and right and hrr idx ke el kaa max nikalta jaa
ab iss approach ko dkhte hi intuition dhyaan me agyi ki mkccc yee to previous smallest element and next smallest element dhundnaa chahraa h bss  

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int left[]=new int[n];
        int right[]=new int[n];
        Stack <Integer> s=new Stack<>();

        //nsl
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            left[i]=s.isEmpty()?-1:s.peek();

            s.push(i);
        }

        s.clear();

        //nsr
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            right[i]=s.isEmpty()?n:s.peek();

            s.push(i);
        }

        int maxarea=0;
        for(int i=0;i<n;i++){
            int height=heights[i];
            int width=right[i]-left[i]-1;
            int area=height*width;

            maxarea=Math.max(area,maxarea);

        }

        return maxarea;
    }
}

and this will be our codee good simple and intuitive approach
isme tc: 0(3n) and sc0(3n)

optimised approach 2: if asked can u do in single pass?
puraa data to chahiee hi naa bhaiii 

woww kya next level cheez seekhi h bhaiii...
bhaiii pse rkhnee lgee hum ek loop me pse bnaane lgee and then bnate rhege as loong as hum pop na krre ho if pop krre h means that el in stack is greater than the element at i indx heina...so hme nse and pse dono milgyee so bss lgado formula that is the intuition
bs ek edge case if iteration k bdd fir b el bche h means there are no nse at right hence n lenge uska 

tc 0(2n) and sc 0(n)

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer> st=new Stack<>();
        int max=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                int el=heights[st.pop()];
                int nse=i;
                int pse=st.isEmpty()? -1: st.peek();
                max=Math.max(max, el*(nse-pse-1));
            }
            st.push(i);
        }

        while(!st.isEmpty()){
            int el=heights[st.pop()];
            int nse=n;
            int pse=st.isEmpty()?-1:st.peek();

            max=Math.max(max, el*(nse-pse-1));

        }

        return max;

    }
} this will be code 
 */

/* rotten oranges:
normal bfs lgegii
this is my first time code:

class Solution {
    class Pair{
        int row;
        int col;
        int ctr;

        public Pair(int row, int col, int ctr){
            this.row=row;
            this.col=col;
            this.ctr=ctr;

        }
    }

    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int dx[]=new int[]{-1,0,1,0};
        int dy[]=new int[]{0,1,0,-1};
        int total=0;
        int count=0;

        int m=grid[0].length;
        Queue<Pair> q=new LinkedList<>();
        int ans[][]=new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[i][j]=grid[i][j];
                if(grid[i][j]==1){
                    count++;
                }
                if(grid[i][j]==2){
                    q.add(new Pair(i,j,0));
                }
                
            }
        }

        int min=0;
        while(!q.isEmpty()){
            Pair p=q.remove();
            int r=p.row;
            int c=p.col;
            int ctr=p.ctr;
            min=Math.max(min,ctr);

            for(int i=0;i<dx.length;i++){
                int nrow=r+dx[i];
                int ncol=c+dy[i];

                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && ans[nrow][ncol]==1){
                    ans[nrow][ncol]=2;
                    total++;
                    
                    q.add(new Pair(nrow,ncol,ctr+1));
                }
            }
        }

        if(total<count) return -1;

        return min;

        
    }
}

and tuf me b same hi mne change abhi ye kiaa ki last ek or loop lgane ki zroort ni h bhaii rather count phle hi rkhlowww as simple as thatt sb hojaegaa

 */

/* celebrity problem
https://www.geeksforgeeks.org/problems/the-celebrity-problem/1

bhaiii normal brute force to yee hogi

class Solution {
    int n; 
  
    public int celebrity(int mat[][]) {
        // code here
        n=mat.length;
        
        for(int i=0;i<n;i++){
            boolean celebrity=true;
            for(int j=0;j<n;j++){
                if(mat[j][i]==0){
                    celebrity=false;
                    break;
                }
            }
            if(!celebrity) continue;
            
            for(int j=0;j<n;j++){
                if(i!=j && mat[i][j]==1){
                    celebrity=false;
                    break;
                }
            }
            
            if(celebrity){
                return i;
            }
        }
        
        
        return -1;
    }
}

striver ki brute approach bhi sahi thi pura traverse kroww : if (i,j)==1 tb 2 array hongi know me and i know: value dalte jaoo if knowme==n-1 and iknow==0 vahi hmara anss hogaaa

there can be only one anss kyuki n-1 log jante hogee kisi na kisiko so only 1 celebrity so either 0 or 1
iski tc thodi kamm and sc thodi zyadaa

okay optimal approach kyaa kehrii h bhaii simple si btt h --> mjhe pta h celebrity 0 to n-1 me se hi hoga heinaa and ek hi hoskta h 
so simple top rkhege 0 p and bottom rkhege n-1 row p and then check if top knows bottom if yes then top cant be a celebrity so top++ and bottom b check does bottom knows top if yes then -- krdoww
jse hi top==bottom then check horizontal and vertical ki schme vahi h naa

so tc: 0(2n) and sc: 0(1) as simple as that

code:
class Solution {
    int n; 
  
    public int celebrity(int mat[][]) {
        // code here
        n=mat.length;
        int top=0;
        int bottom=n-1;
        
        while(top<bottom){
            if(mat[top][bottom]==1) top++;
            else bottom--;
            
        }
        
        for(int i=0;i<n;i++){
            if((i!=top && mat[top][i]==1) || (i!=top && mat[i][top]==0)) return -1;
        }
        return top;
        
        
    }
} 

else bottm -- islie kyuki if top valid h to baki ni hoskte hence seedha bottom -- krdo
 */

/* maximum of minimum of every window size

bhaiii ek to normal brute approach lga skte h n^3 or n^2 approach mee yaa fir intuition dkhh janaab.....saaf seedhi btt jse jse m k size bdhata jauga
min to min valuee ati jaegii.....dheere dheeree eg 10,20,30 in 1-1 window size kaa ans aega 10,20,30 now if i increase window size ye pakka h ki valuee bdh to skti nii....km hi hoskti h heinaaa ya equal hoskti h kyuki for each window size we will be taking minimum first bss firr
think in this direction so overall i can conclude my ans would be like decreasing

now i go with array nd m check krtaaa hu all possible sizes jisme meraa jo arr[i] h vo min h....for eg arr[0] 7 idx tk min h....to hum map me store krlegee if by any chance we get ki bhaiji 7 idx p 10 se zyada valuee ari h so we will change it as simple as that
sari values ni milegi isse but major miljaegii...
nd then u just do ans[i]=max(ans[i] from map ,ans[i+1]) iterating backwards kyuki ans yaa to bda hoga yaa similar to that as simple as thatt

so for x el i need to check x1 and x2 where x1< x and x2<x means pse and nse nikaalnaa h good approach


class Solution {
    public ArrayList<Integer> maxOfMins(int[] arr) {
        // code here
        int n=arr.length;
        int pse[]=new int[n];
        int nse[]=new int[n];
        
        Stack<Integer> st=new Stack<>();
        
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            pse[i]=st.isEmpty()? -1: st.peek();
            st.push(i);
        }
        
        st.clear();
        
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            nse[i]=st.isEmpty()? n: st.peek();
            st.push(i);
        }
        
        int ans[]=new int[n];
        
        for(int i=0;i<n;i++){
            int windowSize=nse[i]-pse[i]-1;
            ans[windowSize-1]=Math.max(ans[windowSize-1],arr[i]);
        }
        
        for(int i=n-2;i>=0;i--){
            ans[i]=Math.max(ans[i],ans[i+1]);
        }
        
        ArrayList<Integer> list=new ArrayList<>();
        for(Integer a: ans) {list.add(a);}
        return list;
    }
}

this willl be codee bhaijiii good learningg

 */

/* 
 */