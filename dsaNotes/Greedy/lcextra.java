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
