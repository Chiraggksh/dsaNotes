
// Full dp on strings

/* lc 1143 : longest common subsequence

good question i thought of maintaining counter ptr i and j but question glt pdhlia bhaiii... the thing is u need to find common subsequences from both 

subequence? hota kya h 2^n bnsktee h overall
A subsequence of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

For example, "ace" is a subsequence of "abcde"

brute approach kya hogi: dono kaa 2^n subsequence bnaloo and then linear check kroww but this will be too much
 
ajao phle recurrence bnate h : recurrence ke kch rules hote h bhaii
1) express everything in terms of indexes (isme 2 indexes lgege kyuki 2 string h alg alg indexes): if f(3,4) means str1 ka 0 to 3 and str2 ka 0 to 4 
2) explore possibility on that index
3) take the best among them

 toh iska recursion code kya hoga:

 bhai simple f(i1,i2)-> base case if i1<0 || i2<0 return 0; if charat(i1)==charat(i2) then return 1+f(i1-1,i2-1) else return max of f(i1-1.i2) and f(i1,i2-1) thats itt
 yehi approach thi recursion ki
2^n *2^m this will be exponential

so we have to optimise: check if overlapping subproblems? so that we can apply memoisation
memoisation ka code bhi hojaegaa with dp[n][m]

memoise tc: 0(n*m) and sc hogi: 0(n*m) for dp and 0(n+m) for aux stack space: this aux stack space n+m is because: kyuki hrr string se u are either ommiting s1 or s2 so overall ek ek character ka ek stack lera h so overall n+m

tabulation?: ab isme base case is negative so u cant create dp array of negative indexes so u can either put condition or can just do shifting of indexes 
tabulation bhi likhdega chal tuuu

one more option space optimised bhai mere -1 tk hi dkhrha h naa tu then why need full array apnaa tu prev and curr lele bss thats it


//recursion code tc: 0(2^n * 2^m basically 2^n+m)
class Solution {
    int n;
    int m;

    public int helper(int i1, int i2, String text1, String text2){
        if(i1<0 || i2<0) return 0;
        if(text1.charAt(i1)==text2.charAt(i2)){
            return 1+helper(i1-1,i2-1,text1,text2);
        }else{
            return Math.max(helper(i1-1,i2,text1,text2), helper(i1,i2-1,text1,text2));
        }
    }
    public int longestCommonSubsequence(String text1, String text2) {
        n=text1.length();
        m=text2.length();

        return helper(n-1,m-1,text1,text2);
    }
}

//memoisation codee
class Solution {
    int n;
    int m;
    int dp[][];

    public int helper(int i1, int i2, String text1, String text2){
        if(i1<0 || i2<0) return 0;
        if(dp[i1][i2]!=-1) return dp[i1][i2];
        if(text1.charAt(i1)==text2.charAt(i2)){
            return dp[i1][i2]=1+helper(i1-1,i2-1,text1,text2);
        }else{
            return dp[i1][i2]=Math.max(helper(i1-1,i2,text1,text2), helper(i1,i2-1,text1,text2));
        }
    }
    public int longestCommonSubsequence(String text1, String text2) {
        n=text1.length();
        m=text2.length();
        dp=new int[n][m];
        for(int a[]: dp){
            Arrays.fill(a,-1);
        }

        return helper(n-1,m-1,text1,text2);
    }
}

//tabulation code

class Solution {
    int n;
    int m;
    int dp[][];

    public int longestCommonSubsequence(String text1, String text2) {
        n=text1.length();
        m=text2.length();
        dp=new int[n+1][m+1];
        for(int j=0;j<=m;j++){
            dp[0][j]=0;
        }
        for(int i=0;i<=n;i++){
            dp[i][0]=0;
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
}

//space optimised tabulation code

class Solution {
    int n;
    int m;
    int prev[];
    int curr[];

    public int longestCommonSubsequence(String text1, String text2) {
        n=text1.length();
        m=text2.length();
        prev=new int[m+1];
        curr=new int[m+1];

        for(int j=0;j<=m;j++){
            prev[j]=0;
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    curr[j]=1+prev[j-1];
                }else{
                    curr[j]=Math.max(prev[j],curr[j-1]);
                }
            }
            int temp[]=prev;
            prev=curr;
            curr=temp;
            Arrays.fill(curr,0);
        }
        return prev[m];
    }
}

 */
