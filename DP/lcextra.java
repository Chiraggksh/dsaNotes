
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

/* count valid sequences: lc 4002

i self thought with dp and recursion and this is the approach

class Solution {
    int mod=(int) 1e9+7;
    int dp[][][];
    
    public int helper(int n, int k, int sum, int parity){

        if(k==0){
            if(sum==n && parity==1) return 1;
            else return 0;
        }

        if(dp[k][sum][parity]!=-1) return dp[k][sum][parity];
        
        int ans=0;
        for(int i=1;i<=n-sum-(k-1);i++){
            sum+=i;
            int newParity=parity;
            if(i%2==0) newParity=1;
            int further=helper(n,k-1,sum,newParity);
            if(further>0){
                ans=(ans+further)%mod;
            }
            sum-=i;
        }
        return dp[k][sum][parity]=ans;
    }
    public int countValidSequences(int n, int k) {
        dp=new int[k+1][n+1][2];
        for(int a[][]:dp){
            for(int b[]:a){

                    Arrays.fill(b,-1);
                
            }
        }
        return helper(n,k,0,0);
    }
} 

but actual solution: 

saaf seedhi btt bhaiii phle generate krlo sequences such that k size h and sum n and then check krlo if product even or odd and count krloo thats it

1st part: can we say n shd be distributed among k?: simple si btt bhaii combination lgegaaa and u can write it simply as n-1 C k-1 yehi formula hota h iska why not N c K? kyuki bhaiii value kch na kch honi chahiee u cant go with 0 sum it shd have positive integer
thats whyy

now how can we get even product? we need just one number even number so we would require atleast 1 even number so total ways- ways where all odd

so odd vale ka bhi formula hoga: (n-k)/2+k-1 C k-1 yee hoga second ka formulaa such that all are odd

iska bhi proof h bhaii tu khud bta odd numbers ko kse rkhta h 2*k-1 aisa kch heinaa ab jse k places h or agar if i want sare k places me odd aaee then formula would be

2k0-1 + 2k1-1 + 2k2-1 = n 
2(k0+k1+k2)-k=n
so sum= k0+k1+k2= n+k/2

ab hme krna h n-1 c r-1 aisa kch so it would (n+k/2)-1 so overall ese hi likha jaega formula mee: n-k/2 + k -1 C k-1 aisa kchhh


explanation for code: hm basically factorial nikaalre but vo bht bda hojaega...so we did factorial[i] ki array bnai of size n+1 and usme values daalte rhe mod kr krkee 0(n) isse 0(1) me nikal aegaaa solution abb
                      now foactorial to nikaal loge apko divide bhi to krna h heinaa how will u?: u cant do a/b %mod this is not accepted
                      u can do a* inverse(b) so we need n*inverse(r!) so inverse factorial stores 1/i! % mod

                      toh hmne ek toh factorial array bhrliaa and ek inverse factorial leliaa....inverse factorial end se start kiaa invfact[i]=invfact[i+1]*i+1 as 3! ka inverse hoga 4!/4 ka inverse and it would be 4*1/4!
                      and uska by little fermet method would be power(fact[n],mod-2)

                      fermet kyaa kehti h : if i ask 6/2 it is basically 6*inveres of 2....if u do 6/2mod7 it would be illegal so
                      multiplicative inverse dkho 2 ko kisse multiple kru ki 6 ajae....3 so we found multiplicate inverse

                      what is multiplicative inverse? find inverse of inverse of 3 % 7 it would be 3*x==1 (mod7) so it would be 5 ////3*5=15%7==1 hojaegaaa
                      inverse(3)=5

                      instead of doing 10/3 u can just do 10*5 mod 7 thats itt.....ye tha logic hmaraa
                      but hm iteraitive check to krege ni inverse check heina thats where fermet bhaiyaa aate h

                      it says if p is prime and a is not divisible by p....a^(p-1)=1 (modp)

                      and odd vale me condition means it only makes sense if n-k % 2==0 kyuki fir odd hojaega and points me jwb aegaa integer ni rhegaa 
                      

class Solution {
    int m=(int)1e9+7;
    long fact[];
    long invFact[];

    public long pow(long a, long b){
        long ans=1;
        while(b>0){
            if((b&1)==1){
                ans=(ans*a)%m;
            }
            a=(a*a)%m;
            b=b>>1;
        }
        return ans;
    }

    public void populate(int n){
        fact=new long[n+1];
        invFact=new long[n+1];
        fact[0]=1;
        for(int i=1;i<=n;i++){
            fact[i]=(fact[i-1]*i)%m;
        }

        invFact[n]=pow(fact[n],1L*m-2);
        for(int i=n-1;i>=0;i--){
            invFact[i]=(invFact[i+1]*(i+1))%m;
        }

    }

    public int nCr(int n, int r){
        if(r<0 || r>n) return 0;
        return (int) (((fact[n]*invFact[r])%m*invFact[n-r])%m);
    }

    public int countValidSequences(int n, int k) {
        populate(n);
        if(n==k) return 0;
        int allPossible=nCr(n-1,k-1);
        int allOdd=0;
        if((n-k)%2==0){
            allOdd=nCr(((n-k)/2)+k-1,k-1);
        }
    
        return (allPossible-allOdd+m)%m;
    }
}

so overall code would be like this bhaiiii


 */

/* lc 486: predict the winner:

good question it was bhaii phle m sochaa ki normal apnaa recursion code see ye krke dkhta hu:
class Solution {

    public boolean helper(int nums[],int i, int j,int score1, int score2, int turn){

        if(i>j){
            if(score1>=score2) return true;
            return false;
        }
        boolean leftTake;
        boolean rightTake;
        if(turn==0){
            leftTake= helper(nums,i+1,j,score1+nums[i],score2,(turn+1)%2);
            rightTake=helper(nums,i,j-1,score1+nums[j],score2,(turn+1)%2);
        }else{
            leftTake= helper(nums,i+1,j,score1,score2+nums[i],(turn+1)%2);
            rightTake=helper(nums,i,j-1,score1,score2+nums[j],(turn+1)%2);
        }

        if(leftTake || rightTake) return true;
        return false;
    }

    public boolean predictTheWinner(int[] nums) {
        int score1=0;
        int score2=0;
        int i=0;
        int j=nums.length-1;
        return helper(nums,i,j,score1,score2,0);
    }
}

iske bdd ek change kia tha ki player 1 kaa first action hi dono side dkhegaa baaki time optimally but vo b faileddd

so i thought ki 1 bhi dkhegaa and 2 bhi dkhegaa....jisme bhi chance h win ka vo dedega but question was saying ki optimally bhi khelgeeee vo
but thinkkk tu for eg player 1 h toh tu to chalo maximise krega apnaa chances of winning so what u do iss....aap apna both left and right options dkhte ho and check krtee hooo
left || right but jb playeer 2 ki bari aegii orr jb usne bari chali toh tum tbhi jeet skte ho jb both sides se jeetogee vrna ni kyukii vo to optimally khelegaa naa.....

class Solution {

    public boolean helper(int nums[],int i, int j,int score1, int score2, int turn){

        if(i>j){
            if(score1>=score2) return true;
            return false;
        }
        boolean leftTake;
        boolean rightTake;
        if(turn==0){
            leftTake= helper(nums,i+1,j,score1+nums[i],score2,(turn+1)%2);
            rightTake=helper(nums,i,j-1,score1+nums[j],score2,(turn+1)%2);
            return leftTake || rightTake;
        }else{
            leftTake=helper(nums,i+1,j,score1,score2+nums[i],(turn+1)%2);
            rightTake=helper(nums,i,j-1,score1,score2+nums[j],(turn+1)%2);
            return leftTake && rightTake;
        }
    }

    public boolean predictTheWinner(int[] nums) {
        int score1=0;
        int score2=0;
        int i=0;
        int j=nums.length-1;
        return helper(nums,i,j,score1,score2,0);
    }
}

this will be recursion code: now can we memoise this?
class Solution {
    int dp[][][];
    public int helper(int nums[],int i, int j,int score1, int score2, int turn){

        if(i>j){
            if(score1>=score2) return 1;
            return 0;
        }

        if(dp[i][j][turn]!=-1) return dp[i][j][turn];
        int leftTake;
        int rightTake;
        if(turn==0){
            leftTake= helper(nums,i+1,j,score1+nums[i],score2,(turn+1)%2);
            rightTake=helper(nums,i,j-1,score1+nums[j],score2,(turn+1)%2);
            return dp[i][j][turn]=(leftTake==1 || rightTake==1)? 1:0;

        }else{
            leftTake= helper(nums,i+1,j,score1,score2+nums[i],(turn+1)%2);
            rightTake=helper(nums,i,j-1,score1,score2+nums[j],(turn+1)%2);
            return dp[i][j][turn]=(leftTake==1 && rightTake==1)? 1:0;
        }
    }

    public boolean predictTheWinner(int[] nums) {
        int n=nums.length;
        dp=new int[n][n][2];

        for(int a[][]:dp){
            for(int b[]:a){
                Arrays.fill(b,-1);
            }
        }
        int score1=0;
        int score2=0;
        int i=0;
        int j=nums.length-1;
        if(helper(nums,i,j,score1,score2,0)==1) return true;
        return false;
    }
}

wrote this with dp changes(i,j,turn) only but there might be a case ki iss time p score 1 and score 2 alg alg h so wont workk
lets see mik bhaii approaches

mik bhaiyaa ne btayaa: jse hi optimally ki btt hoti h to think in optimal game strategy--> stone game 1,2,3 (2,3 imp yee krlee sort hojaegaaa)

for eg: (1,5,2) game strategy mee expect usseee worst expect krooo when it is your turn toh do your best....but if dusre ki barii h to expect the mini, worst from it...aisaaa main yahi cruxx h

yee jo bhaiyaa ne btayaa vo blkl hi algg approach h paijii....ki jb game thoery hoti h to apnaa to bestt kroo but samne vale se min expect krowww
so ap apna takei score and takej score lete ho....score at that idx and aage vala person 1 ke possible moves me se min nikaal le (kyuki player 2 apna best khelega) and apnaaa ese hi take j
and at the enddd apna best nikaal lee ki max konsaa h kyuki tu person1 h


good strategy:
class Solution {

    public int helper(int i, int j,int nums[]){
        if(i>j){
            return 0;
        }
        int takeI=nums[i]+Math.min(helper(i+2,j,nums),helper(i+1,j-1,nums));
        int takeJ=nums[j]+Math.min(helper(i+1,j-1,nums),helper(i,j-2,nums));
        return Math.max(takeI,takeJ);
    }
    public boolean predictTheWinner(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(Integer a:nums){
            sum+=a;
        }
        int score1= helper(0,n-1,nums);
        if((sum-score1)>score1) return false;
        return true;
    }
}

now u can memoise this:
class Solution {
    int dp[][];
    public int helper(int i, int j,int nums[]){
        if(i>j){
            return 0;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        int takeI=nums[i]+Math.min(helper(i+2,j,nums),helper(i+1,j-1,nums));
        int takeJ=nums[j]+Math.min(helper(i+1,j-1,nums),helper(i,j-2,nums));
        return dp[i][j]=Math.max(takeI,takeJ);
    }
    public boolean predictTheWinner(int[] nums) {
        int n=nums.length;
        dp=new int[n][n];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        int sum=0;
        for(Integer a:nums){
            sum+=a;
        }
        int score1= helper(0,n-1,nums);
        if((sum-score1)>score1) return false;
        return true;
    }
}

tc recursion: 2^n and memoise: n*n

iska ek orr recursion tarikaa hoskta h :

difference technique: ki player 1 = numsi-solve(i+1,j) and numsj-solve(i,j-1) aisaa krlee and then tu iska naa bss max nikaal lee jo max diff vahi tera anss 
aage jb player 2 ki baari aeegii tb b samee hi chlra hoga player 2 bhi optimally khelegeaaa maxdiff shd be >=0 (ye main func me check) thatsittt

class Solution {
public:
    int n;
    int t[23][23];
    
    //Player1 - Player2
    int maxDiff(vector<int>& nums, int l, int r) {
        
        if(l == r)
            return nums[l];
        
        if(t[l][r] != -1)
            return t[l][r];
        
        int take_left  = nums[l] - maxDiff(nums, l+1, r);
        int take_right = nums[r] - maxDiff(nums, l, r-1);
        
        return t[l][r] = max(take_left, take_right);
    }
    
    bool PredictTheWinner(vector<int>& nums) {
        n = nums.size();
        memset(t, -1, sizeof(t));
        return maxDiff(nums, 0, n-1) >= 0;
            
    }
};

 */

