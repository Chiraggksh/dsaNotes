package dsaNotes.RecursionBacktracking;

import java.util.*;

//Leetcode 3577 -> 
/*
You are given an array complexity of length n.

There are n locked computers in a room with labels from 0 to n - 1, each with its own unique password. The password of the computer i has a complexity complexity[i].

The password for the computer labeled 0 is already decrypted and serves as the root. All other computers must be unlocked using it or another previously unlocked computer, following this information:

You can decrypt the password for the computer i using the password for computer j, where j is any integer less than i with a lower complexity. (i.e. j < i and complexity[j] < complexity[i])
To decrypt the password for computer i, you must have already unlocked a computer j such that j < i and complexity[j] < complexity[i].
Find the number of permutations of [0, 1, 2, ..., (n - 1)] that represent a valid order in which the computers can be unlocked, starting from computer 0 as the only initially unlocked one.

Since the answer may be large, return it modulo 109 + 7.

Note that the password for the computer with label 0 is decrypted, and not the computer with the first position in the permutation.


SOLUTION: saaf seedhi btt pencho iska mtlb arr[0] se koi bhi chota ya uske braabr element ni hona chahie heina? agarr bda hoga toh aram se arr[0] se unlock hojaega and any permutation can be done 
           so very ezzz concept 
 */

class Complexity {
    public int countPermutations(int[] complexity) {
        long result =1;
        long mod=1_000_000_007L;
        int n=complexity.length;
        for(int i=1;i<n;i++){
            if(complexity[i]<=complexity[0]){
                return 0;
            }
            result=(result*i)%mod;
        }

        return (int) result;
        
    }
}

//all concepts related to subsets (subset 1 and subset 2)

/* subset 1 bolta h ki array die honge find sum of all subsets in ascending order lets tryy 


finding subsets of array and listing all:
leetcode 78: 

ye toh tha mera previous code:
class Solution {

    public static void func(List<Integer>curr,int nums[],List<List<Integer>> result, int i){
            if(i==nums.length){
                result.add(new ArrayList<>(curr));
                return;
            }
            func(curr,nums,result,i+1);
            curr.add(nums[i]);
            func(curr,nums,result,i+1);
            curr.remove(curr.size()-1);
            }


  
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        func(curr,nums,result,0);
        return result;
        
    }
}


array di hui h mjheee uske subsets ka sum nikaalkee detaa h to iski tc dkhege abhi but yee to pkka h sc 0(n) ni hogii it would be around 2^n
ekk brute tarikaa hota h power set kaa jisme meri tc:0(2^n*n) means extra space orr add up horaa h sooo our main work iss ki extra space naa hoeee
hence we useee recursion....

recursion approach:
class Solution {
    // Helper function to recursively find subset sums
    public void findSums(int index, int currentSum, int[] arr, List<Integer> sums) {
        if (index == arr.length) {
            sums.add(currentSum);
            return;
        }

        // Include current element
        findSums(index + 1, currentSum + arr[index], arr, sums);

        // Exclude current element
        findSums(index + 1, currentSum, arr, sums);
    }

    public List<Integer> subsetSums(int[] arr) {
        List<Integer> sums = new ArrayList<>();
        findSums(0, 0, arr, sums);
        Collections.sort(sums);
        return sums;
    }
}

isme dp lgg to skta h but koi fydaa ni hogaa bhaiii as same kbhi hoga hi ni 

SUBSET 2: nums array di hui h but usme duplicate elements h our work iss ki duplicate subsets naa aee so how can we lets see

pick and non pick 2^n subsets and set me daldooo but isme tc orr jaegii 2^mlog2^m extraa heinaa
so how can we optimise it?

phle set vala tarikaaa
class Solution {
    // Recursive helper to find all subsets
    public void findSubsets(int ind, int[] nums, List<Integer> ds, Set<List<Integer>> result) {
        // Base case: if all elements are considered, add the subset to the result set
        if (ind == nums.length) {
            result.add(new ArrayList<>(ds));
            return;
        }

        // Choice 1: Include the current element
        ds.add(nums[ind]);
        findSubsets(ind + 1, nums, ds, result);
        // Backtrack by removing the element to explore the other path
        ds.remove(ds.size() - 1);

        // Choice 2: Do not include the current element
        findSubsets(ind + 1, nums, ds, result);
    }

    // Main function to get all unique subsets
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        // Sort the array to handle duplicates consistently
        Arrays.sort(nums);
        findSubsets(0, nums, new ArrayList<>(), result);
        
        // Convert the set to a list for the final output
        return new ArrayList<>(result);
    }
}

iski tc: n^2 * 2^n kyuki recursive calls ke sath sathh set me b dalree h

now optimal way: bhaii simplee si btt h apni array lee jse 1,2,2,2,3,3 toh jb recursive call chlegii to check ki 1 size ki list bnara hu to 1 hgya h? ni hua to krow call else no....2 ek brr call hgyi to brr brr krne ki zrurt ni h
ek hi brr chlega hencee kch aisa way sochnaa h
ek size ki list bnaree h to 1,2,3 and then 1,2 to 1,2 dusra koi ni leeskte hum so every level will make sure 0,1,2,size elements bnree h butt isme bhi not duplicate
like for eg: 1,2,2,2,3,3 aisa hoga to phlee first element p jaegaa and iske sare subsets generate krega bhaii 1..1,2..1,2,3.. and over kyuki ye duplicates element p continue krra h simple andd 
tc: worst case ki sare subsets bnjaegeee so 0(2^n) and sorting +nlogn

so we can say in other terms this is other way of finding subsets than take and non take method one
class Solution {

    public void helper(List<List<Integer>> ans, List<Integer> curr, int idx, int nums[]){
        ans.add(new ArrayList<>(curr));
        for(int i=idx;i<nums.length;i++){
            if(i!=idx && nums[i]==nums[i-1]) continue;
            curr.add(nums[i]);
            helper(ans,curr,i+1,nums);
            curr.remove(curr.size()-1);
        }

    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        helper(ans,curr,0,nums);
        return ans;
    }
}

 */

