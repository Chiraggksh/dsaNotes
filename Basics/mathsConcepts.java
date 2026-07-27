package dsaNotes.Basics;

/* binary exponentiation / fast exponentiation what is this?

efficient way to calculate big powers jse a^b vse bht time lgta around 0(n) but now u can do this in 0(logb) tc

2^100 krna hota to 100 times multiply krta so 0(b)

maths property krdoo.....a^b hojaegaa (a^b/2)*2; ye to hua if even otherwise u can use odd

pseudo code:
f(a,b): int half=findpow(a,b/2) nikaalo then half*half and then if even toh return ans else a se multiplyy
base case if b==0 return 1 thats itt
hence log(b) with base 2

 static long power(long a, long b) {
        if (b == 0)
            return 1;

        long half = power(a, b / 2);

        if (b % 2 == 0)
            return half * half;
        else
            return a * half * half;
    }

if with mod is there
static long MOD = 1000000007;

static long power(long a, long b) {
    if (b == 0)
        return 1;

    long half = power(a, b / 2);

    if (b % 2 == 0)
        return (half * half) % MOD;
    else
        return (a * ((half * half) % MOD)) % MOD;
}


this is recursive so iterative b hoskta h

static long power(long a, long b) {

    long ans = 1;

    while (b > 0) {

        if (b % 2 == 1)
            ans = ans * a;

        a = a * a;
        b = b / 2;
    }

    return ans;
}


extra knowledge: numbers k sath modulo krlena and then modulo krlena jaha jaha multiplyy krdoww


ye toh tha numbers ka tarika what if we want to find ans with bits?:if orr bhi bde numbers ho?
bits vaalaa tarikaa: 

bhaii basically 3^13 h naa to 13 ko bits me krlee so 1101 means 8+4+1 ...so 3^(8+4+1)---> 3^8 * 3^4 * 3^1 so ab hme 3^13 ni chahiee we just need
3^1, 3^2, 3^4, 3^8...meaning square krtee jaoo apnaa

long power(long a, long b) {
        long ans = 1;

        while (b > 0) {
            if ((b & 1) == 1)
                ans = (ans * a) % MOD;

            a = (a * a) % MOD;
            b >>= 1;
        }

        return ans;
    }


 */

/* modular nCr using fermat little theorem

basic arithmetic hoti h ki a/b krdia divide krdiaa but modular arithmetic me u just care about remainder bhaii a%b=something tjhe vo bss remainder chahiee nothing else
chahe multiply kr, divide krr yaa kch krrr thats it 
and it is used heavily with large numbers

now we will learn about modular nCr ki vo kse nikaalte h nCr value bht bdaa aaskta h as n! aisa kchh mod is 1e9+7 yaa kuch bhi prime numberrr

hme zrurt kyu pdii bhaii firr sb kch simple to lgg rha h? no? : zrurt mainly bhaii division me pdegi...modular me normal divide ni krskte app janaab
bhaii ek baat bta chal tu krlege 3%7 and 7%7 what if number ajaeeee 3/2%7 now??? 1.5%7 kse kregaaa??? 

hence what we do is 3*2^-1 % 7 aisa kch krte h to basically modular inverse of 2 mod 7 krlowww and then usko 3 se multiplyy krdo correct anss aegaa
ab ye modular inverse of 2%7 aisa kyaa h bhaii iska mtlbb ki agar tum 2 ko kisi number se multiply kro and % 7 krdoww to ans 1 ana chahiee so 2*4%7=1 henceee
4 is actually modular inverse of 2%7 so it would be 3*4%7=5 toh isi ka shortcut tarika btayaaa fermat nee

vo bolte h ki bhamiya itna brute approach kyuu lgaree ho 
if u need modular inverse of a mod m....a^m-2 %m krdo thats itt ab m to bht bdaa hoskta h simple paaji binary exponentiation lgadoo bsss

now how this helps to find nCr?:
to func bnaloo simple si btt array me daldo and then iteratively phle hi compute krloo like this 


long[] fact;
    long[] invFact;

    long power(long a, long b) {
        long ans = 1;

        while (b > 0) {
            if ((b & 1) == 1)
                ans = (ans * a) % MOD;

            a = (a * a) % MOD;
            b >>= 1;
        }

        return ans;
    }

    void precompute(int n) {
        fact = new long[n + 1];
        invFact = new long[n + 1];

        fact[0] = 1;

        for (int i = 1; i <= n; i++)
            fact[i] = (fact[i - 1] * i) % MOD;

        invFact[n] = power(fact[n], MOD - 2);

        for (int i = n - 1; i >= 0; i--)
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
    }

    int nCr(int n, int r) {
        if (r < 0 || r > n)
            return 0;

        return (int) (((fact[n] * invFact[r]) % MOD * invFact[n - r]) % MOD);
    }

its tc is around log 
similar: lc 2338 and 3881 

lc 3881: Direction Assignments with Exactly K Visible People

smjh to ayaa ni ki kyaa bolgyee orr kyaa use krrskte h isliee watching video sol

bhaii very lullu questionn abe tekoo ek position dedi...jiski value hmesha 2 hi possibble ways hongee noww bchaa n-1 places....usme bhaii terko n-1Ck values chahieee firr bss usko 2 se multiply will be your anss thats itt


ek combination ka hi concept bhaii 5 people h tjhe 2 jagah p bithanaa h so how will you?  5*4/2 hota h buy kyu...5 tarika * 4 tarike / 2 aisa bhi to hoskta h ki 2nd idx apne first me lia and then 3rd orr....3rd phle liaa and then 2 ye eventually same hi to huee hence / by 2

class Solution {
    int mod=(int) 1e9+7;
    long fact[];
    long invFact[];

    public long power(long a, long b){
        long ans=1;
        while(b>0){
            if((b&1)==1){
                ans=(ans*a)%mod;
            }
            a=(a*a)%mod;
            b=b>>1;
        }
        return ans;
    }

    public void populate(int n){
        fact=new long[n+1];
        invFact=new long[n+1];
        fact[0]=1;
        for(int i=1;i<=n;i++){
            fact[i]=(fact[i-1]*i)%mod;
        }

        invFact[n]=power(fact[n],1L*mod-2);
        for(int i=n-1;i>=0;i--){
            invFact[i]=(invFact[i+1]*(i+1))%mod;
        }

    }

    public int nCr(int n, int r){
        return (int) ((((fact[n]*invFact[n-r])%mod)*invFact[r])%mod);
    }
    public int countVisiblePeople(int n, int pos, int k) {
        populate(n);
        return (2*nCr(n-1,k))%mod;
    }
}

this is the code
 */