/* lc 354: russian doll envelope

longest increasing sequence: prerequisite h vo krow phle -> lc 300

 */

/* stone games variation: same like predict the winner: optimal game strategy 1,2,3,4,5,8,9

lc 877: memoised version done with same first approach like studied'

approach 1:
memoisation

class Solution {
    int dp[][];

    public int helper(int i, int j, int piles[]){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int takeI=piles[i]+Math.min(helper(i+2,j,piles),helper(i+1,j-1,piles));
        int takeJ=piles[j]+Math.min(helper(i+1,j-1,piles),helper(i,j-2,piles));
        return dp[i][j]=Math.max(takeI,takeJ);
    }
    public boolean stoneGame(int[] piles) {
        int sum=0;
        int n=piles.length;
        dp=new int[n][n];
        for(Integer a:piles) sum+=a;
        for(int a[]:dp) Arrays.fill(a,-1);
        int alice=helper(0,n-1,piles);
        if(sum-alice>=alice) return false;
        return true;
    }
}

approach 1 tabulation:
class Solution {
    int dp[][];

    public int helper(int i, int j, int piles[]){
        int takeI=piles[i]+Math.min(helper(i+2,j,piles),helper(i+1,j-1,piles));
        int takeJ=piles[j]+Math.min(helper(i+1,j-1,piles),helper(i,j-2,piles));
        return dp[i][j]=Math.max(takeI,takeJ);
    }
    public boolean stoneGame(int[] piles) {
        int sum=0;
        int n=piles.length;
        dp=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i>j) dp[i][j]=0;
                else if (i==j) dp[i][j]=piles[i];
            }
        }

        for(int i=n-1;i>=0;i--){
            for(int j=0;j<n;j++){
                int a=(i+2<n)? dp[i+2][j]:0;
                int c=(j-2>=0)? dp[i][j-2]:0;
                int b=(i+1<n && j-1>=0)? dp[i+1][j-1]:0;
                int takeI=piles[i]+Math.min(a,b);
                int takeJ=piles[j]+Math.min(b,c);

                dp[i][j]=Math.max(takeI,takeJ);


            }
        }
        
        for(Integer a:piles) sum+=a;
        int alice=dp[0][n-1];
        if(sum-alice>=alice) return false;
        return true;
    }
}

esehi appraoch 2
class Solution {
    int dp[][];
    public int helper(int piles[], int i, int j){
        if(i==j) return piles[i];
        if(dp[i][j]!=-1) return dp[i][j];
        int takeI=piles[i]-helper(piles,i+1,j);
        int takeJ=piles[j]-helper(piles,i,j-1);

        return dp[i][j]=Math.max(takeI,takeJ);
    }
    public boolean stoneGame(int[] piles) {
        int n=piles.length;
        dp=new int[n+1][n+1];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        int a=helper(piles,0,n-1);

        if(a>=0) return true;
        return false;
    }
}

bhai bhaii approach: best thing alice game start krri h.... alice can always pick all odd indices and all even indices....  either u can take all odd and all even
so alice hmesha jeetegeiii....jiska zyadaa to pick vo krlegiii
Dear Chirag, 
Apologies if I missed to mention in the video more about it.
Notice that,  n is even and the total is odd (Already given in the problem). Split the piles into even-indexed piles (0, 2, 4,.....) and odd-indexed piles (1, 3, 5,....). There are exactly n/2 of each. Since the total is odd, 
sum_even ≠ sum_odd, so one group is strictly larger. 
Alice simply picks that group which has larger sum. means ek possibility hmesha true hogi hence just return trueee ;)

STONE GAME 2:
vahi game thoery: when its your turn do best and when opponent expect worst....

one thing: u cant expect bob ki vo hmesha m tk hi sare elements lega....vo bhi to apnaa max dkhegaaa so loop should be for both so have function for both person
apni bari me max rkhnaa....and jb opponenet ho to minimum rkhnaa....

and result ko initialise ache se dhyaan se krna.....jb max lena h to -1 else min lena h to max lelenaaa




class Solution {
    int n;
    public int aliceScore(int person, int i, int m, int piles[]){
        if(i>=n) return 0; //i got error due to this thought there wont be base case needed but zrurt hogi bhaiii
        int result=(person==0)?Integer.MIN_VALUE:Integer.MAX_VALUE;
        int score=0;
        for(int x=1;x<=Math.min(2*m,n-i);x++){ //base case handled here coz fir yee score variable me dikkt degaaa islieee out of bounds chla jaega hence think logically
           if(person==0){
             score+=piles[i+x-1];
             result=Math.max(result,score+aliceScore(1,i+x,Math.max(x,m),piles));
           }else{
             result=Math.min(result,aliceScore(0,i+x,Math.max(x,m),piles));
           }
        }
        return result;
    }
    public int stoneGameII(int[] piles) {
        n=piles.length;
        return aliceScore(0,0,1,piles);
    }
}

memoised
class Solution {
    int n;
    int dp[][][];
    public int aliceScore(int person, int i, int m, int piles[]){
        if(i>=n) return 0; //i got error due to this thought there wont be base case needed but zrurt hogi bhaiii

        if(dp[person][i][m]!=-1) return dp[person][i][m];
        int result=(person==0)?Integer.MIN_VALUE:Integer.MAX_VALUE;
        int score=0;
        for(int x=1;x<=Math.min(2*m,n-i);x++){ //base case handled here
           if(person==0){
             score+=piles[i+x-1];
             result=Math.max(result,score+aliceScore(1,i+x,Math.max(x,m),piles));
           }else{
             result=Math.min(result,aliceScore(0,i+x,Math.max(x,m),piles));
           }
        }
        return dp[person][i][m]=result;
    }
    public int stoneGameII(int[] piles) {
        n=piles.length;
        dp=new int[2][n+1][n+1];
        for(int a[][]: dp){
            for(int b[]:a){
                Arrays.fill(b,-1);
            }
        }
        return aliceScore(0,0,1,piles);
    }
}

thats ittt

esehi approach 2: diff appraoch ni aa skti bhaii yahaa as u are heree finding score of alice not just "true" or "false"

STONE GAME 3: lc 1406

appraoch 1 with memo:

class Solution {
    int n;
    int dp[][];
    public int helper(int person,int i, int stoneValue[]){
      if(i>=n) return 0;
      if(dp[i][person]!=-1) return dp[i][person];
      int sum=0;
      int result=(person==0)? Integer.MIN_VALUE:Integer.MAX_VALUE;
      for(int x=1;x<=Math.min(3,n-i);x++){
         if(person==0){
            sum+=stoneValue[i+x-1];
            result=Math.max(result,sum+helper(1,i+x,stoneValue));
         }else{
            result=Math.min(result,helper(0,i+x,stoneValue));
         }
      }
      return dp[i][person]=result;
    }
    public String stoneGameIII(int[] stoneValue) {
        int sum=0;
        n=stoneValue.length;
        dp=new int[n][2];
        for(int a[]:dp) Arrays.fill(a,-1);
        for(Integer a: stoneValue) sum+=a;
        int aliceScore=helper(0,0,stoneValue);
        int bobScore=sum-aliceScore;
    
        if(bobScore>aliceScore) return "Bob";
        else if (bobScore==aliceScore) return "Tie";
        return "Alice";
    }
}

appraoch 2:

class Solution {
public:
    int n;
    vector<int> t;
    
    int solve(vector<int>& stoneValue, int i) {
        if(i == n)
            return 0;
        
        if(t[i] != -1)
            return t[i];
        
        t[i] = stoneValue[i] - solve(stoneValue, i+1);
        
        if(i+1 < n)
            t[i] = max(t[i], stoneValue[i] + stoneValue[i+1] - solve(stoneValue, i+2));
        
        if(i+2 < n)
            t[i] = max(t[i], stoneValue[i] + stoneValue[i+1] + stoneValue[i+2] - solve(stoneValue, i+3));
        
        return t[i];
    }
    
    string stoneGameIII(vector<int>& stoneValue) {
        n = stoneValue.size();
        t.resize(n+1, -1);
        
        int diff =  solve(stoneValue, 0);
        
        if(diff < 0)
            return "Bob";
        else if(diff > 0)
            return "Alice";
        
        return "Tie";
    }
};


//Approach-2 (Converting approach-1 to Bottom Up)
class Solution {
public:

    string stoneGameIII(vector<int>& stoneValue) {
        int n = stoneValue.size();
       
        vector<int> t(n+1);
        //t[i] = Alice - Bob
        
        for(int i = n-1; i>=0; i--) {
            
            t[i] = stoneValue[i] - t[i+1];
            
            if(i+2 <= n)
                t[i] = max(t[i], stoneValue[i] + stoneValue[i+1] - t[i+2]);
        
            if(i+3 <= n)
                t[i] = max(t[i], stoneValue[i] + stoneValue[i+1] + stoneValue[i+2] - t[i+3]);
        
        }
        
        int diff = t[0];
        if(diff < 0)
            return "Bob";
        else if(diff > 0)
            return "Alice";
        
        return "Tie";
    }
};


//Approach-3 (Convertin Approach-2 above to constant space)
class Solution {
public:

    string stoneGameIII(vector<int>& stoneValue) {
        int n = stoneValue.size();
       
        int a = 0;
        int b = 0;
        int c = 0;
        
        for(int i = n-1; i>=0; i--) {
            
            int result = INT_MIN;
            
            result = max(result, stoneValue[i] - b);
            
            if(i+2 <= n)
                result = max(result, stoneValue[i] + stoneValue[i+1] - b);
        
            if(i+3 <= n)
                result = max(result, stoneValue[i] + stoneValue[i+1] + stoneValue[i+2] - c);
            
            c = b;
            b = a;
            a = result;

        }
        
        int diff = a;
        if(diff < 0)
            return "Bob";
        else if(diff > 0)
            return "Alice";
        
        return "Tie";
    }
};


we can use memo and tabulation here 
iska recursion difference technique like stone game 1 ki trh krra h....
iske memo and tabulation se 0(n) and more optimised ki if i+1, i+2, i+3 hi chahiee to puri array kyu rkhee tc:0(n) and sc:0(1)



STONE GAME 4:
i wrote n^2 solution but it gave tle

NOTE: this is wrong code
class Solution {
    Boolean dp[][];
    public boolean helper(int player, int score){
        if(score<=0){
            if(player==1) return true;
            return false;
        }
        if(dp[player][score]!=null){
            return dp[player][score];
        }
        for(int i=1;i*i<=score;i++){
            int ans=i*i;
            if(helper((player+1)%2,score-ans)){
                return dp[player][score]=true;
            }
        }
        return dp[player][score]=false;
    }
    public boolean winnerSquareGame(int n) {
        dp=new Boolean[2][n+1];
        return helper(0,n);
    }
}


okayy got itt bhaii mneee isme min max algo to lgaii butt bob ka to logic hi ni likha ki jb bob ka recursion chlega to ksee kyaa krnaa
got it but one question when its bob turn...then okay i got that we are seeing in future that whatever gives me false means alice has won....so shouldnot i return true? .....for this why m i returning false?

so ans: 

class Solution {
    Boolean dp[][];
    public boolean helper(int player, int score){
        if(score<=0){
            if(player==1) return true;
            return false;
        }
        if(dp[player][score]!=null){
            return dp[player][score];
        }
        for(int i=1;i*i<=score;i++){
            int ans=i*i;
            boolean next=helper((player+1)%2,score-ans);

            if(player==0){
                if(next) {return dp[player][score]=true;}
            }else{
                if(!next){return dp[player][score]=false;}
            }
        }

        return dp[player][score]=player==0? false: true;
        
    }
    public boolean winnerSquareGame(int n) {
        dp=new Boolean[2][n+1];
        return helper(0,n);
    }
}

actual code yee hoga and logic ye h ki bhaii ye min max algo lgai h tune...jisme alice ki turn hogi to use bss ye dkhna h where is she winning
and jb bob ki bari aegi to usee bss ye dkhna h kahaa false aara h...if false agyaa to sorted baatcheet...return krdegaa false...
thats ittt

mik approach:
the main thing was optimally janaa h bhaiii person ki zrurt ni h bss apnaaa score ka work dkhh aage vala function false ana chahie bsss
do memo + bottom up

class Solution {
    Boolean dp[];
    public boolean helper(int n){
         if(n==0) return false;
         if(dp[n]!=null) return dp[n];
        for(int i=1;i*i<=n;i++){
            int ans=i*i;
            if(!helper(n-ans)) return dp[n]=true;
        }
        return dp[n]=false;
    }
    public boolean winnerSquareGame(int n) {
        dp=new Boolean[n+1];
        return helper(n);
    }
}
tc: o(n*sqrt(n))

tabulation:
class Solution {
    Boolean dp[][];
    public boolean helper(int player, int score){
        if(score<=0){
            if(player==1) return true;
            return false;
        }
        if(dp[player][score]!=null){
            return dp[player][score];
        }
        for(int i=1;i*i<=score;i++){
            int ans=i*i;
            boolean next=helper((player+1)%2,score-ans);

            if(player==0){
                if(next) {return dp[player][score]=true;}
            }else{
                if(!next){return dp[player][score]=false;}
            }
        }

        return dp[player][score]=player==0? false: true;
        
    }
    public boolean winnerSquareGame(int n) {
        dp=new Boolean[2][n+1];
        return helper(0,n);
    }
}


stone game 9
class Solution {
    int n;
    int vis[];
    public boolean helper(int person,int left,int remStones, int stones[]){
        if(remStones>0 && remStones%3==0){
            if(person==0) return true;
            return false;
        }

        if(left==0) return false;
        
        for(int i=0;i<n;i++){
            if(vis[i]!=0) continue;
            vis[i]=1;
            if(person==0 && helper(((person+1)%2),left-1,remStones+stones[i],stones)){
                vis[i]=0;
                return true;
            }
            if(person==1 && !helper(((person+1)%2),left-1,remStones+stones[i],stones)){
                vis[i]=0;
                return false;
            }
            vis[i]=0;
        }

        return person==0? false:true; 

    }
    public boolean stoneGameIX(int[] stones) {
       n=stones.length;
       vis=new int[n]; 
       return helper(0,n,0,stones);
    }
}

this was my code

actual code: array matter ni krti bhaii, div krna hme bss with 3 and remainder matter krata h bss
array ko transform krdo in remainder.... aisaa isliee kyukiii if number kroge x+y orr uska mod will be eql to xmod + y mod thats itt

storee krogee unke numberss kitne kitne are h cnt0, cnt1,cnt2 freq matter isliee kyuki soln uspe depend kyuki if x remainder 2 h to bob ko vo choose ni krna ki rem jiska 1 ho....
3 ate hi 0 hojaegaaa isliee bsss

if alice ne 1 liaa h to 2 ni leeskta bob same goes vice versa.....and 0 is just for passing ki meri baari thi ab teri baarii.....
eg 0,0,1,1,1,2,2 hotaaa (order doesnt matter) too aap ksee krtee zaahir si btt 2 leliaa to bob 1 ni leesktaaa...vo b 2 ya 0 lega manlo chalo 2 leliaa aage chle...
if zero even h to kch hotaa...number of 0 odd h to alggg

jb bhi even zero hogaa and if 1 nd 2 dono kaa count hogaa >0 to hmesha alice jeet jaegii else bob harjaegaa....


so hmne freq k bdd count0 dkhegee if count0 is even....1 nd 2 dono ka count>1 f
 actual explanatnion: so pattern bnrah 221212121212 or 11212121211 to keep winning and if sb chlegye stoens to zero hojaegaaa bob jeet jaegaa to soch smjhkeeee
222211 h aisaa to zzahir si btt ap 2 se ni shuru kroge ap 1 se hi krogeee it will be optimall...kyu ki vse to alice haar jaegii naa
if 211 hota to aap 1 se shuru ni krogee...it will be failure for u...so u start with 2 and bob looses

1 and 2 case smjhliaa now 0 case?: we know just to change turns thats itt
if zero even and atleast 1 stone of cat 1 and cat 2 then alice winss
and odd hga too....if cnt 1 and cnt 2 strictly greater than 2 then alice wins


class Solution {
    public boolean stoneGameIX(int[] stones) {
        int cnt0=0,cnt1=0,cnt2=0;
        for(int a:stones){
            if(a%3==0) cnt0++;
            else if(a%3==1) cnt1++;
            else cnt2++;
        }

        if(cnt0%2==0){
            if(cnt1>=1 && cnt2>=1) return true;
        }
        if(cnt0%2==1){
            if(Math.abs(cnt1-cnt2)>2) return true;
        }

        return false;

    }
}

0s cancel out. Alice picks whichever stone count (1 or 2) is smaller to start, forcing Bob to run out of valid picks first.
Odd Bob can use the single extra 0 to flip the turn order. Alice wins only if the difference between cnt1 and cnt2 is strictly greater than 2 to overcome Bob's turn flip.


lc 1563: stone game 5

i thought of applying greedy ki sum lete rho and then find best but hme all possible values check krni h so it would be wrong

class Solution {
    int n;

    public long helper(int left, int right, long mainSum, int stoneValue[]){
        if(left==right) return (long)0;
        long smallSum=0;
        int idx=-1;
        for(int i=left;i<=right;i++){
            smallSum+=stoneValue[i];
            if(smallSum>mainSum-smallSum){
                idx=i;
                break;
            }
        }
        long ans=0;
        if(idx>left){
            mainSum-=stoneValue[idx];
            ans=mainSum+helper(left,idx-1,mainSum,stoneValue);
        }else{
            mainSum=mainSum-smallSum;
            ans=mainSum+helper(idx+1,right,mainSum,stoneValue);
        }
        return ans;
    }

    public int stoneGameV(int[] stoneValue) {
        long mainSum=0;
        for(int a:stoneValue){
            mainSum+=a;
        }
        n=stoneValue.length;
        return (int) helper(0,n-1,mainSum,stoneValue);
        
    }
}

wrote this recursion
but isme all possible values check krni like this

class Solution {
    long prefixArr[];
    long dp[][];

    public long helper(int left, int right, int stoneValue[]){
        if(left==right) return 0;
        long ans=0;
        if(dp[left][right]!=-1) return dp[left][right];
        for(int i=left;i<=right;i++){
            long smallSum=prefixArr[i]-(left-1<0? 0:prefixArr[left-1]);
            long remSum=prefixArr[right]-prefixArr[i];
            
            if(smallSum==remSum){
                ans=Math.max(ans,smallSum+helper(left,i,stoneValue));
                ans=Math.max(ans,remSum+helper(i+1,right,stoneValue));
            }
            else if(smallSum<remSum){
                ans=Math.max(ans,smallSum+helper(left,i,stoneValue));
            }else{
                ans=Math.max(ans,remSum+helper(i+1,right,stoneValue));
            }

        }
        return dp[left][right]=ans;
    }
    public int stoneGameV(int[] stoneValue) {
        int n=stoneValue.length;
        prefixArr=new long[n];
        dp=new long[n+1][n+1];
        for(long a[]:dp){
            Arrays.fill(a,-1);
        }
        prefixArr[0]=stoneValue[0];

        for(int i=1;i<n;i++){
            prefixArr[i]=prefixArr[i-1]+stoneValue[i];
        }
        return (int)helper(0,n-1,stoneValue);
        
    }
}

thats itt....but main thing isss isme me equals ka sign lgana bhulgya tha bss thats it baki hgyaa thaa 
write tabulation approach self:


stone game 8:
bhaii dkhoo vse dp lgegii to ni but even if dp se sochre ho to

this will be its code in recursion:
class Solution {
    int n;
    public int helper(int person, int idx, int prevSum, int diff, int stones[]){
        if(idx>=n){
            return diff;
        }
        int ans=person==0? Integer.MIN_VALUE:Integer.MAX_VALUE;
        int sum=0;
        for(int i=idx;i<n;i++){
            sum+=stones[i];
            if(person==0){
                ans=Math.max(ans,helper((person+1)%2,i+1,prevSum+sum, diff+prevSum+sum,stones));
            }else{
                ans=Math.min(ans,helper((person+1)%2,i+1,prevSum+sum,diff-(prevSum+sum),stones));
            }
        }
        return ans;
    }
    public int stoneGameVIII(int[] stones) {
        n=stones.length;
        return helper(0,1,stones[0],0,stones);
    }
}

noww optimal appraoch
10^5 h so states sirf ek change honi chahiee how will u??

observation dkho to prefxiSum leree h hum basically.....
ek greedy approach dhyaan me ari h lets tryy that

Greedy Pick Fallacy: Your loop picks the index with the largest immediate prefixSum[i]. In minimax games, picking the highest immediate gain is often suboptimal because it might leave an even larger prefix sum for your opponent on their next turn. You must evaluate the net outcome ($\text{Player's Gain} - \text{Opponent's Best Future Gain}$) across all available choices rather than greedily taking the largest single prefixSum.

bhaiii smjhgyaa one take mee ksee horaa h 

class Solution {
    int n;
    int prefixSum[];
    int dp[];

    public int helper(int idx,int stones[]){
        if(idx==n-1) return prefixSum[n-1];
        if(dp[idx]!=-1) return dp[idx];
        int take=prefixSum[idx]-helper(idx+1,stones);
        int skip=helper(idx+1,stones);
        return dp[idx]=Math.max(take,skip);
        
    }

    public int stoneGameVIII(int[] stones) {
        n=stones.length;
        prefixSum=new int[n];
        prefixSum[0]=stones[0];
        dp=new int[n];
        Arrays.fill(dp,-1);
        for(int i=1;i<n;i++){
            prefixSum[i]=prefixSum[i-1]+stones[i];
        }
        return helper(1,stones);
    }
}


soemthing like this iska ek mathematical work chlra h alice-(bob-(alice-(bob)))
isko open kroge to (alice+alice+alice all scores)- (bob all scores) ye hotaa h anss

constraint tight h memoisee kee so bottom up b
class Solution {
    int n;
    int prefixSum[];
    int dp[];

    public int stoneGameVIII(int[] stones) {
        n=stones.length;
        prefixSum=new int[n];
        prefixSum[0]=stones[0];
        dp=new int[n];
        
        for(int i=1;i<n;i++){
            prefixSum[i]=prefixSum[i-1]+stones[i];
        }

        dp[n-1]=prefixSum[n-1];
        for(int i=n-2;i>=0;i--){
            int take=prefixSum[i]-dp[i+1];
            int skip=dp[i+1];
            dp[i]=Math.max(take,skip);
        }
        return dp[1];
    }
}
 */

