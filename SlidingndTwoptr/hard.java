package dsaNotes.SlidingndTwoptr;
import java.util.*;

/* longest substring with atmost k distinct characters

bhaii vahi fruits into basket jaisa question h yee toh simplee and beshht 
u have been given string: aaabbccd with k=2 toh distinct characters dkhne h usme toh ye tha unique elements substring toh m hasharray, hashmap ka kch bhi use krte krte aage dkhta jara tha and left seedha jump krr paara tha
but isme we are being asked ki atmost 2 distinct rkhskta hu soo how will you?

brute?
public int longestSubstringKDistinct(String s, int k) {
    int n = s.length();
    int maxLen = 0;

    for (int i = 0; i < n; i++) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int j = i; j < n; j++) {
            char ch = s.charAt(j);

            // add character
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // check distinct characters
            if (map.size() <= k) {
                maxLen = Math.max(maxLen, j - i + 1);
            } else {
                break; // more than k distinct → stop
            }
        }
    }

    return maxLen;
}

either u can use set or hashmap for brute

better me vahi bhaiii hashmap jse fruits valaa liaa tha ditto same approach
public int longestSubstringKDistinct(String s, int k) {
    int n = s.length();
    int left = 0;
    int maxLen = 0;

    HashMap<Character, Integer> map = new HashMap<>();

    for (int right = 0; right < n; right++) {
        char ch = s.charAt(right);

        // add current character
        map.put(ch, map.getOrDefault(ch, 0) + 1);

        // shrink window if invalid
        while (map.size() > k) {
            char leftChar = s.charAt(left);

            map.put(leftChar, map.get(leftChar) - 1);

            if (map.get(leftChar) == 0) {
                map.remove(leftChar);
            }

            left++;
        }

        // update answer
        maxLen = Math.max(maxLen, right - left + 1);
    }

    return maxLen;
} yee hoga hmara better onee
 nd optimal onee iss down

 with tc:0(n)
 */

 //isme exactly k distinct dkhnee thee
 class LongestSubstringk {
    public int longestKSubstr(String s, int k) {
        // code here
        int left=0;
        int maxLen=-1;
        
        HashMap<Character,Integer> map=new HashMap<>();
        
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            
            map.put(ch,map.getOrDefault(ch,0)+1);
            
            if(map.size()>k){
               char leftChar = s.charAt(left);
               map.put(leftChar, map.get(leftChar) - 1);
               if(map.get(leftChar)==0){
                   map.remove(leftChar);
               }
               left++;
            }
            
            if(map.size()==k){
                maxLen=Math.max(maxLen,right-left+1);
            }
            
        }
        
        return maxLen;
    }
}

/* number of subarrays with k different integers:
ki array di huiii h terko jsee : [1,2,1,3,4] now your work is to find number of subarrays jinme exactly k integers hone chahiee eg: 2,1,3 aisaa kch
iska ans 3 h : 2,1,3    1,3,4   1,2,1,3 yeee hongeee

ye hoga mera brute approach with n^2 and sc:0(n)
import java.util.*;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();

            for (int j = i; j < n; j++) {
                set.add(nums[j]);

                // If distinct elements == k → valid subarray
                if (set.size() == k) {
                    count++;
                }

                // If more than k, no need to expand further
                if (set.size() > k) {
                    break;
                }
            }
        }

        return count;
    }
}

so vahi we go with optimal sliding window and 2 ptr approach but here normal would not work
eg: [2,1,1,1,3,4,3,2] --> agar manle m k=3 h so right 0 se start hogaa and 2,1,1,1,3 tk jaega hashmap add krte krte the moment in reaches 3 map size 3 hojata h toh count=1
noww right ++ and greater hojaegaa so with logic while set size > k toh cut kregaa and aage jaega hence 2 removed and left reached 1
now 1,1,1,3,4 is valid so count++ hojaega noww reaches 3 again count ++ then 2 p aakee it will again start from left and jbtk km ni hojataa map se htaegaaa 1 reduce kregaa

but heree ek btt btaaa dont u think it missed out on a lot of cases?
vahi 1,1,1,3,4 liaa it could have taken 1,1,3,4 and 1,3,4 as well but ni liaa and when we are not sure of ki left bdhau ya right bdhau hence we tweak our approach
so same number of subarrays vali approach lgaoo

tc: 0(2n*2) sc: 0(n)

*/

class SubarraysKDistinct {

    public int helper(int nums[],int k){
        if(k<0){return 0;}
        int left=0;
        int count=0;
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int right=0;right<n;right++){
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);

            while(map.size()>k){
                map.put(nums[left],map.get(nums[left])-1);
                if(map.get(nums[left])==0){
                    map.remove(nums[left]);
                }
                left++;
            }

            if(map.size()<=k){
                count+=(right-left+1);
            }
        }

        return count;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        int a=helper(nums,k);
        int b=helper(nums,k-1);

        return a-b;
     }
}

