

/* lc 1611: min one bit operations to make integer 0

rules: 1st easy h 2nd smjh: i change krna h to uske aage.....i-1 (right) 1 h and baaki uske bdd aage tk 0 honaa chahieee

question : which direction to left to right solve krna chahiee yaa left to right?...right to left jaoge to manlo if 100000 agya to aage dobara 1 krna pdega....hence bdhegaa
hence left to rightt.....

100 to 000 x steps lera h to 000 to 100 bhi x hi legaa na...ezz pezz
to total kitna lgegaaa.... if 1000 hota to total ata 1+2*f(n-1)
abhi hum vo case leree h jisme sirf ith bit set h 

now what if multiple bits set ho to 
chal ek example case leteee h suppose u were given to change 1000 to 0000 tb to we knww how we will do itt

eg: in states me change hoga..1000-1001-1011-1010-1110-1111-1101-1100 ese eseee
now if 1100 se 0000 pucha jata to? to simplee bhaiii apnaa 1000 se 0000 jo value ari thi usme se minus krdegeee 1000 to 1100 jitne steps lgee thats ittt

now how to get other part: so we can say hmne 000 ko 100 me convert kia h hence 1000-> 1100 henceee to jitne step 000 to 100 lgega thats itt bngyaa kaam
f(3)-f(2) 3 and 2 are bits

what if bdaa number: jse f(110010) -> f(100000)-f(10010)
                                      f(100000)-(f(10000)-f(0010))
                                      overall f(100000)-f(1000)+f(10) whenver u encounter bits just write their answers thats itt bhaiii

                                      and alternate meee + - chlta rhegaaa

phle hi nikaal lo 32 bits tk utne hi hooskte h bss f(0) to f(32) thats itt and then jb jb set h tb tb alternate krte jaooo

tc:0(30) and sc 0(30) itan hi lgegaaaaa

class Solution {
    public int minimumOneBitOperations(int n) {
        long arr[]=new long[32];
        arr[0]=1; //coz of 0 indexed thing

        for(int i=1;i<32;i++){
            arr[i]=1+2*arr[i-1];
        }

        long ans=0;
        int sign=1;
        for(int i=31;i>=0;i--){
            if((1<<i & n)!=0){
                if(sign==1){
                    ans=ans+arr[i];
                }else{
                    ans=ans-arr[i];
                }
                sign=sign*-1;
            }
        }

        return (int) ans;
    }
}

thats itt
 */


/* lc 3644: max k to sort a permutation

bhaii simple si btt h sort krni h swap tbhi krskta hu jb k hoga means mjhe k chahiee
brute approach:

max k phle dkhow kitna possible h if numbers are from 0 to n-1 to max k ki value n-2 hoskti h kyuki and ki property hoti h ki vo 2 numbers se hoga to either equal to smaller or less than smaller hoga
hence max possible is swap of n-1 and n-2.....so u start with k=n-2 and uske all possible pairs bnake check kroge: kiskiska k h usko ek jagah rkhoge and if swap possible h and sort hopara h, to kehdegee yess but it is tiring processs bht lambaa rhegaa

optimal: simple si btt bhaii iterate krro na: phle max maanlo k to be 1111 jo b ho, and then keep iterating and then check kro if position alg h to vo and me aegaa hi, means and me aega and if and me aegaa to number utna hona chahiee ya chota, means1 bit jo set h vo utni hi honi chahie bdi ni hosktiii
         to jo 1 bit k mee extra h use htadooo--> by simply AND k krkeee and then keep doing like this simple hojaegaaa
         initialise k as -1, uski sarii bit set hoti h 
code:
class Solution {
    public int sortPermutation(int[] nums) {
        int k=-1;
        int n=nums.length;

        for(int i=0;i<n;i++){
            if(nums[i]!=i){
                k=k&(nums[i]);
            }
        }

        return k==-1? 0:k;
    }
}

*/
