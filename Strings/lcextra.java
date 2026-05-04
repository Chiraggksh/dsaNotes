/* lc 2452 : words within 2 edits of dictionary

bhai iske constraint bht chotee h sooo aram se apnaa ek ek krkee checkk krrr brute force se question solve krr that would be besthht
trie ni lgaegeee hum -- tb use krte jb prefix matching hotiii 

class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> result = new ArrayList<>();

        for (String query : queries) {

            for (String s : dictionary) {
                int diff = 0;

                for (int i = 0; i < query.length(); i++) {
                    if (query.charAt(i) != s.charAt(i)) {
                        diff++;
                    }

                    if (diff > 2)
                        break;
                }

                if (diff <= 2) {
                    result.add(query);
                    break;
                }
            }
        }

        return result;
    }
}

normal brute approach tc:0(n*q*d)
 */

/* rotate string: lc 796

class Solution {
    public boolean rotateString(String s, String goal) {
        int n=s.length();
        if(n!=goal.length()) return false;

        for(int i=0;i<n;i++){
            if(s.charAt(i)==goal.charAt(0)){
                int k=0;
                boolean match=true;
                for(int j=i;j<n;j++){
                    if(s.charAt(j)!=goal.charAt(k++)){
                        match=false;
                        break;
                    }
                }
                for(int j=0;j<i && match;j++){
                    if(s.charAt(j)!=goal.charAt(k++)){
                        match=false;
                        break;
                    }
                }

                if(match) return true;
            }
        }

        return false;
    }
}

ye thi brute approach baaki approaches b dkhni h 
brute ek orr hoskti thi bhaii ki m rotate actually kr rha hu and jse hi rotatedString==str toh return true else false; simpell as that 
main cheez h ki function ko rotate kse krna h

ab rotate krne ke ways:
public class RotateString {
    public static void main(String[] args) {
        String s = "abcdef";
        int k = 2;

        int n = s.length();
        k = k % n;  // handle cases where k > length

        String result = s.substring(n - k) + s.substring(0, n - k);

        System.out.println(result);
    }
}

public class RotateStringDSA {
    
    public static void reverse(char[] arr, int start, int end) {
        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        String s = "abcdef";
        int k = 2;

        char[] arr = s.toCharArray();
        int n = arr.length;

        k = k % n;

        // Step 1: Reverse whole array
        reverse(arr, 0, n - 1);

        // Step 2: Reverse first k elements
        reverse(arr, 0, k - 1);

        // Step 3: Reverse remaining elements
        reverse(arr, k, n - 1);

        System.out.println(new String(arr));
    }
} or could have used this approach

or again mine approach would be this :
class Solution {

    public String rotateRight(String s, int k){
        int n = s.length();
        char[] arr = new char[n];

        k = k % n;

        // Shift first part
        for(int i = 0; i < n - k; i++){
            arr[i + k] = s.charAt(i);
        }

        // Shift last k elements to front
        int idx = 0;
        for(int i = n - k; i < n; i++){
            arr[idx++] = s.charAt(i);
        }

        return new String(arr);
    }

    public boolean rotateString(String s, String goal) {
        int n = s.length();
        int m = goal.length();

        if(n != m) return false;

        for(int i = 0; i < n; i++){
            String res = rotateRight(s, i);
            if(res.equals(goal)) return true;
        }

        return false;
    }
}

yee sb hgyaa bhaii brute approach : ab use krte h optimal onee 
agar aap string me concatenate krdete ho again string tohh uske subsets teree rotated ans hotee h jse eg deta hu
abc ka shift kya hoga : abc, bca, cab right toh add krdeee abcabc: now here u can find abc, bca, cab, abc etcc
and search krdoww kmp algo see it would take 0(n) time complexity

tn:0(n) and sc:0(2n) thats itt

code story with mik ka beautiful approach:
class Solution {
    public boolean rotateString(String s, String goal) {
        int m = s.length();
        int n = goal.length();

        // If the lengths are not equal, they can't be rotations
        if (m != n) {
            return false;
        }

        // Check all possible rotations
        for (int rotationCount = 1; rotationCount <= m; ++rotationCount) {
            // Perform one rotation by shifting left by one character
            s = s.substring(1) + s.charAt(0);
            if (s.equals(goal)) {
                return true;
            }
        }
        return false;
    }
}
of o(n^2) tc and now kmp


 */