/* tallest billboard: lc 956

bhaii good question h yeee i misinterpreted the question and phle sum lia and then sirf ek variable change krta rhaa like this
class Solution {
    int n;
    public int helper(int rods[],int i, int s, int SUM){
        if(i==n) return 0;
        if(s==SUM) return s;
        int newSum=s+rods[i];
        int take=helper(rods,i+1,newSum,SUM-rods[i]);
        int notTake=helper(rods,i+1,s,SUM);

        return Math.max(take, notTake);
    }
    public int tallestBillboard(int[] rods) {
        n=rods.length;
        int SUM=0;
        for(Integer a:rods) SUM+=a;

        return helper(rods,0,0,SUM);
    }
}
    
but bhaiji main problem was kii tu SUM me se minus thodi krra h vo....jb number aara h u are just accounting ki m rods me se vo lunga ya ni lunga....if lunga to sum se minus if ni lunga to sum jsa tha vsa butt ek or scenario hoskta h naa bhaii
ki tunee naa to liaaa orr sum se bhi remove krdiaa essentially usko discard krdiaa....tb maybee acha score ae? hence u do thattt

mik bhaiya ne bhi same appraoch lgaii bss niche s uthaya like this 

class Solution {
public:
    int n; 
    
    int solve(vector<int>& rods, int i, int s1, int s2) {

        if (i == n) {
            if (s1 == s2)
                return s1;

            return 0;
        }

        
        int ans = 0;

        int nothing  = solve(rods, i + 1 , s1 , s2);
        int in_rod_1 = solve(rods, i + 1 , s1 + rods[i], s2);
        int in_rod_2 = solve(rods, i + 1 , s1 , s2 + rods[i]);

        return max({nothing, in_rod_1, in_rod_2});
    }
    
    int tallestBillboard(vector<int>& rods) {
        n = rods.size();

        return solve(rods, 0, 0, 0);
    }
};


//Approach-2 (We can't take t[21][5001][5001] because it will casue Memory Limit Exceed
//Instead of storing s1 and s2, we can store (s1-s2) i.e. diff
//i.e. t[n+1][max diff we can get]

  To avoid negative diff, we will use same trick like we did in Leetcode-1027. Longest Arithmetic Subsequence (Adding an offset)

  ab memoise new tarike se krna pdega....as this will surely result in tle

ultimately goal iss l1==l2....means diff=0 so diff leloo to reduce tc....
and mik bhaiyaa ya khudka approach l1 and sum k tarike se
 
in your approach sum longer than sum hoskta h and in mik appraoch diff <0 bhi hosktaa h ....sooo how to solvee thiss?
mik bhai ki approach seee tera resultt /2 hona chahiee kyuki vo bss max length btakeee jara h kyuki add krra h bss...
and diff se bchne k lieee offset concept kaa usee krowww

class Solution {
    int n;
    int dp[][];
    int offset=5000;

    public int helper(int rods[],int i,int diff){
        if(i>=n){
            if(diff==0) return 0;
            return Integer.MIN_VALUE;
        }
        if(dp[i][diff+offset]!=-1) return dp[i][diff+offset];
        int a=rods[i]+helper(rods,i+1,diff+rods[i]);
        int b=rods[i]+helper(rods,i+1,diff-rods[i]);
        int c=helper(rods,i+1,diff);

        return dp[i][diff+offset]=Math.max(a,Math.max(b,c));
    }

    public int tallestBillboard(int[] rods) {
        n=rods.length;
        dp=new int[n][2*5000+1];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        int ans=helper(rods,0,0);
        if(ans<0) return 0;
        return ans/2;

    }
}
 */