// all concepts related to combination
/*

combination 1 lc 39 : bhai simple si baat h terko array di hui h ur work is to find those subsets or those elements jisse target bnjae 
agarrr m sirf ek brr lee skta element to brr brr aage jaata but heree u can take any time jitna chahtee hoii.....toh usi idx p rhega in take just sum change hojaegaaa

recursive method approach : tc: 2^k*k (*k kyukii isme same idx p jaraa hu ds me store bhi horii h)
sc: depnds on no of combination k*x  

class Solution {

    public void helper(List<List<Integer>> ans, List<Integer> curr, int candidates[],int sum, int idx){
        if(idx==candidates.length){
            if(sum==0) ans.add(new ArrayList<>(curr));
            return;
        }
        helper(ans,curr,candidates,sum,idx+1);
        if(candidates[idx]<=sum){
            curr.add(candidates[idx]);
            helper(ans,curr,candidates,sum-candidates[idx],idx);
            curr.remove(curr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();

        helper(ans,curr,candidates,target,0);
        return ans;
    }
}

this is the code:
now combination2 kyaa bolrhaa h lc 40 : array di hui h and ek target dia hua h find all unique combinations in candidates and each number would be used once and main catch ki lexographical order me store hone chahiee ki 1,1,1,2,2 h and target is 4 toh just 2 1,1,2 and 2,2 anss hogaa 1,2,1 ni hoskta as vsa sorted form me h

how will you?
brute force me 2 changes: jisme same idx p jare ho uski jagah just do idx+1 and apna hashset me store kroww sort krkeee thats it
tc: 2^n * k * log set sizee thatsss itt

so modify recursion

class Solution {

    public void helper(List<List<Integer>> ans, List<Integer> curr, int candidates[], int target, int idx){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=idx;i<candidates.length;i++){
            if(i>idx && candidates[i]==candidates[i-1]) continue;
            if(candidates[i]>target) break;
            curr.add(candidates[i]);
            helper(ans,curr,candidates,target-candidates[i],i+1);
            curr.remove(curr.size()-1);
        }

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        Arrays.sort(candidates);
        helper(ans,curr,candidates,target,0);
        return ans;
    }
}
this will be our sorted codee huihuihui thats itt same subset vala approach and we are good to go ;) tc 2^n * k and sc depends on combinations number
 */

//All concepts related to permutation: 

