package dsaNotes.Arrays;
import java.util.*;

/* lc 3740 and 3741
nice tuple with min distance nikaalni h

normal observation bhaii dhyaan rkhh jb kbhi bhi question me equation aati h naa jse isme abs(i-j)+abs(j-k)....aisa kchh toh tryy to simplify it isse hmari cheeze bht sort hone lgjatii h
jse abs(i-j)....sb khulne ke baad bnjaegaa if i<j<k ---> (j-i)+(k-j)+(k-i) ---> 2(k-i) eventually toh mjhee bss ye chahieee

hence iski brute approach? n^3 hogi with this optimal checks if i want 

class Solution {
    public int minimumDistance(int[] nums) {
        int minValue=Integer.MAX_VALUE; //0 ni lena max value leni h 
        int n=nums.length;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]!=nums[j]){continue;} //k loop traverse kyu hi krna when we know ki j equal ni h toh ni aegaaa
                for(int k=j+1;k<n;k++){
                    if(nums[i]==nums[k]){ //most optimal check
                        minValue=Math.min(minValue,2*(k-i)); //this simplified formula
                        break; //break islie kyuki ab k ki value bdhegii and result increase hi hoga so dont increase k 
                    }
                }
            }
        }

        return minValue==Integer.MAX_VALUE? -1: minValue;
    }
}

optimal: bhaii dekhhh good approach itt is simple si btt hme ab n^3 ya n^2 me ni chahie thoda optimal chahiee
toh hum aisa kregee ek ek krke traverse krege and uske number vo jb jb aara h list me add krte jaegee .....uske indexes jse hi vo 3 ya usse bda hojata h toh bss max value update krtee rhegee thats it
isse 0(n) me ajaegaa apna solution same approach and hme ye pta h i,j,k agar m lera hu mne value nikaaldi toh k bdhane ki need ni h or agar k bdhega toh i and j bhi ek aage bdhna chahiee
this will be easily implemented in code usko bhi check krio hojaegaaaa

tc:0(n) and sc:0(n)
 */

class MinimumDistance {
    public int minimumDistance(int[] nums) {
        int n = nums.length;

        Map<Integer, List<Integer>> mp = new HashMap<>();
        int result = n;

        for (int k = 0; k < n; k++) {
            mp.putIfAbsent(nums[k], new ArrayList<>());
            mp.get(nums[k]).add(k);

            if (mp.get(nums[k]).size() >= 3) {
                List<Integer> list = mp.get(nums[k]);
                int siz = list.size();
                int i = list.get(siz - 3);
                result = Math.min(result, k - i);
            }
        }

        return result >= n ? -1 : 2 * result; //br brr 2 se multiply na krow simple end me krdenaa jb need ho
    }
}

//Triangle rule - normal basic maths : lc 3899
class InternalAngles {
    public double[] internalAngles(int[] sides) {
        int a = sides[0];
        int b = sides[1];
        int c = sides[2];

        // Triangle validity check if the sum of 2 sides is greater than the third one
        if (a + b > c && b + c > a && c + a > b) {

            // Law of Cosines ye tb use hotaa h jbb sides teeno di hui ho and we have to find the angle
            double angleA = Math.acos((b*b + c*c - a*a) / (2.0 * b * c)) * (180 / Math.PI);
            double angleB = Math.acos((a*a + c*c - b*b) / (2.0 * a * c)) * (180 / Math.PI);
            double angleC = Math.acos((a*a + b*b - c*c) / (2.0 * a * b)) * (180 / Math.PI);

            double[] result = new double[]{angleA, angleB, angleC};

            Arrays.sort(result);
            return result;
        }

        return new double[0];
    }
}