/* lc 2742: painting the walls:

first i thought binary search but isse complex hora h logic naa koi func hoga, 2 array phle hi deerkhi h
intuition ara h ki greedy lgaake dkhooo lets tryy that

greedy sahi sochaa ki mehenge free ko dedo, orr sasti paid painter krlega....
but where it fails? : 

bhaii sochhh tuu free painter ko number of days k basis p bhjrh h heina...aisa bhi hoskta h ki number of dayss km ho for cheapest or kiisi mehenge vale k zyada ho

eg: 3,1,1,1,1,1,1,1
    7,1,1,1,1,1,1,1

    ab agar apni greedy approach se krega to 4 aega but m 3 paid ko deduga, baaki free khud krdega as days 7 hence greedy fails

mjhe options dikhre h kii koi bhi leeskta hu paint wall....hence use tree diagram

 class Solution {
    int dp[][];
    public int helper(int idx, int left, int cost[], int time[], int n){
        if(left<=0) return 0;
        if(idx>=n && left!=0) return Integer.MAX_VALUE;
        
        if(dp[idx][left]!=-1) return dp[idx][left];
        int notTake=helper(idx+1,left,cost,time,n);
        int forward=helper(idx+1,left-1-time[idx],cost,time,n);
        int take=forward==Integer.MAX_VALUE? Integer.MAX_VALUE: cost[idx]+forward;

        return dp[idx][left]=Math.min(take,notTake);
    }
    public int paintWalls(int[] cost, int[] time) {
       int n=cost.length; 
       dp=new int[n+1][n+1];
       for(int a[]:dp){
        Arrays.fill(a,-1);
       }
       return helper(0,n,cost, time,n);
    }
}

this is the code with tc: n*n
 */