/*
See i was given an array =[1,2,3] mera main kaam bss ye tha ki normally iske jitne bhi permutations hoskte h i given them to you so how can i
[1,2,3][1,3,2][2,1,3][2,3,1][3,1,2][3,2,1] -> n! cases bnege

we can generate a recursion tree for this as well ki pehle ek element lo then aage function call kro -> 
First approach is ki ek boolean array bnalo jo ki visited ko naape rkhega and check krega so best we will do is agar element visited ni h toh hm visit krege and list me add krege
and then again function call krege thats itt-> and then vahi normal base case and backtrack ka logic ki list se remove and visited unmarked kyuki aage ke cases bhi check krne hmkoo

isse iski tc: 0(n!*n) and sc:0(n)
 */

class Permutation1 {

    public void helper(List<List<Integer>> ans, boolean used[],List<Integer> temp,int nums[]){

        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp)); //new arraylist islie as temp is just a reference
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(!used[i]){
                used[i]=true;
                temp.add(nums[i]);

                helper(ans,used,temp,nums);

                temp.remove(temp.size()-1); //backtracking logic ye vala h
                used[i]=false;
            }
        }


    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        boolean used[]=new boolean[nums.length];
        helper(ans,used,new ArrayList<>(),nums);
        return ans;
        
    }
}

//alternate approach
/*
Alternate approach for this can be ki extra space na lge so we can use the concept of swapping elements and jse jse element swap hote rhe hmara idx++ hote rhe (see register for more clarity)

 */

class Permutations2 {

    public void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public void helper(List<List<Integer>> ans, int idx ,int nums[]){

        if(idx==nums.length){
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                temp.add(nums[i]);
            }
            ans.add(temp);
            return;
            
        }

       for(int i=idx;i<nums.length;i++){
        swap(nums,i,idx);
        helper(ans,idx+1,nums);
        swap(nums,i,idx);
       }


    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        helper(ans,0,nums);
        return ans;
        
    }
}

/* palindrome partitioning lc 131

string di hui h return all possible palindromes jo vo bnaaskta h partition krnaa h bhaiii ki sare palindorm hoe
eg deta hu jse string hoe aabb --> to anss honge 
a,a,b,b
aa,b,b
a,a,bb
aa,bb 
these will be valid 
toh agar hum approach dkhein to yahi h first element k bdd partition ya aage elements if and only if they are palindrome tbhi and then we can call for function againn
kch aisaa sochnaa h 

so bss bhaii i can use substring concept and can check if vo substring palindrome bnri h tbhi separation hoga vrna ni

this will be recursion
class Solution {

    public boolean isPalindrome(String s, int start, int end){
        while(start<=end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;

    }

    public void helper(List<List<String>> ans, List<String> curr, String s, int idx){
        if(idx==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<s.length();i++){
            if(isPalindrome(s,idx,i)){
                curr.add(s.substring(idx,i+1));
                helper(ans,curr,s,i+1);
                curr.remove(curr.size()-1);

            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        List<String> curr=new ArrayList<>();
        helper(ans,curr,s,0);
        return ans;
        
    }
}

i could have used dp here (dp on strings) but lets keep it for recursion as of noww and it worked well ;)
tc around: 0(2*n) not n^n kyuki tu hrr idx p 2 choice krra h cutt krna h yaa ni krna h 


 */

/* kth permutation sequence:

first way kya hogaa yahi bhaiii brute force use recursion to generate all permutation sequences and then get the number
u knw both waysss

n*n! hogaa and then when u sort 
or either i could have used next permutation concept like this :

class Solution {

    public void swap(int arr[], int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public void reverse(int arr[],int start,int end){
        while(start<=end){
            swap(arr,start,end);
            start++;
            end--;
        }

    }

    public String generatePermutation(int arr[],int k){
        int n=arr.length;
        for(int l=0;l<k-1;l++){
            int i=n-1;
            while(i>0 && arr[i]<arr[i-1]){i--;}
            if(i==0){
                Arrays.sort(arr);
                continue;
            }
            i--;
            int j=n-1;
            while(j>=0 && arr[j]<arr[i]){j--;}
            swap(arr,i,j);
            reverse(arr,i+1,n-1);
        }

        StringBuilder sb=new StringBuilder();
        for(Integer a:arr){
            sb.append(a);
        }
        return sb.toString();
        


    }
    public String getPermutation(int n, int k) {
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=i+1;
        }
        String s=generatePermutation(arr,k);
        
        return s;
        
    }
}

but optimal appraoch: isse iski tc:0(n for numbers me work)*n(for erasing) and sc:0(n)
jo m code btaugaa


class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> numbers=new ArrayList<>();
        int fact=1;
        for(int i=1;i<n;i++){
            fact=fact*i;
            numbers.add(i);
        }
        numbers.add(n);
        k=k-1;
        StringBuilder sb=new StringBuilder();

        while(true){
            int needed=k/fact;
            sb.append(numbers.get(needed));
            numbers.remove(needed);
            if(numbers.size()==0) break;
            k=k%fact;
            fact=fact/numbers.size();


        }

        return sb.toString();
    }
}

 */

