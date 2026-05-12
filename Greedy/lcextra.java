package dsaNotes.Greedy;

/* bag of tokens problem: lc 948

very easy question score bdhana tha bss
class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int n=tokens.length;
        int right= n-1;
        int left=0;
        int score=0;
        int maxScore=0;


        while(left<=right){
            if(tokens[left]<=power){
                power-=tokens[left];
                score++;
                maxScore=Math.max(maxScore, score);
                left++;
            } else if(score>=1){
                power+=tokens[right];
                score--;
                right--;
            } else{
                return maxScore;
            }

        }

        return maxScore;
    }
}

 */

/* boats to save peopleeeee lc 881

2 bnde akste h bss and limit de rkhi h and people weight arr

so this was my code khudse which got submitted:
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n=people.length;
        int sum=0;
        int boats=0;
        int i=0;
        int right=n-1;

       while(i<=right){
        while(people[right]>limit){right--;}
        sum+=people[right];
        right--;

        if(i<=right && sum<limit){
            sum+=people[i];
            i++;
            
        }

        if(sum>limit){
            i--;
        }
        boats++;
        sum=0;
       }

       return boats;
    }
}

now code story with mik code:
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n=people.length;
        int sum=0;
        int boats=0;
        int i=0;
        int right=n-1;

       while(i<=right){
        while(people[right]>limit){right--;}
        sum+=people[right];
        right--;

        if(i<=right && sum<limit){
            sum+=people[i];
            i++;
            
        }

        if(sum>limit){
            i--;
        }
        boats++;
        sum=0;
       }

       return boats;
    }
}

seedha 2 ptr lgaoo na janaab
 */

/*
lc 3914: min operations to make array non decreasing:

bhaii vahi approach ki tu ksee krr skta h : agar manle tu if nums[i]<nums[i-1] hojata h toh mjhe bss agar mne ek element ka subarray liaa toh mere lie bht bt vali btt h operations bdh jaegee heina so better: koshish kro subarray lere ho puri
ye sbse beshtt strategy h bhaii kyuki isse hmara anss naa to khrb hora h , naa itna optimise hora difference stays same -> jb b chotu ajaee toh puri subarray me change maaro sbse beshht approach h ye ek ek element ko loge to ans khrbb aegaa
ab beshht approach as we know ki difference same hi rhega no matter m kitna bdhaaalu toh agar still element chota hota h toh ans me add krte jaoo good approach bhaiii genwinn

class Solution {
    public long minOperations(int[] nums) {
       int n=nums.length;
       long count=0;

       for(int i=1;i<n;i++){
        if(nums[i]<nums[i-1]){
            count+=nums[i-1]-nums[i];
        }

       } 
       return count;
    }
}
sortedd bhaii ittu sa tha qosan bss
*/

/* minimise array sum using divisible replacement : lc 3927

bhai isme o(n^2) ka approach ye hoga ki phle toh chalo sort krlo and end se check krtee rho ek ek element and then first se check kroww konsa aisa divisor h jo usko dividee krra h
isse ajaegaa but tc would be 0(n^2)

2 sol:

space optimised:
bhaiii good approach this is : apna shanti se dkhh this one is space optimised : toh hmne kyaa kiaa sbhi elements ko ordered hashmap me daldiaa with their frequencies and then ek ek krke element chlayaaa (note: order is important takiii sb ek ek krkee hore ho)
then hrr ek element hashmap kaa maxx element tkk traverse krega ki uska element exist krta h ya ni and if exist krta h toh sum me add krdow and uski freq = 0 krdoww thats itt.....isse good hojaegaa orr aage kisi number me use bhi ni aegaa
eseee hrr ek elementtt

toh time complexity: nlogn for keeping a hashmap ordered + n * for every element vo kaam krega toh m/el1 + m/el2 + m/el3......hojaga m(1/el1+ 1/el2 + 1/el3....) total hojaegaa mlogm * logm (for hasmap lookup)
hence total hojaegaaa nlogn + mlogm^2
and space complexity optimised : 0(n) just hashmap....

class Solution {
    public long minArraySum(int[] nums) {
        TreeMap<Long,Long> map=new TreeMap<>();
        Long max=Long.MIN_VALUE;
        int n=nums.length;

        for(int i=0;i<n;i++){
            map.put((long) nums[i],map.getOrDefault((long) nums[i],0L)+1L);
            max=Math.max(max,nums[i]);
        }
        long sum=0;

        for(Long a: map.keySet()){
            if(map.get(a)!=0){
                for(long curr=a;curr<=max;curr+=a){
                    if(map.containsKey(curr) && map.get(curr)!=0){
                        sum+=a*map.get(curr);
                        map.put(curr,0L);;
                    
                    }
                }
            
                    
                
            }


        }

        return sum;
    }
}
try to have everything in long this will help u in longer run vrna bht dikktee ari h


time optimised: sieve methodd use kregee isme hum
nothinggg ek array bnaloo different than this: jismee maxel+1 tkk ka size h anddd usmee freq rkhloo now start with same process and ek ek krkee sb elementt ke multiple prr jao and if 0 ni h toh add krdoo thats itt nothing else

sieve method observation: When you need information about MANY numbers from 1 to N repeatedly.

so tc: 0(m+nlogn)

class Solution {
    public long minArraySum(int[] nums) {
        int n=nums.length;
        long max=Arrays.stream(nums).max().getAsInt();

        long freq[]=new long[(int) max+1];

        for(Integer a: nums){
            freq[a]++;
        }

        long sum=0;
        for(long a=0;a<=max;a++){
            if (freq[(int) a] == 0) continue;
             for(long curr=a;curr<=max;curr+=a){
                if(freq[(int) curr]>0){
                    sum += freq[(int) curr] * a;
                    freq[(int) curr] = 0;
                }
             }
        }

        return sum;
       
    }
}
 */

