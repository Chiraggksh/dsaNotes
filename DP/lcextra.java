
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

/* lc 3336: find number of sub with equal gcd

bhaii simple si baat h terko elements yaa to seq 1 me dalne h ya seq 2 mee and yaa fir nii dalnee so 3 options h ....for every idx so jaha kahi bhi options ajaee dimaag ghum jana chahiee ki aree ye to recursion se hogaaa
too bss teeno option krtee jao jse hi end element p ajate ho just check ki khali ni h seq1 and seq 2 and then gcd dkhlenaa ki kaisa h kaisaa ni

store krne ki zrurt b ni hme to seedha gcd chahiee naa bhaiii'
tohhh meree bhaii main approach yehi hogii: recursion lgaa normal and isko memoise bhi krrskta h tu heina 

hence recursion code://

class Solution {
    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }

    public int helper(int nums[],int idx, int first, int second){
        if(idx==nums.length){
            if(first!=0 && second!=0 && first==second){
                return 1;
            }else{
                return 0;
            }
        }
        int count=0;
        count+=helper(nums,idx+1,first,second);
        count+=helper(nums,idx+1,gcd(first,nums[idx]),second);
        count+=helper(nums,idx+1,first,gcd(second,nums[idx]));
        return count;
    }
    public int subsequencePairCount(int[] nums) {
        return helper(nums,0,0,0);
        
    }
}

subseq ki btt h tooo memoise bhi krrskta h 3 cheeze change hori h:

memoise:
class Solution {
    int dp[][][]=new int[201][201][201];
    int mod=(int) 1e9+7;

    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }

    public int helper(int nums[],int idx, int first, int second){
        if(idx==nums.length){
            if(first!=0 && second!=0 && first==second){
                return 1;
            }else{
                return 0;
            }
        }
        if(dp[idx][first][second]!=-1){
            return dp[idx][first][second];
        }
        int count=0;
        count+=helper(nums,idx+1,first,second)%mod;
        count+=helper(nums,idx+1,gcd(first,nums[idx]),second)%mod;
        count+=helper(nums,idx+1,first,gcd(second,nums[idx]))%mod;
        return dp[idx][first][second]=(count%mod);
    }
    public int subsequencePairCount(int[] nums) {
        for(int i=0;i<dp.length;i++){
            for(int a[]:dp[i]){
                Arrays.fill(a,-1);
            }
        }
        return helper(nums,0,0,0);
        
    }
}

ye tle dera tha hence optimised approach
class Solution {
    int dp[][][];
    int mod=(int) 1e9+7;

    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }

    public int helper(int nums[],int idx, int first, int second){
        if(idx==nums.length){
            if(first!=0 && second!=0 && first==second){
                return 1;
            }else{
                return 0;
            }
        }
        if(dp[idx][first][second]!=-1){
            return dp[idx][first][second];
        }
        long count=0;
        count=(count+helper(nums,idx+1,first,second))%mod;
        count=(count+helper(nums,idx+1,gcd(first,nums[idx]),second))%mod;
        count=(count+helper(nums,idx+1,first,gcd(second,nums[idx])))%mod;
        return dp[idx][first][second]=(int)count;
    }
    public int subsequencePairCount(int[] nums) {
        int maxValue=Arrays.stream(nums).max().getAsInt();
        int n=nums.length;
        dp=new int[n+1][maxValue+1][maxValue+1];
        for(int i=0;i<dp.length;i++){
            for(int a[]:dp[i]){
                Arrays.fill(a,-1);
            }
        }
        return helper(nums,0,0,0);
        
    }
}

bottom up approach:
 dp[n+1][maxValue+1][maxValue+1] bhi leeskte ho vaiii
tc: n*maxEl*maxEl;

class Solution {
    int dp[][][];
    int mod=(int) 1e9+7;

    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public int subsequencePairCount(int[] nums) {
        int maxValue=Arrays.stream(nums).max().getAsInt();
        int n=nums.length;
        dp=new int[n+1][maxValue+1][maxValue+1];
        for(int i=0;i<=maxValue;i++){
            for(int j=0;j<=maxValue;j++){
                if(i!=0 && j!=0 && i==j) dp[n][i][j]=1;
                else dp[n][i][j]=0;
            }
        }

        for(int i=n-1;i>=0;i--){
            for(int j=maxValue;j>=0;j--){
                for(int k=maxValue;k>=0;k--){
                    long count=0;
                    count=(count+dp[i+1][j][k])%mod;
                    count=(count+dp[i+1][gcd(nums[i],j)][k])%mod;
                    count=(count+dp[i+1][j][gcd(nums[i],k)])%mod;
                    dp[i][j][k]=(int) count;

                }
            }
        }
        return dp[0][0][0];
        
    }
}

teesra approach bhi h janaab iskaa:
improving bottom up:

jb b t[i][first][second] nikaalre hooo i+1 se to vahi space optimised approach bhaii

class Solution {
    int next[][];
    int mod=(int) 1e9+7;

    public int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public int subsequencePairCount(int[] nums) {
        int maxValue=Arrays.stream(nums).max().getAsInt();
        int n=nums.length;
        next=new int[maxValue+1][maxValue+1];

        for(int i=0;i<=maxValue;i++){
            for(int j=0;j<=maxValue;j++){
                if(i!=0 && j!=0 && i==j) next[i][j]=1;
                else next[i][j]=0;
            }
        }

        for(int i=n-1;i>=0;i--){
            int curr[][]=new int[maxValue+1][maxValue+1];
            for(int j=maxValue;j>=0;j--){
                for(int k=maxValue;k>=0;k--){
                    long count=0;
                    count=(count+next[j][k])%mod;
                    count=(count+next[gcd(nums[i],j)][k])%mod;
                    count=(count+next[j][gcd(nums[i],k)])%mod;
                    curr[j][k]=(int) count;

                }
            }
            next=curr;


        }
        return next[0][0];
        
    }
}
 */