/* sudoku solver

bhaii simple si btt h pure grid p traverse krow jaha b . miljaega udhr 1 to 9 jao and isSafe check krow if isSafe h toh bss likhdo and aage check krow and aage if ni aa paata to false return kradoo
and if true to zrurt hi ni else backtrack krkeee use htao orr baaki value check kroww thats ittt bhaijiii

class Solution {
    public boolean isSafe(char board[][], int row, int col, char digit){
        for(int i=0;i<9;i++){
            if(board[row][i]==digit) return false;
        }
        for(int i=0;i<9;i++){
            if(board[i][col]==digit) return false;
        }

        int startRow=3*(row/3);
        int startCol=3*(col/3);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[startRow+i][startCol+j]==digit) return false;
            }
        }

        return true;

    }

    public boolean helper(char[][]board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(char c='1';c<='9';c++){
                        if(isSafe(board,i,j,c)){
                            board[i][j]=c;
                            if(helper(board)) return true;
                            board[i][j]='.';
                        }
                    }
                    return false;
                }
            }
        }

        return true;
    }
    public void solveSudoku(char[][] board) { 
        helper(board);       
    }
}

iski tc: 0(9^(n^2)) hogi and sc 0(1) as same board p changes krre hum
 */

/* n queens:

bhaii n*n chess board h and queens is tarah se place krni h ki hrr row me ek queen, hrr col me ek and also diagonal me b ki queen 8 directions me naa kaatri ho 
so simple apprach apni ki col 1 to n queen place krta reh and jse hi ek p queen place row+1 p jake function lga and is safe mee sari jagah check ni krni as y are building iteratively
just check upper left and right diagonal and upper column thats itt

class Solution {

    public boolean isSafe(char board[][],int row, int col, int n){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q') return false;
        }

        int i=row-1;
        int j=col-1;

        while(i>=0 && j>=0){
            if(board[i][j]=='Q') return false;
            i--;
            j--;
        }

        i=row-1;
        j=col+1;
        while(i>=0 && j<n){
            if(board[i][j]=='Q') return false;
            i--;
            j++;
        }

        return true;
    }

    public void helper(char board[][],int row,List<List<String>> ans,int n){
        if(row==n){
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }

        for(int col=0;col<n;col++){
            if(isSafe(board,row,col,n)){
                board[row][col]='Q';
                helper(board,row+1,ans,n);
                board[row][col]='.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        char board[][]=new char[n][n];
        for(char[] row:board){
            Arrays.fill(row,'.');
        }
        List<List<String>> ans=new ArrayList<>();
        helper(board,0,ans,n);

        return ans;
    }
}

this will be our approach bhaiii
 */

/* m coloring problem

bhaii terko graph diaa hua h and m colors you need to fill with atmost m colors bss adjacent same ni hone chahiee yee h problem
iski tc: (n^m) as there are m options sc: 0(n) and stack space(0(n)) 


class Solution {
    
    public boolean isSafe(int node, int edges[][], int i, int color[]){
        for(int k=0;k<edges.length;k++){
            int firstEl=edges[k][0];
            int secondEl=edges[k][1];
            
            if(firstEl==node && color[secondEl]==i) return false;
            else if(secondEl==node && color[firstEl]==i) return false;
        }
        
        return true;
    }
    
    public boolean helper(int node, int edges[][], int v, int m,int color[]){
        if(node==v) return true;
        
        for(int i=1;i<=m;i++){
            if(isSafe(node,edges,i,color)){
                color[node]=i;
                if(helper(node+1,edges,v,m,color)) return true;
                color[node]=0;
            }
        }
        
        return false;
    }
    
    boolean graphColoring(int v, int[][] edges, int m) {
        // code here
        int color[]=new int[v];
        Arrays.fill(color,0);
        
        if(helper(0,edges,v,m,color)) return true;
        return false;
        
    }
}
this will be the code

 */

