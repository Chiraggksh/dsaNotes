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