/* lc 115: distinct subsequences:

bhaiii subsequences kaa logic tha mne b socha and logic lgaaya, mne backtraking k logic se socha and then 
ek inner loop lgaaya check krnee k lieee

memoisation approach but isme 1 tle pass ni hua:
class Solution {
    int n1;
    int n2;
    int dp[][];
    

    public int helper(String s, String t, int i1, int i2){
        if(i2==n2){
            return 1;
        }
        if(i1==n1){
            return 0;
        }
        if(dp[i1][i2]!=-1) return dp[i1][i2];
        int count=0;
        for(int i=i1;i<n1;i++){
            if(s.charAt(i)==t.charAt(i2)){
                count+=helper(s,t,i+1,i2+1);
            }
        }
        return dp[i1][i2]=count;
    }
    public int numDistinct(String s, String t) {
        n1=s.length();
        n2=t.length();
        dp=new int[n1][n2];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return helper(s,t,0,0);
    }
}

tried bottom up:
class Solution { 
    int n1; 
    int n2; 
    int dp[][]; 
     
    public int numDistinct(String s, String t) { 
        n1=s.length(); 
        n2=t.length(); 
        dp=new int[n1+1][n2+1]; 

        for(int i=0;i<=n1;i++){
            dp[i][n2]=1;
        }
     
        for(int i1=n1-1;i1>=0;i1--){ 
            for(int i2=n2-1;i2>=0;i2--){ 
                int count=0; 
                for(int i=i1;i<n1;i++){ 
                    if(s.charAt(i)==t.charAt(i2)){
                            count+=dp[i+1][i2+1]; 
                    } 
                } 
                dp[i1][i2]=count; 
            } 
        } 
        return dp[0][0]; 
    } 
} 

again one test case didnt pass

so now i think i need to remove inner logic...for checkinggg
either use take or no take logicccc whenever equal

class Solution {
    int n1;
    int n2;
    int dp[][];
    

    public int helper(String s, String t, int i1, int i2){
        if(i2==n2){
            return 1;
        }
        if(i1==n1){
            return 0;
        }
        if(dp[i1][i2]!=-1) return dp[i1][i2];
        int count=0;
        if(s.charAt(i1)==t.charAt(i2)){
            count+=helper(s,t,i1+1,i2+1);
            count+=helper(s,t,i1+1,i2);
        }else{
            count+=helper(s,t,i1+1,i2);
        }
        
        return dp[i1][i2]=count;
    }
    public int numDistinct(String s, String t) {
        n1=s.length();
        n2=t.length();
        if(n1<n2) return 0;
        dp=new int[n1][n2];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return helper(s,t,0,0);
    }
}
 now worked well

class Solution { 
    int n1; 
    int n2; 
    int dp[][]; 
     
    public int numDistinct(String s, String t) { 
        n1=s.length(); 
        n2=t.length(); 
        dp=new int[n1+1][n2+1]; 

        for(int i=0;i<=n1;i++){
            dp[i][n2]=1;
        }
     
        for(int i1=n1-1;i1>=0;i1--){ 
            for(int i2=n2-1;i2>=0;i2--){ 
                int count=0; 
                    if(s.charAt(i1)==t.charAt(i2)){
                            count+=dp[i1+1][i2+1];
                            count+=dp[i1+1][i2];
                    }else{
                        count+=dp[i1+1][i2];
                    }
                dp[i1][i2]=count; 
            } 
        } 
        return dp[0][0]; 
    } 
} 

space optimised bottom up
class Solution { 
    int n1; 
    int n2;  
     
    public int numDistinct(String s, String t) { 
        n1=s.length(); 
        n2=t.length(); 

        int curr[]=new int[n2+1];
        int next[]=new int[n2+1];
        next[n2]=1;

     
        for(int i1=n1-1;i1>=0;i1--){ 
            for(int i2=n2-1;i2>=0;i2--){ 
                int count=0; 
                    if(s.charAt(i1)==t.charAt(i2)){
                            count+=next[i2+1];
                            count+=next[i2];
                    }else{
                        count+=next[i2];
                    }
                curr[i2]=count; 
            } 
            int temp[]=next;
            next=curr;
            curr=temp;
            next[n2]=1;
        } 
        return next[0]; 
    } 
} 
 */

/* lc 940: distinct subsequences 2

we knww normal subsequences kse bnate h by take or no take...set me daldo yee logic ara thaa
but hme string b store krni h memoisee krni h

so how can we:
we knw if unique ho to total bnege 2^n and if empty htaoo to 2^n-1 or basically can say n-1 se jitne mile usko * by 2
so vahi iteratively or recurrence ki n-1 nikaalke multiplied by 2
so basically i can make function for number of subsequences

now main thing: if duplicate aaya tb kse krogee
noww bhaii good approach if duplicates aare h to tmhee thoda logicallly sochna h .....koi b character dubaraa aara h to jb phle vo character aya tha jb usne jitne logo se poocha th
utne duplicates hogeeee u have to search for that 


this wont work:
class Solution {
    int freq[];
    // int dp[];
    int mod=(int)1e9+7;

    public int solve(String s, int num){
        if(num==0){
            return 1;
        }
        int prev=solve(s,num-1);
        int total=(((2*prev)%mod)+mod)%mod;
        
        char ch=s.charAt(num-1);
        if(freq[ch-'a']!=-1){
            total-=freq[ch-'a'];
        }
        freq[ch-'a']=prev;

        return total;

    }

    public int distinctSubseqII(String s) {
        freq=new int[26];   
        int n=s.length();
        // dp=new int[n+1];
        Arrays.fill(freq,-1);
        // Arrays.fill(dp,-1);
        return solve(s,n)-1;
    }
}

wrote this but bhaijii jse jse aage n bdhegaa teri mod negative me bhi jaegi + unnecessary overhead dera h yeee stack ka 0(n) tkk kaa
{dp}[i] = (2 \times {dp}[i-1] - {dp}[{last\_seen\_index}(ch) - 1] + {mod}) \pmod{\text{mod}}$$

kch aisa sochnaa h so normal memoised version:
class Solution {
    int freq[];
    int dp[];
    int mod=(int)1e9+7;

    public int solve(String s, int num){
        if(num==0){
            return 1;
        }
        if(dp[num]!=-1){
            return dp[num];
        }
        int prev=solve(s,num-1);
        int total=(2*prev)%mod;
        
        char ch=s.charAt(num-1);
        if(freq[ch-'a']!=-1){
            int sub=solve(s,freq[ch-'a']-1);
            total=((total-sub)+mod)%mod;
        }
        freq[ch-'a']=num;

        return dp[num]=total;

    }

    public int distinctSubseqII(String s) {
        freq=new int[26];   
        int n=s.length();
        dp=new int[n+1];
        Arrays.fill(freq,-1);
        Arrays.fill(dp,-1);
        return solve(s,n)-1;
    }
}

just one error: solve(s,n)-1 will return in -1 
hence this code:
class Solution {
    int freq[];
    int dp[];
    int mod=(int)1e9+7;

    public int solve(String s, int num){
        if(num==0){
            return 1;
        }
        if(dp[num]!=-1){
            return dp[num];
        }
        int prev=solve(s,num-1);
        int total=(2*prev)%mod;
        
        char ch=s.charAt(num-1);
        if(freq[ch-'a']!=-1){
            int sub=solve(s,freq[ch-'a']-1);
            total=((total-sub)+mod)%mod;
        }
        freq[ch-'a']=num;

        return dp[num]=total;

    }

    public int distinctSubseqII(String s) {
        freq=new int[26];   
        int n=s.length();
        dp=new int[n+1];
        Arrays.fill(freq,-1);
        Arrays.fill(dp,-1);
        return ((solve(s,n)-1)+mod)%mod;
    }
}

now other code: iterative one

import java.util.Arrays;

class Solution {
    public int distinctSubseqII(String s) {
        int mod = (int) 1e9 + 7;
        int n = s.length();
        
        // dp[i] stores count of distinct subsequences using first i characters
        long[] dp = new long[n + 1];
        dp[0] = 1; // Base case: empty string ""
        
        // Tracks the dp value right BEFORE character 'a'-'z' was last processed
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 1; i <= n; i++) {
            char ch = s.charAt(i - 1);
            int idx = ch - 'a';

            // Double the previous count
            dp[i] = (2 * dp[i - 1]) % mod;

            // Subtract duplicates if character was seen before
            if (lastSeen[idx] != -1) {
                dp[i] = (dp[i] - dp[lastSeen[idx] - 1] + mod) % mod;
            }

            // Record the current index as the last seen location for this character
            lastSeen[idx] = i;
        }

        // Subtract 1 to exclude the empty subsequence ""
        return (int) (dp[n] - 1 + mod) % mod;
    }
}

 */

/* lc 198: house robber

ezz tha i used arr[n][2] like this 

class Solution {
    int n;
    int dp[][];

    public int solve(int nums[], int idx, int prev){
        if(idx==n){
            return 0;
        }
        if(dp[idx][prev]!=-1){
            return dp[idx][prev];
        }
        if(prev==1){
            return dp[idx][prev]=solve(nums,idx+1,0);
        }
        int notTake=solve(nums,idx+1,0);
        int take=nums[idx]+solve(nums,idx+1,1);
        
        
        return dp[idx][prev]=Math.max(take,notTake);
    }
    public int rob(int[] nums) {
        n=nums.length;
        dp=new int[n][2];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(nums,0,0);
    }
}

could be more optimised with this: 

class Solution {
public:
    int t[101];
    int solve(vector<int>& nums, int i, int& n) {
        if(i >= n)
            return 0;
        
        if(t[i] != -1)
            return t[i];
        
        int take = nums[i] + solve(nums, i+2, n); //steals ith house and moves to i+2 (because we can't steal adjacent)
        int skip = solve(nums, i+1, n); //skips this house, now we can move to adjacent next house
        
        return t[i]=max(take, skip);
    }
    
    int rob(vector<int>& nums) {
        int n = nums.size();
        memset(t, -1, sizeof(t));
        return solve(nums, 0, n);
    }
};

similarly tablular approach and optimised tabular:

class Solution {
    int n;
    int dp[];

    
    public int rob(int[] nums) {
        n=nums.length;
        dp=new int[n+2];

        for(int i=n-1;i>=0;i--){
            int take=nums[i]+dp[i+2];
            int notTake=dp[i+1];

            dp[i]=Math.max(take,notTake);
        }

        return dp[0];
    }
}

more optimised space optimised:
class Solution {
    int n;
   

    
    public int rob(int[] nums) {
        n=nums.length;
        int i2=0;
        int i1=0;
        int a=0;

        for(int i=n-1;i>=0;i--){
            int take=nums[i]+i2;
            int notTake=i1;
            a=Math.max(take,notTake);

            i2=i1;
            i1=a;
        }

        return a;
    }
}
 */

/* lc 300: longest increasing subsequence

class Solution {
    int n;
    int dp[][];
    public int solve(int nums[], int idx, int prev){
        if(idx>=n){
            return 0;
        }
        if(prev!=-1 && dp[idx][prev]!=-1){
            return dp[idx][prev];
        }
        int a=0;
        int b=0;
        if(prev==-1 || nums[idx]>nums[prev]){
            a=1+solve(nums,idx+1,idx);
        }
        b=solve(nums,idx+1,prev);
        if(prev!=-1){
            dp[idx][prev]=Math.max(a,b);
        }
        return Math.max(a,b);
    }
    public int lengthOfLIS(int[] nums) {
        n=nums.length;
        dp=new int[n][n];

        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(nums,0,-1);
    }
}

i used this approach
 */