/* minimum window substring 
 example: s="ddaaabbca" and t="abc" terko minimum window dkhni h jisme yee sb satisfy hokee aaraa ho
 again if t="abbc" hota toh terko minimum window me abbc hi dkhnaa h occurence bhi same honi chahieee

 okay if u are thinking ki m hashmap me t store kruga and dusre me s ke store kruga but this would be trouble some better approach would be same hashmap me hi kroww
 phlee t ke add krdoww: a->1, b->1, c->1 and then s se start kroww if ni milta then -1 krdoo else usme -1 krdo but agar h toh -1 ke sath sath count++ krdena coz jo window hm dkhre h means usme t ka element h koi
 if count==t.size hojata h means hme milgya h apna kaam and we can break out of the loop and then size min store kroww and start and len ko dusri jagah store kroww taki generate krr paoo substring

 this would be brute and iska code tc:0(n^2) and sc:0(256)

 class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        String ans = "";
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            int[] freq = new int[128];

            // fill t
            for (char ch : t.toCharArray()) {
                freq[ch]++;
            }

            int required = t.length();

            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);

                if (freq[ch] > 0) {
                    required--;
                }
                freq[ch]--;

                if (required == 0) {
                    int len = j - i + 1;

                    if (len < minLen) {
                        minLen = len;
                        ans = s.substring(i, j + 1); //or can just have store start idx
                    }
                    break;
                }
            }
        }

        return ans;
    }
}
this would be our brute approach

now optimal one: bhaiii simple si btt h : sliding window usee krrr abb
approach yehi rhegi : eg" ddaaabbca and t=abc toh hashmap me ya array me store krlo t ke elements
right se start hogaa and -- hota rhega and jse hi value greater aati h we will count++ and jse hi count==3 hojata h 
or jb hme window miljaega then we will shrink with help of left and ++ krte jaegee and minimum window dhoondege

tc:0(m+2n) sc:0(256)
 */

class MINWINDOW {
    public String minWindow(String s, String t) {
        int left=0;
        int count=0;
        int hash[]=new int[256];
        int minLength=Integer.MAX_VALUE;
        int m=t.length();
        int n=s.length();
        int startIdx=-1;

        for(int right=0;right<m;right++){
            char ch=t.charAt(right);
            hash[ch]++;
        }

        for(int right=0;right<n;right++){
            char ch=s.charAt(right);

            if(hash[ch]>0){
                count++;
            }
            hash[ch]--;

            while(count==m){
                if(minLength> right-left+1){
                    minLength=right-left+1;
                    startIdx=left;
                }
                char ch1=s.charAt(left);
                hash[ch1]++;
                if(hash[ch1]>0){count--;}
                left++;


            }
        }

        return startIdx==-1? "": s.substring(startIdx,startIdx+minLength);

    }
}

/* minimum window subsequence : bhaii terko abb new concept h subsequence chahiee not substring 

subsequence means characters must appear in order but aisa ni ki sequence me hi aarhee ho

class GfG {

    // function to check if s2 is a subsequence of sub
    static boolean isSubsequence(String sub, String s2) {
        int i = 0, j = 0;
        while (i < sub.length() && j < s2.length()) {
            if (sub.charAt(i) == s2.charAt(j)) j++;
            i++;
        }
        return j == s2.length();
    }

    // function to find the smallest substring of s1
    // containing s2 as subsequence
    static String minWindow(String s1, String s2) {
        int n = s1.length();
        String ans = "";
        int minLen = Integer.MAX_VALUE;

        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                String sub = s1.substring(start, end + 1);
                if (isSubsequence(sub, s2)) {
                    if (sub.length() < minLen) {
                        minLen = sub.length();
                        ans = sub;
                    }
                    // no need to extend further for this start
                    // as we want smallest
                    break;
                }
            }
        }
        return ans;
    }

}

ye toh hoga mera brute approach tc: 0(n^3) and sc:0(1)

ab 2 ptr approach
The idea is to iterate through s1 and, for each position where the first character of s2 matches, move forward with two pointers to find the complete subsequence s2.
Once matched, backtrack from the end position to shrink the window to the smallest substring that still contains s2 as a subsequence.
Track the minimum-length substring found and update it whenever a smaller one is discovered.
If no match is found, return an empty string.

class GfG {

    static String minWindow(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        String ans = "";
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            // find starting point where s1[i] matches s2[0]
            if (s1.charAt(i) == s2.charAt(0)) {
                int p1 = i, p2 = 0;

                // move forward until s2 is matched
                while (p1 < n && p2 < m) {
                    if (s1.charAt(p1) == s2.charAt(p2)) p2++;
                    p1++;
                }

                // if we matched all characters of s2
                if (p2 == m) {
                    // last matched index
                    int end = p1 - 1;
                    p2 = m - 1;

                    // backtrack to find minimal starting index
                    while (end >= i) {
                        if (s1.charAt(end) == s2.charAt(p2)) p2--;
                        if (p2 < 0) break;
                        end--;
                    }

                    int start = end;
                    int len = p1 - start;
                    if (len < minLen) {
                        minLen = len;
                        ans = s1.substring(start, start + len);
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s1 = "abcdebdde";
        String s2 = "bde";
        System.out.println(minWindow(s1, s2));
    }
}

tc:0(n^2) and sc:0(1)
 */
