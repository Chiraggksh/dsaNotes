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