/* lc 72+ 583: edit distance: asked in unthinkable interview

phle approach smjh ni aai but it is following a pattern bhaiii:

class Solution {
    int n;
    int m;
    int dp[][];


    public int solve(String a, String b, int i, int j){
        if(i>=n){
            return m-j;
        }
        if(j>=m){
           return n-i; 
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(a.charAt(i)==b.charAt(j)){
            return dp[i][j]=solve(a,b,i+1,j+1);
        }
        int insert=1+solve(a,b,i,j+1);
        int delete=1+solve(a,b,i+1,j);
        int replace=1+solve(a,b,i+1,j+1);

        return dp[i][j]=Math.min(insert,Math.min(delete,replace));
    }
    public int minDistance(String word1, String word2) {
        n=word1.length();
        m=word2.length();
        dp=new int[n][m];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(word1, word2, 0,0);
    }
}

thats itt

more appraoches:




lc 583:DELETE OPERATIONS FOR 2 STRINGS

memoised:

class Solution {
    int n;
    int m;
    int dp[][];

    public int solve(String a, String b, int i, int j){
        if(i>=n){
            return m-j;
        }
        if(j>=m){
            return n-i;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(a.charAt(i)==b.charAt(j)){
            return dp[i][j]=solve(a,b,i+1,j+1);
        }
        int x=1+solve(a,b,i+1,j);
        int y=1+solve(a,b,i,j+1);
        return dp[i][j]=Math.min(x,y);
    }
    public int minDistance(String word1, String word2) {
        n=word1.length();
        m=word2.length();
        dp=new int[n][m];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(word1,word2,0,0);
    }
}


solve more hard and related problems
 */

/* unique paths 1 + 2..lc 62 + lc 63

class Solution {

    public int func(int m,int n,int i,int j, int dp[][]){
        if(i>=m || j>=n) return 0;
        if(i==m-1 && j==n-1) return 1;
        if(dp[i][j]!=0) return dp[i][j];

        return dp[i][j]=func(m,n,i,j+1,dp)+func(m,n,i+1,j,dp);
    }
    public int uniquePaths(int m, int n) {
        int dp[][]=new int[m][n];
        return func(m,n,0,0,dp);
        
    }
}

paths 2:
class Solution {
    int n;
    int m;
    int dp[][];
    public int solve(int[][] grid, int i, int j){
        
        if(i<n && j<m && grid[i][j]==1) return 0;

        if(i==n-1 && j==m-1){
            return 1;
        }
        if(i>=n || j>=m){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int a=solve(grid,i+1,j);
        int b=solve(grid,i,j+1);
        return dp[i][j]=a+b;
        
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        n=obstacleGrid.length;
        m=obstacleGrid[0].length;
        dp=new int[n][m];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(obstacleGrid,0,0);
    }
}


 */

/* lc 3414 + 2054 : max score of non overlapping intervals

bhaii dkhh atmost k rkhhskta h tu, means either u would have to apply greedy ya fir single loop me krna h to dp lgaale take and no take ki
sooo what you do is....

tu sort krdeta h according to starting indx + ek orr indx lgadeta h so that order logic khrb na hojaeee
and then u pick one element and then you go to other element jo ki non overlapping h by applying binary search (isko preprocess krrskta h tuu)
vector bnalenaa....sare indexx ka search krte krte check krlenaa

then 4th step simple recursion bhaijii solve(intervals,0,k)
also remember lexographically check krna if tiee ata h tooo


class Solution {
    int bs[];
    int n;
    Pair dp[][];

    class Pair{
        long sum;
        List<Integer> list;

        public Pair(long sum, List<Integer> list){
            this.sum=sum;
            this.list=list;
        }
    }

    public int binarySearch(List<List<Integer>> intervals, int si, int t){

        int low=si;
        int high=n-1;
        int ans=n;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(intervals.get(mid).get(0)>t){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return ans;

    }

    public boolean ifLexSmaller(List<Integer> a,List<Integer> b){
        int min=Math.min(a.size(),b.size());
        for(int i=0;i<min;i++){
            if(a.get(i)!=b.get(i)){
                return a.get(i)<b.get(i);
            }
        }
        return a.size()<b.size();
    }

    public Pair solve(List<List<Integer>> intervals, int i, int k){

        if(i==n || k<=0){
            List<Integer> temp=new ArrayList<>();
            return new Pair(0,temp);
        }

        if(dp[i][k]!=null){
            return dp[i][k];
        }

        Pair skip=solve(intervals,i+1,k);
        int wt=intervals.get(i).get(2);
        int idx=intervals.get(i).get(3);

        Pair take=solve(intervals,bs[i],k-1);
        long newWt=wt+take.sum;
        List<Integer> takeList=new ArrayList<>(take.list); //creating copy so that it doesnt affect pre computed lists
        takeList.add(idx);
        Collections.sort(takeList);

        Pair result=skip;

        if(skip.sum>newWt){
            result= skip;
        }else if(newWt>skip.sum){
            result= new Pair(newWt,takeList);
        }else{
            result=ifLexSmaller(skip.list,takeList)?skip: new Pair(newWt,takeList);
        }

        return dp[i][k]=result;
    }

    public int[] maximumWeight(List<List<Integer>> intervals) {
        n=intervals.size();

        for(int i=0;i<n;i++){
            List<Integer> temp=intervals.get(i);
            temp.add(i);
        }

        dp=new Pair[n][5];

        Collections.sort(intervals,(a,b)->a.get(0)-b.get(0));

        bs=new int[n];

        for(int i=0;i<n;i++){
            bs[i]=binarySearch(intervals,i+1,intervals.get(i).get(1));
        }

        List<Integer> temp=solve(intervals,0,4).list;
        int ans[]=new int[temp.size()];
        int idx=0;

        for(int i=0;i<temp.size();i++){
            ans[idx++]=temp.get(i);
        }

        return ans;

    }
}

//try to do its tabulation approach

class Solution {
    int bs[];
    int n;
    Pair dp[][];

    class Pair{
        long sum;
        List<Integer> list;

        public Pair(long sum, List<Integer> list){
            this.sum=sum;
            this.list=list;
        }
    }

    public int binarySearch(List<List<Integer>> intervals, int si, int t){

        int low=si;
        int high=n-1;
        int ans=n;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(intervals.get(mid).get(0)>t){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return ans;

    }

    public boolean ifLexSmaller(List<Integer> a,List<Integer> b){
        int min=Math.min(a.size(),b.size());
        for(int i=0;i<min;i++){
            if(a.get(i)!=b.get(i)){
                return a.get(i)<b.get(i);
            }
        }
        return a.size()<b.size();
    }

   
    public int[] maximumWeight(List<List<Integer>> intervals) {
        n=intervals.size();

        for(int i=0;i<n;i++){
            List<Integer> temp=intervals.get(i);
            temp.add(i);
        }

        dp=new Pair[n+1][5];

        Collections.sort(intervals,(a,b)->a.get(0)-b.get(0));

        bs=new int[n];

        for(int i=0;i<n;i++){
            bs[i]=binarySearch(intervals,i+1,intervals.get(i).get(1));
        }

        for(int i=0;i<5;i++){
            List<Integer> temp=new ArrayList<>();
            dp[n][i]=new Pair(0,temp);
        }

        for(int i=n-1;i>=0;i--){
            for(int k=0;k<=4;k++){
                Pair skip=dp[i+1][k];
                int wt=intervals.get(i).get(2);
                int idx=intervals.get(i).get(3);

                Pair take=(k-1>0)? dp[bs[i]][k-1]: new Pair(0,new ArrayList<>());
                long newWt=wt+take.sum;
                List<Integer> takeList=new ArrayList<>(take.list); //creating copy so that it doesnt affect pre computed lists
                takeList.add(idx);
                Collections.sort(takeList);

                Pair result=skip;

                if(skip.sum>newWt){
                    result= skip;
                }else if(newWt>skip.sum){
                    result= new Pair(newWt,takeList);
                }else{
                    result=ifLexSmaller(skip.list,takeList)?skip: new Pair(newWt,takeList);
                }

                dp[i][k]=result;


            }
        }

        List<Integer> temp=dp[0][4].list;
        int ans[]=new int[temp.size()];
        int idx=0;

        for(int i=0;i<temp.size();i++){
            ans[idx++]=temp.get(i);
        }

        return ans;

    }
}

same variations: lc 2054

done with dp easier variation:

class Solution {
    int n;
    List<List<Integer>> intervals;
    int bs[];
    int dp[][];

    public int binarySearch(List<List<Integer>> intervals, int si, int t){

        int low=si;
        int high=n-1;
        int ans=n;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(intervals.get(mid).get(0)>t){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return ans;

    }

    public int solve(int i, int k){
        if(i>=n || k<=0){
            return 0;
        }

        if(dp[i][k]!=-1){
            return dp[i][k];
        }

        int skip=solve(i+1,k);

        int newWt=intervals.get(i).get(2);
        int take=newWt+solve(bs[i],k-1);

        return dp[i][k]=Math.max(skip,take);
    }
    
    public int maxTwoEvents(int[][] events) {
       n=events.length;

       intervals=new ArrayList<>();
       dp=new int[n][3];

       for(int a[]:dp){
        Arrays.fill(a,-1);
       }

       for(int i=0;i<n;i++){
          List<Integer> temp=new ArrayList<>();
          for(int j=0;j<3;j++){
            temp.add(events[i][j]);
          }
          intervals.add(temp);
       }

       Collections.sort(intervals,(a,b)-> a.get(0)-b.get(0));

       bs=new int[n];

       for(int i=0;i<n;i++){
          bs[i]=binarySearch(intervals,i+1,intervals.get(i).get(1));
       }

       return solve(0,2);
    }
}

but yee overkill h easier version would be this:

 */

