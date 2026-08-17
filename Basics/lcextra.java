


/* lc : 788 rotated digits:
 
bhaii mne socha ek ek element p jake 
class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();

    public Solution(){
        map.put(0,0);
        map.put(1,1);
        map.put(8,8);
        map.put(2,5);
        map.put(5,2);
        map.put(6,9);
        map.put(9,6);
    }
    public boolean isNice(int x){
        int b=x;
        int ans=0;

        while(b!=0){
            int c=b%10;
            if(c==3 || c==4 || c==7) return false;
            ans=(ans*10)+map.get(c);

            b=b/10;

        }

        if(ans==x) return false;
        return true;
    }

    public int rotatedDigits(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isNice(i)){
                count++;
            }
        }

        return count;
        
    }
} but it will break kyuki mera anss rotated form mee aara h mjhe rotate krnaa thee

so beshht approach ans nikaalne ki zrurt kyu h bss ye check krr ki 2,5,6,9 aara h yaa ni agar ek brr bhi aara h means digit change hogi and then u are good to go bhaiii
class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();

    public Solution(){
        map.put(0,0);
        map.put(1,1);
        map.put(8,8);
        map.put(2,5);
        map.put(5,2);
        map.put(6,9);
        map.put(9,6);
    }
    public boolean isNice(int x){
        while(x!=0){
            int c=x%10;
            if(c==3 || c==4 || c==7) return false;
            else if(c==2 || c==5 || c==6 || c==9) return true;
        

            x=x/10;

        }

        return false;
        
    }

    public int rotatedDigits(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isNice(i)){
                count++;
            }
        }

        return count;
        
    }
} both failedd bhaii ye bhi fail hgyaa 

now watch codestory with mik approach::

1) areee bhaii appraoch to sahi thi but ek glti krdii tune phle hi return kradia but ek btt bta agar 2,5,6,9 k baad koi invalid number aaya to? vo to fir b count krra h ni? hence think logically 

class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();

    public Solution(){
        map.put(0,0);
        map.put(1,1);
        map.put(8,8);
        map.put(2,5);
        map.put(5,2);
        map.put(6,9);
        map.put(9,6);
    }
    public boolean isNice(int x){
        boolean changed=false;
        while(x!=0){
            int c=x%10;
            if(c==3 || c==4 || c==7) return false;
            else if(c==2 || c==5 || c==6 || c==9) changed=true;
        

            x=x/10;

        }

        return changed;
        
    }

    public int rotatedDigits(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isNice(i)){
                count++;
            }
        }

        return count;
        
    }
}
tc: 0(n)* log base 10 (num)

now approach 2: baaki recursion and dp se hi hojaegaa
 */

/* lc 50: pow(x,n)

bhai isme vahi brute approach lgaegaaa to iterative tarike se o(n) tk jaegaa teraa

better do this: pow(x,n) hojaegaa around pow(x*x,n/2) recursion me and odd hojaega x*pow(x*x,n/2); this will be much helpful

class Solution {

    public double pow(double x, long n){
        if(n==0) return 1.0;
        if(n%2==0) return pow(x*x,n/2);
        else return x*pow(x*x,(n-1)/2);
    }
    public double myPow(double x, int n) {
        long n1=1L*n;

        if(n1<0){
            x=1/x;
            n1=-n1;
        }

        return pow(x,n1);
    }
}

now question: why did we convert into long the ans iss integer overflow:

32 bit integer me value -2^31 negative and  2^31-1 positive hoti h as one is zero
toh jb hum -2^31 ko positive me change krege toh it will overflow hence we dont want it to overflow islie hmne n ko long me convert kiaa and rest was easy and cake walk

THIS whole process is called binary exponentiation....
 */

/* 3702 longest subsequence with non zero bitwise xor

bhai 0(n) sol dkhnaa h too tuu sarii array ka xor lele if not zero to bdhiaa...if xor 0 h to means kisi ek element ka xor equal hua hoga baaki elements ke xor se hence x^x=0
so what u can do....simple n-1 return krdeee but one more corner case if sbhi zero hue to?
to return 0

class Solution {
    public int longestSubsequence(int[] nums) {
        int xor=0;
        int n=nums.length;
        boolean allZeroes=true;

        for(int i=0;i<n;i++){
            if(nums[i]!=0) allZeroes=false;
            xor^=nums[i];
        }

        if(allZeroes) return 0;
        if(xor!=0) return n;
        return n-1;
    }
}
 */