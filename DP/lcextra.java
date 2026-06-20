package dsaNotes.DP;

/* lc: 2770

bhai simple mne recursion dkhi ki yaha to options explore krne h hence recursion lgegii

f(arr,idx){
if(i==n-1) return 0;
vrna for(i=idx+1 to n){
   if(condition)...steps=f(arr,i) -> max me steps ki max value stored
}

return max;
}

as ek hi state change hori h toh we will take 1d array

class Solution {
    int n;

    public int solve(int arr[],int idx, int target,int dp[]){
      if(idx==n-1){
        return dp[idx]=0;
      }

      if(dp[idx]!=Integer.MIN_VALUE){
        return dp[idx];
      }
      int max=Integer.MIN_VALUE;

      for(int i=idx+1;i<arr.length;i++){
        if(Math.abs(arr[idx]-arr[i])<=target){
            int a=1+solve(arr,i,target,dp);
            max=Math.max(max,a);
        }
      }

      return dp[idx]=max;
    }

    public int maximumJumps(int[] nums, int target) {
        n=nums.length;
        int dp[]=new int[n+1];

        Arrays.fill(dp,Integer.MIN_VALUE); //-1 ni krrskte as it is valid ans possibility

        int result=solve(nums,0,target,dp);

        return result<0? -1: result;
    }
}
 */

/* value of nth value after k seconds lc 3179

now here is this thing bhaii: phle u can use recursion

class Solution {
    public int func(int n,int k){
        if(n==0) return 0;
        else if(k==0) return 1;

        return func(n-1,k)+func(n,k-1);

    }
    public int valueAfterKSeconds(int n, int k) {
        return func(n,k);
        
    }
} but ye exponential jaegaa hence tc: 2^(n+k) rightt

so better hoga m dp use kruu
either memoisation or iterative dp

so memoisation code was this:
class Solution {
    int mod=(int) 1e9+7;
    public int func(int n,int k,int dp[][]){
        if(n==0) return 0;
        else if(k==0) return 1;

        if(dp[k][n]!=-1) return dp[k][n];

        return dp[k][n]=(func(n-1,k,dp)+func(n,k-1,dp))%mod;

    }
    public int valueAfterKSeconds(int n, int k) {
        int dp[][]=new int[k+1][n+1];
        for(int[] row : dp){
        Arrays.fill(row, -1);
    }
        return func(n,k,dp);
        
    }
}

now iterative is much better suited and fast it is so

class Solution {
    int mod=(int) 1e9+7;
    public int valueAfterKSeconds(int n, int k) {
        int dp[]=new int[n+1];
        Arrays.fill(dp,1);

        for(int i=1;i<=k;i++){
            for(int j=1;j<n;j++){
                dp[j]=(dp[j-1]+dp[j])%mod;
            }

        }
        return dp[n-1];
    }
}

here tc:0(n*k) and sc:0(n) thats ittt
 */

/* word break lc 139 and 140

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

this is the recursion code now memoising and tabulation

memoisation:
bhaii idx p change hora h heina and my main work iss ki yee dkhu ki for eg ek call aai or usne 4 idx p check krliaa now if other call aai orr dobara 4 idx p jari h to brr br compute na krna pde
seedha vo memoise krkek btadee ki janaaab 4 idx k bdd apko ans true milega yaa false milegaaa as overlapping problem h same string hi to h ...usi ke same index honge and ek idx k bare m pta lggya hme to easyy peasyyy 
class Solution {
    HashSet<String> set=new HashSet<>();
    int n;
    Boolean dp[];

    public boolean helper(String s, int idx){
        if(idx==n) return dp[idx]=true;
        if(set.contains(s.substring(idx,n))) return dp[idx]=true;
        if(dp[idx]!=null) return dp[idx];


        for(int i=idx;i<n;i++){
            if(set.contains(s.substring(idx,i+1)) && helper(s,i+1)) return dp[idx]=true;
        }
        return dp[idx]=false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        n=s.length();
        for(String word: wordDict){
            set.add(word);
        }
        dp=new Boolean[n+1];
        

        if(helper(s,0)) return true;
        return false;
        
    }
}

bss yee chnage kia ki boolean ki jagah Boolean use kia thats itt isse null bhi dkhskta hu m and tc: ek to idx check krrskta hu m 0(n) and yee hrr call me kr rha hu so 0(n*n)
and hrr idx ko solve krne ke lieee we needed 0(n) isiliee n*n means n^2 hgyaa yee and with this substring b lgri to overall 0(n^3)

 */