/* lc 2472: max no of non overlapping palindromic substring....one more bss palindrome ni hogaa

palindrome vale me i used this approach
class Solution {
    int n;
    int dp[];

    public boolean isPalindrome(String s){
        int left=0;
        int right=s.length()-1;
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public int solve(String s, int k, int idx){
        if(idx>=n) return 0;
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int count=0;
        for(int j=idx+(k-1);j<n;j++){
            String s1=s.substring(idx,j+1);
            if(isPalindrome(s1)){
                count=Math.max(count,1+solve(s,k,j+1));
            }
        }
        count=Math.max(count,solve(s,k,idx+1));
        return dp[idx]=count;
    }

    public int maxPalindromes(String s, int k) {
        n=s.length();
        dp=new int[n];
        if(k==1) return n; // new thing to add
        Arrays.fill(dp,-1);
        return solve(s,k,0);
    }
}

but it gave tle because k=1 to brr brr kyu check krna simple if k==1 return n: coz u are  using palindrome function : 0(n), and then at each recursion : n^2 to overall n^3 jara h
isi iterative code ka recursion appraoch yee hoga bhaii:

mik bhaiyaa:

public int solve(String s, int k, int i, int j, int[][] t) {
        int n = s.length();
        if (i >= n || j >= n)
            return 0;

        if (t[i][j] != -1)
            return t[i][j];

        if (isPalindrome(s, i, j)) {
            int growWindow  = solve(s, k, i, j + 1, t);
            int takeIt      = 1 + solve(s, k, j + 1, j + k, t);
            int slideWindow = solve(s, k, i + 1, j + 1, t);

            return t[i][j] = Math.max(growWindow, Math.max(takeIt, slideWindow));
        }

        int slideWindow = solve(s, k, i + 1, j + 1, t);
        int growWindow  = solve(s, k, i, j + 1, t);

        return t[i][j] = Math.max(slideWindow, growWindow);
    }

iski tc:n^2*n= n^3 tc....sc: 0(n)

ab iss same cheeez kaa ap bottom up bhi bnaa skte ho

appraoch 2: ki palindrome function me changesss krr skte h? ek blueprint lgegaaa bht simple si cheezzz h
constant timee mee pta chl jaegaa if that string is palindrome or not

2d vector leloo....and like first loop lgega length =1 to n and inner loop lgega i=0;i+l<n and then isse j nikl jaegaaa
now u check if i==j means length 1 h to return true, if i+1==j means length 2 h to return s[i]==s[j]? if 3 case ki length bdii h inn sbseee to return s[i]==s[j] && isPalindrome[i+1][j-1]
yee hogaaa isko krloww preprocess isse apkii tc bht kmm hojaegiiii


class Solution {
    int n;
    int dp[];
    boolean pal[][];

    public int solve(String s, int k, int idx){
        if(idx>=n) return 0;
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int count=0;
        for(int j=idx+(k-1);j<n;j++){
            // String s1=s.substring(idx,j+1);
            if(pal[idx][j]){
                count=Math.max(count,1+solve(s,k,j+1));
            }
        }
        count=Math.max(count,solve(s,k,idx+1));
        return dp[idx]=count;
    }

    public int maxPalindromes(String s, int k) {
        n=s.length();
        if(k==1) return n;
        dp=new int[n];
        pal=new boolean[n][n]; //preprocessing palindromic blueprint
        for(boolean a[]:pal){
            Arrays.fill(a,false);
        }

        for(int l=1;l<=n;l++){
            for(int i=0;i+l-1<n;i++){
                int j=i+l-1;
                if(i==j){
                    pal[i][j]=true;
                }else if(i+1==j){
                    pal[i][j]=s.charAt(i)==s.charAt(j);
                }else{
                    pal[i][j]=(s.charAt(i)==s.charAt(j))&& pal[i+1][j-1];
                }
            }
        }
        Arrays.fill(dp,-1);
        return solve(s,k,0);
    }
}

this will be approach 2
similarly bottom up can be created for this
iski tc: 0(n^2)

approach 3: simpler approach
jo tunee bnai thi solve(n) rather than solve(i,j)

 */

/* lc 1621: no of sets of k non overlapping line segments

normal dp i wrote at first try

class Solution {
    int n;
    int mod=(int) 1e9+7;
    int dp[][];

    public int solve(int idx, int k){
        if(k==0) return 1;
        if(idx>=n) return 0;

        if(dp[idx][k]!=-1) return dp[idx][k];
        int take=0;
        int notTake=(solve(idx+1,k))%mod;

        for(int i=idx+1;i<n;i++){
            take=(take+(solve(i,k-1)%mod)%mod);
        }

        return dp[idx][k]=(take+notTake)%mod;
    }

    public int numberOfSets(int n, int k) {
        this.n=n;
        dp=new int[n+1][k+1];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(0,k);
        
    }
}

but isme kch mod vgra ki dikkt h andd usko sort krtee h

class Solution {
    int n;
    int mod=(int) 1e9+7;
    int dp[][];

    public int solve(int idx, int k){
        if(k==0) return 1;
        if(idx>=n) return 0;

        if(dp[idx][k]!=-1) return dp[idx][k];
        long take=0;
        long notTake=solve(idx+1,k)%mod;

        for(int i=idx+1;i<n;i++){
            take=(take+(solve(i,k-1)))%mod;
        }

        return dp[idx][k]=(int) ((take+notTake)%mod);
    }

    public int numberOfSets(int n, int k) {
        this.n=n;
        dp=new int[n+1][k+1];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(0,k)%mod;
        
    }
}

int ko long lelooo usse thoda farqq pdaa but isme ek test case ni ho paaya puraa uspe work kroww
ab isi logic kaa bottom up bhi lgaaskte ho app normall

class Solution {
    int MOD = 1_000_000_007;
    int[][] dp = new int[1001][1001];

    public int numberOfSets(int n, int K) {

        for (int i = 0; i <= n; i++) {
            dp[0][i] = 1;
        }

        for (int k = 1; k <= K; k++) {

            for (int i = n - 1; i >= 0; i--) {

                int skip = dp[k][i + 1];

                int take = 0;
                for (int j = i + 1; j < n; j++) {
                    take = (int) ((take + dp[k - 1][j]) % MOD);
                }

                dp[k][i] = (take + skip) % MOD;
            }
        }

        return dp[K][0];
    }
}

my own tabulation approach:
class Solution {
    int n;
    int mod=(int) 1e9+7;
    int dp[][];


    public int numberOfSets(int n, int k) {
        this.n=n;
        dp=new int[n+1][k+1];

        for(int i=0;i<=n;i++){
            dp[i][0]=1;
        }

        for(int i=n-1;i>=0;i--){
            for(int j=1;j<=k;j++){
                long take=0;
                long notTake=dp[i+1][j]%mod;

                for(int l=i+1;l<n;l++){                    
                    take=(take+dp[l][j-1])%mod;
                }

                dp[i][j]=(int) ((take+notTake)%mod);
            }
        }


        return dp[0][k]%mod;
        
    }
}

optimised approach:

aap code dkhoo bottom up

3rd loop dkhooo sirf j change hora h....ki pichli row ka sum chahieee suffix sum storee krloo araam se ki i+1 nikaalo and sum laake dedee vo in 0(1)
thats itt

prev row me end se store krowww isse tc: n*k thatss it

class Solution {
    int n;
    int mod=(int) 1e9+7;
    int dp[][];


    public int numberOfSets(int n, int k) {
        this.n=n;
        dp=new int[n+1][k+1];

        for(int i=0;i<=n;i++){
            dp[i][0]=1;
        }

        for(int j=1;j<=k;j++){
            int prev[]=new int[n+1];

            for(int i=n-1;i>=0;i--){
                prev[i]=(prev[i+1]+dp[i][j-1])%mod;
            }

            for(int i=n-1;i>=0;i--){
             
                long notTake=dp[i+1][j]%mod;

                long take=prev[i+1];
                dp[i][j]=(int) ((take+notTake)%mod);
            }
        }


        return dp[0][k]%mod;
        
    }
}

thats ittt bhaijiii


 */