/* rat in a mazee

abe bhaii simple si btt h terkoo grid di hui h and if blocked ni h path too n-1,n-1 tk phochna h and if phoch jata h toh string me daldee thats itt....orr kchniii
normal graphs ki trh traversal tha bhaiii

class Solution {
    
    public boolean isSafe(int maze[][],int vis[][], int n, int row, int col){
        return (row>=0 && row<n && col>=0 && col<n && maze[row][col]==1 && vis[row][col]==0);
    }
    
    public void helper(int [][] maze, int vis[][], int n, ArrayList<String> ans, String s, int row, int col){
        if(row==n-1 && col==n-1){
            ans.add(s);
            return;
        }
        
        vis[row][col]=1;
        
        
        if(isSafe(maze,vis,n,row+1,col)){
            helper(maze,vis,n,ans,s+"D",row+1,col);
        }
        if(isSafe(maze,vis,n,row,col-1)){
            helper(maze,vis,n,ans,s+"L",row,col-1);
        }
        if(isSafe(maze,vis,n,row,col+1)){
            helper(maze,vis,n,ans,s+"R",row,col+1);
        }
        if(isSafe(maze,vis,n,row-1,col)){
            helper(maze,vis,n,ans,s+"U",row-1,col);
        }
        
        
        
        vis[row][col]=0;
        
    }
    
    
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n=maze.length;
        
        int vis[][]=new int[n][n];
        ArrayList<String> ans=new ArrayList<>();
        if(maze[0][0]==0) return ans;
        
        helper(maze,vis,n,ans,"",0,0);
        return ans;
    }
}

this is the logic: rather than looping tu u,d,l,r khud lgalee kyuki strings me b changes krne h and vis ek hi brr 1 krrr thats itt
and apna maze[0][0]==0 ho to return krde empty ye logic b add krdiooo and also lexographically me nikaalnaa h vo bhi dhyaan rkhio thats itt baaki cheeze going good acha tha question
 */

/* word break lc 139 and 140

okayyy bhaiii toh m socha ki iterative tarike se krtee h but the thing iss
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String word: wordDict){
            map.put(word,-1);
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            sb.append(s.charAt(i));
            if(map.containsKey(sb.toString())){
                map.put(sb.toString(),1);
                sb.setLength(0);
            }

        }

        for(String word:map.keySet()){
            if(map.get(word)==-1) return false;
        }
        return true;
    }
}

isme mjhe sirf ek brr hi todna h and usko check krna h ki vo element h bhi yaa ni
to intuition aari h ki brute approach apni recursion se horii h thatss itt
iski recursion ki tc : 0(2^n) kyuki hrr idx p 2 option yaa todo yaa naa todo thats itt

recursion code:
class Solution {
    HashSet<String> set=new HashSet<>();
    int n;

    public boolean helper(String s, int idx){
        if(idx==n) return true;
        if(set.contains(s.substring(idx,n))) return true;

        for(int i=idx;i<n;i++){
            if(set.contains(s.substring(idx,i+1)) && helper(s,i+1)) return true;
        }
        return false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        n=s.length();
        for(String word: wordDict){
            set.add(word);
        }

        if(helper(s,0)) return true;
        return false;
        
    }
}

now lets see memoisation and tabulation approach in dp section

word break 2: simple backtracking lgegiii bhaijaan 

first approach jo tere mind me aai haa vahi lgegi bss problem ye thi strings ko kse store and prev me krege to uska tarika dkha and baaki sorted hi kaam tha and space kaa dkhaa ksee add krskte h thats itt bhaii

class Solution {
    HashSet<String> set;
    int n;
    List<String> ans;

    public void helper(String s, int idx, String buildingString){
        if(idx==n){
            ans.add(buildingString);
            return;
        }

        for(int i=idx;i<n;i++){
            if(set.contains(s.substring(idx,i+1))){
                String prevString=buildingString;
                if(buildingString.length()!=0){
                    buildingString+=" ";
                }
                buildingString+=s.substring(idx,i+1);
                helper(s,i+1,buildingString);
                buildingString=prevString;

                
            }
        }
    }
    public List<String> wordBreak(String s, List<String> wordDict) {
        n=s.length();
        ans=new ArrayList<>();
        set=new HashSet<>();
        for(String st:wordDict){
            set.add(st);
        }

        helper(s,0,"");
        return ans;
        
    }
}

this is the codee

approach 2:

*/
