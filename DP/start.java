package dsaNotes.DP;

/*
0-1 knapsack 
mjhe pta h iski problem statement lene vahi items h such that the profit is maximum and i can just take it or leave it 
lets see why not greedy works?

chal ek eg: weight=[3,2,5]
            value=[30,40,60] MAX WT= 6
ab agar greedy tarike se jayega to dimaag khega value ke basis p sort krle and 60 lele but usse tu sirf vahi 60 value rkhh paega but agar tune dimaag lgaya hota
local maxima ke chakkar me greedy na hua hota and all possible combinations follow krta tb pta chlta ki bcc i can use 30,40 both and fir meri value 70 hojayegii hence we need to check all possible combinations


 */

/* ALL ABOUT DP:

dp bolti h those who cant remember the past are condemned to repeat itt vahi h bhaii 2 approaches h iski mainn: 

memoisation and tabulation--> memoisation is top down and tabulation is bottom up it is not necessary ki top down n to 0 hoga yaa bottom up 0 to n hogaa nooo
it all depends on your implementation skills and your workk so loosen up a bitt on that

now consider eg of fibbonacci: isme recurrence relation jo bnega vo ye hoga f(n-1) + f(n-2) and recursion code likhogee vahi and then it will have tc around exponential
but isme overlapping subproblems aati h jo ki alr solved hochuki h jse fib(2) already solve hochuki hogi to why would we solve it againn heinaa

so in memoisation we tend to store value of subproblems in map/table soo dp me -1 values daldo and jse hi compute hojaegii vo store krloww simplee
memoization me we think what is the maximum valuee that will be solved so fib(5) me 5 and there are 3 steps-> initialise array + return dp[n] + check if alr computed h yaa ni
so bhaii iski tc: 0(n) and sc:0(n) for recursion stack space and 0(n) for array work

tabulation: isme we go from base case to required solution jse 0 to 5 but recursion toh top down jaata h heina....so dp array initialise krow and vahi jaisa base case tha 0 and 1 ki value daldo dp array me
and iterative way se i=2 to n tkk jao thatss itt this would be our approach hence isme recursive way ni lgega iterative way lgegaa
so basically just look at the recurrence and try to convert it into tabulation this will be our code tc:0(n) and sc:0(n) so no recursion stack spaceee

how can we reduce space complexity?: ki 0(n) hi naa lgee
see isme mainly 2 hi variables ki need feel hori h heinaa: just n-1 and n-2 toh bss yee 2 variabless apne change krtee jaooo n bnjaegaa prev-1 and prev-1 bnjaegaa prev-2 huihuihui so same iterative wayy but isme array ki zrurt ni just an array

 */

/* dp20: min coins lc 322

check greedy folder me we know this will fail ....hence dp hi chahiee hogi this is a pattern of dp on subsequences
greedy why? coz there is no uniformity in bw denominations of coins so we use dp trying out all combos to reach target.....


class Solution {

    public int helper(int coins[],int idx, int amount){
        int i=idx;
        int numberCoins=0;

        while(i>=0 && amount!=0){
            if(coins[i]>amount){
                i--;
                continue;
            }
            numberCoins+=amount/coins[i];
            amount=amount%coins[i];
            i--;

        }

        if(amount!=0) return Integer.MAX_VALUE;
        else return numberCoins;

    }
    public int coinChange(int[] coins, int amount) {
        if (amount==0) return 0;
        Arrays.sort(coins);
        int ans=Integer.MAX_VALUE;

        for(int i=0;i<coins.length;i++){
            ans=Math.min(ans, helper(coins,i,amount));
        }

        return ans==Integer.MAX_VALUE? -1: ans;
        // int i=coins.length-1;
        
        
    }
}
approach: okayyy m jo sochrah thaa iss upr vale me its still greedy hi main eg: zruri ni ki bdi value ko ignore hi krdoge its just jo mathematical approach tu sochrha h it doesnot suits well here kyuki bhaii seedhi btt for eg 25/3 zruri ni terko 8 hi count chahiee ho aisa bhi hoskta h tjhee 2-3 chahiee ho and rest answer kisi orr jagah se heinaa
so this is a pattern of infinite supplies orr dhyaan rkhioo bhaiii ki tu idx-1 ni jaegaa u will be there at that particular idx onlyy and keep on checkingg
so there might be 2 options: particular idx check krna h yaa ni if ni toh f(idx-1.amount) hojaegaa ki piche check krloww else yaa fir sameee idx p hoke if amount<=coins[i] to f(idx,t-coins[i]) thats itt
so isse to infiite loop ajaegii? well actually no bhaiii teraa kaam ajaegaa and all problems hojaegii and then u take min of take and not take 

what will be its base case now:
if idx==0....if easily divisible toh apna return krdo target/coins[0] else return -1 ki bhaii not possible to divide toh return max or rather 1e9 kyuki aage 1+1+1+1 add hora to overflow na hojaee janaab

toh bhaii this was our recursion heinaa....
toh isse zruri ni u have to divide all and take max denominations only aap max ke 2,3,4,5 kitne bhi denominations leskte ho bhaijiii
iski tc >>0(2^n) kyuki yahaa tu ye ni h ki same idx p jaara h yaa ni jara no isse b bigg here u are at same idx in other call as well u will say exponential
and sc: 0(n)? no bhaii isse b zyada hoskta h recursion stack space coz u are at same idx 

so noww dp approach 

 */