/* lc 120- triangle + lc 931

i first misunderstood question and hrr list se min nikaalrha thaa but then smjha ki i and i+1 hi dkhna h tooo
greedy approach dkhiii
class Solution {

    // public int[] getMin(List<Integer> list, int idx){
    //     int n=list.size();
    //     int ans[]=new int[2];
    //     ans[0]=Integer.MAX_VALUE;
    //     ans[1]=-1;
    //     for(int i=idx;i<n;i++){
    //         if(list.get(i)<ans[0]){
    //             ans[0]=list.get(i);
    //             ans[1]=i;
    //         }
    //     }

    //     return ans;
    // }

    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
        int idx=0;
        int sum=triangle.get(0).get(0);

        for(int i=1;i<n;i++){
            List<Integer> temp= triangle.get(i);
            if(idx<=temp.size()-2 && temp.get(idx)>temp.get(idx+1)){
                sum+=temp.get(idx+1);
                idx=idx+1;
            }else{
                sum+=temp.get(idx);
            }
        }

        return sum;

    }
}

but ye bhi locally hi dkhrha h not globally aisa b to hoskta h naa ki aap abhi idx to lelo min but aage jake dusraa km hora ho hence dp lgegii ismee
as you are checking for options

class Solution {
    int n;
    int dp[][];

    public int solve(int row, int idx,List<List<Integer>> triangle){
        if(idx>row || row>=n) return 0;
        if(dp[row][idx]!=-1) return dp[row][idx];
        int a=triangle.get(row).get(idx)+solve(row+1,idx,triangle);
        int b=triangle.get(row).get(idx)+solve(row+1,idx+1,triangle);

        return dp[row][idx]=Math.min(a,b);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        n=triangle.size();
        dp=new int[n][n];
        for(int a[]:dp){
            Arrays.fill(a,-1);
        }
        return solve(0,0,triangle);
    }
}

wrote this dp logic but one critical bug in base case:
naa man base case me ni tle islie ara tha coz negative values thi and i was fixing it with -1 but what if ans hi -1 ho
so null rkhaa kroww thats the logicccc

class Solution {
    int n;
    Integer dp[][];

    public int solve(int row, int idx,List<List<Integer>> triangle){
        if(idx>row || row>=n) return 0;
        if(dp[row][idx]!=null) return dp[row][idx];
        int a=triangle.get(row).get(idx)+solve(row+1,idx,triangle);
        int b=triangle.get(row).get(idx)+solve(row+1,idx+1,triangle);

        return dp[row][idx]=Math.min(a,b);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        n=triangle.size();
        dp=new Integer[n][n];
        
        return solve(0,0,triangle);
    }
}


space optimised: bottom up
class Solution {
    int n;
    Integer dp[][];

    public int minimumTotal(List<List<Integer>> triangle) {
        n=triangle.size();
        int next[]=new int[n+1];

        for(int i=0;i<=n;i++){
            next[i]=0;
        }

        for(int i=n-1;i>=0;i--){
            int curr[]=new int[n];
            for(int j=0;j<=i;j++){
                curr[j]=triangle.get(i).get(j)+Math.min(next[j],next[j+1]);
            }
            next=curr;
        }
        
        return next[0];
    }
}

u can build with top to bottom as well

class Solution {
    int n;

    public int minimumTotal(List<List<Integer>> triangle) {
        n=triangle.size();
        int prev[]=new int[n];

        prev[0]=triangle.get(0).get(0);

        for(int i=1;i<n;i++){
            int curr[]=new int[n];
            for(int j=0;j<=i;j++){
                curr[j]=triangle.get(i).get(j)+Math.min(prev[Math.max(0,j-1)],prev[Math.min(i-1,j)]);
            }
            prev=curr;
        }
        
        return Arrays.stream(prev).min().getAsInt();
    }
}

aisa kchhh

lc 931:
class Solution {
    int n;
    Integer dp[][];

    public int solve(int matrix[][], int row, int i){
        if(row>=n) return 0;
        if(dp[row][i]!=null) return dp[row][i];
        int ans=Integer.MAX_VALUE;
            int a=i-1>=0?solve(matrix,row+1,i-1):Integer.MAX_VALUE;
            int b=solve(matrix,row+1,i);
            int c=i+1<n?solve(matrix,row+1,i+1):Integer.MAX_VALUE;
            ans=Math.min(ans,matrix[row][i]+Math.min(a,Math.min(b,c)));
        return dp[row][i]=ans;
    }
    public int minFallingPathSum(int[][] matrix) {
        n=matrix.length;
        dp=new Integer[n][n];
        
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int a=i-1>=0?solve(matrix,1,i-1):Integer.MAX_VALUE;
            int b=solve(matrix,1,i);
            int c=i+1<n?solve(matrix,1,i+1):Integer.MAX_VALUE;
            ans=Math.min(ans,matrix[0][i]+Math.min(a,Math.min(b,c)));
        }

        return ans;
    
    }
}


bottom up and optimised one
class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int[][] t = new int[m][m];

        // initialization
        for (int col = 0; col < m; col++) {
            t[0][col] = matrix[0][col];
        }

        for (int row = 1; row < m; row++) {
            for (int col = 0; col < m; col++) {
                t[row][col] = matrix[row][col] + Math.min(
                        t[row - 1][col],
                        Math.min(t[row - 1][Math.max(0, col - 1)], t[row - 1][Math.min(m - 1, col + 1)])
                );
            }
        }

        return Arrays.stream(t[m - 1]).min().orElse(0);
    }
}


//Approach-3 (Bottom Up Space Optimized)
//T.C : O(m*n)
//S.C :  O(m*n) space
class Solution {
    public int minFallingPathSum(int[][] A) {
        int n = A.length;
        int[] prev = new int[n];
        
        // Initialize the first row of prev array
        for (int col = 0; col < n; col++) {
            prev[col] = A[0][col];
        }
        
        // Iterate over the remaining rows
        for (int row = 1; row < n; row++) {
            int[] curr = new int[n];
            for (int col = 0; col < n; col++) {
                curr[col] = A[row][col] + Math.min(Math.min(prev[Math.max(0, col - 1)], prev[col]), prev[Math.min(n - 1, col + 1)]);
            }
            prev = curr;
        }
        
        // Return the minimum element in the last row of the dp array
        int minPathSum = Integer.MAX_VALUE;
        for (int value : prev) {
            minPathSum = Math.min(minPathSum, value);
        }
        
        return minPathSum;
    }
}
 */

/* lc 2267: check if there is a valid paranthesis string path:

class Solution {
    int n;
    int m;
    Boolean dp[][][];

    public boolean solve(char grid[][], int i, int j, int open){
        if(i>=n || j>=m) return false;

        if(grid[i][j]==')'){
            if(open<1) return dp[i][j][open]=false;
            open=open-1;
        }else{
            open++;
        }

        if(dp[i][j][open]!=null){
            return dp[i][j][open];
        }

        if(i==n-1 && j==m-1){
            if(open==0) return dp[i][j][open]=true;
            return dp[i][j][open]=false;

        }



        boolean a=solve(grid,i+1,j,open);
        boolean b=solve(grid,i,j+1,open);

        return dp[i][j][open]=a||b;
    }
    public boolean hasValidPath(char[][] grid) {
        n=grid.length;
        m=grid[0].length;
        if(grid[0][0]==')') return false;
        dp=new Boolean[n][m][201]; //simple m+n leloo naa thats itt hence we took 201
        return solve(grid,0,0,0);
    }
}

this will be its approach mjhe extra string rkhne ki zrurt ni h just do this and work sorted....kahi phle string bnao and end p jake isValid check krowww
niiii
 */

/* lc 678 : valid paranthesis string: also in greedy section

class Solution {
    public boolean checkValidString(String s) {
        int open=0;
        int close=0;
        int star=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                open++;
            }else if(s.charAt(i)==')'){
                if(open>0){
                    open--;
                    continue;
                }else if(star>0){
                    star--;
                    continue;
                }
                return false;
            }else{
                star=star+1;
            }

         
        }

        if((open==star) || ((open==0) && (star>0))) return true;
        return false;
    }
}

i thought of this approach: but bhaii bht restrictive conditions lgaii h mnee this may or may not work islie hmee kch new concepts dkhnee hoge:

aree mere sherrr options h naa * ki ),(, or * yee diaa hua h options h to recursion try zroor maarooo
things will be sorteddd ismee

hence memo:

class Solution {
    String s;
    int n;
    Boolean dp[][];

    public boolean solve(int idx, int open){
        if(idx==n){
            return open==0;
        }

        if(dp[idx][open]!=null) return dp[idx][open];
        boolean isValid=false;

        if(s.charAt(idx)=='*'){
            isValid|=solve(idx+1,open+1);
            if(open>0){
                isValid|=solve(idx+1,open-1);
            }
            isValid|=solve(idx+1,open);
        }else{
            if(s.charAt(idx)=='('){
                isValid|=solve(idx+1,open+1);
            }else if(open>0){
                isValid|=solve(idx+1,open-1);
            }
        }

        return dp[idx][open]=isValid==true;
    }

    public boolean checkValidString(String s) {
        this.s=s;
        n=s.length();
        dp=new Boolean[n][n];

        return solve(0,0);
    }
}

tabulation:
class Solution {
    String s;
    int n;
    boolean dp[][];

    public boolean checkValidString(String s) {
        this.s=s;
        n=s.length();
        dp=new boolean[n+1][n+1];

       
        dp[n][0]=true;
        
        

        for(int idx=n-1;idx>=0;idx--){
            for(int open=0;open<n;open++){
                boolean isValid=false;

                if(s.charAt(idx)=='*'){
                    isValid|=dp[idx+1][open+1];
                    if(open>0){
                        isValid|=dp[idx+1][open-1];
                    }
                    isValid|=dp[idx+1][open];
                }else{
                    if(s.charAt(idx)=='('){
                        isValid|=dp[idx+1][open+1];
                    }else if(open>0){
                        isValid|=dp[idx+1][open-1];
                    }
                }

                dp[idx][open]=(isValid==true);
            }
        }

        return dp[0][0];
    }
}

now another approach:
stack islie ni scha tha phle kyuki options the but stack se bhi hosktaa h
pure el k bdd bhi post processing krni pdegiii

agar st empty h to truee, if ni h to dkhoo ki ( kee bd koi starr aayaa h, stack me integer store krlowww, star ko map me ya stack mee krloo so that idx check krr paoo....stack top p dkhlogee ki bda koi h bhi yaa ni
so dono stack integer form mee...if empty then truee, else false

class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> open=new Stack<>();
        Stack<Integer> star=new Stack<>();
        int n=s.length();

        for(int i=0;i<n;i++){
            if(s.charAt(i)=='('){
                open.add(i);
            }else if(s.charAt(i)=='*'){
                star.add(i);
            }else{
                if(!open.isEmpty()){
                    open.pop();
                }else if(!star.isEmpty()){
                    star.pop();
                }else{
                    return false;
                }
            }
        }

        while(!open.isEmpty()){
            if(star.isEmpty() || star.peek()<open.peek()) return false;
            star.pop();
            open.pop();
        }

        return true;
    }
}

appraoch 4:
left to right open count check, right to left close count check
open count * me leke chlegee.....
*(())(* isme l to r hoga open count=3 if isme negative ajataa to kbhi balance nii ho paataa
to r to l meee hogaa close count + * == 1 to huaa negative? means open count bhi extra ni h and upar vale me close bhi extra ni h so simpleeee
ezzz

means no invalid caseee orr jo baki extras * h voo simple "" count hogeee
hence truee thats itt thats the approach 

ye appraoch dhyaan me islie aaai ki valid paranthesis aae to stack to chal thekee maanlia jaegaa but l to r validate krloo orr r to l validate krloww
usse b hojataaa h kaafi brr......

class Solution {
    public boolean checkValidString(String s) {
        int open = 0;
        int close = 0;
        int n = s.length();
        
        // Left to Right - Check Open Brackets
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(' || s.charAt(i) == '*') {
                open++;
            } else {
                open--;
            }
                
            if (open < 0) {
                return false;
            }
        }

        // Right to Left - Check Close Brackets
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == ')' || s.charAt(i) == '*') {
                close++;
            } else {
                close--;
            }
            
            if (close < 0) {
                return false;
            }
        }
        
        return true;
    }
}

appraoch 5:
ab ek btt orr bta dp approach essentially krr kyaa rhi h : if ( aara h too open++ krri h, ) to open -- orr koi option ni but if * ara h to -- and ++ and same postiion heinaaa
mjhe bss yee check krna h ki koi range jo bnri h usme beech me 0 ara h yaa ni? iff aara h to possible h vrna niii

class ValidParanthesis {
    public boolean checkValidString(String s) {
        int min=0;
        int max=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                min=min+1;
                max=max+1;
            }else if(s.charAt(i)==')'){
                min=min-1;
                max=max-1;
            }else{
                min=min-1;
                max=max+1;
            }

            if(min<0){min=0;}
            if(max<0){return false;}
        }
        return min==0;
    }
}

thats ittt bss yehi approach lgaani h paaiji, max -ve hua means extra ) aaya h yee check krna h bss and interval me 0 check kroge isse better app apnaa min -ve hone hi mtt do
seedha -ve hote hi 0 krdooo
 */