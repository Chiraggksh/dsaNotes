package dsaNotes.Strings;

/*  Remove outermost paranthesis: lc 1021:

okay so meri approach ye thi i used this by stack and jse hi boundary logic lgata rhaa and sb me append krta rhaa
class Solution {
    public String removeOuterParentheses(String s) {
        int n=s.length();
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);

            if(ch=='('){
                if(!st.isEmpty()) sb.append('(');
                st.add('(');
            }else{
                if(st.size()>1) sb.append(')');
                st.pop();
            }
        }

        return sb.toString();
    }
}

now lets see strivers approach
why need stack bhaii? kyu lena itna time complexity rather just have count variablee

class Solution {
    public String removeOuterParentheses(String s) {
        int n=s.length();
        int counter=0;
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);

            if(ch=='('){
                counter++;
                if(counter>1) sb.append('(');
            }else{
                counter--;
                if(counter>=1) sb.append(')');
            }
        }

        return sb.toString();
    }
}
isse tc:0(n) and sc0(1) simpleee
 */

/* lc 151 : reverse words in a string

this was my approach
class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String words[]=s.split("\\s+");
        int n=words.length;
        StringBuilder sb=new StringBuilder();

        for(int i=n-1;i>=0;i--){
            sb.append(words[i]);
            if(i>0) sb.append(" ");
        }

        return sb.toString();
    }
}

now striver article:
brute approach: bina split method use kiee list me dalo, reverse kro and then new string bnaoo

public String reverseWords(String s) {
        // List to store words
        List<String> words = new ArrayList<>();
        
        // StringBuilder to store a single word
        StringBuilder word = new StringBuilder();
        
        // Traverse each character in the string
        for (int i = 0; i < s.length(); i++) {
            // If it's not a space, add it to current word
            if (s.charAt(i) != ' ') {
                word.append(s.charAt(i));
            } 
            // If space and a word is formed
            else if (word.length() > 0) {
                // Add word to list
                words.add(word.toString());
                // Reset word
                word.setLength(0);
            }
        }
        
        // Add the last word if present
        if (word.length() > 0) {
            words.add(word.toString());
        }
        
        // Reverse the list
        Collections.reverse(words);
        
        // Join with single space
        return String.join(" ", words);
    }
}
tc:0(3n) and sc:0(wordslen)

optimal approach:
mik approach: dekhh bhaii puri string ko char array me dalde and reverse krdee and then loop chlaaa i ko rkhde word end p and gaps htakee, and then reverse krdee againn pura word jb ajae and then ek space dalde
but isse behtr striver approach bhaii ki simple last se start kroww 2 ptr approach.....

end se dkhaa and jb space h too remove krte rho and then word ka start and end mark krdo and uski substring nikaalke daldo string ans mee and then ese hi -- krtee rhoww.....
soo this will be best naa space complexity...and tc:0(n) and sc:0(1) lgegaaaa best tarikaa


class Solution {
    public String reverseWords(String s) {
        int i=s.length()-1;
        StringBuilder sb=new StringBuilder();

        while(i>=0){
            while(i>=0 && s.charAt(i)==' '){
                i--;
            }
            int endIdx=i;
            while(i>=0 && s.charAt(i)!=' '){
                i--;
            }
            String newS= s.substring(i+1,endIdx+1);
            if(newS.length()>0 && sb.length()!=0) sb.append(" ");
            sb.append(newS);
            
            
        }

        return sb.toString();
    }
}
 */

/* largest odd number in a string: lc 1903

bhtt easy approach bhaii meree: last se check krtee jaoo and then keep on checking ki odd h ya even hojaegaa sort
class Solution {
    public String largestOddNumber(String num) {
        int n=num.length();

        for(int i=n-1;i>=0;i--){
            if((num.charAt(i)-'0')%2!=0){
                return num.substring(0,i+1);
            }
        }

        return "";
        
    }
}

if starting me zeroes h toh loop lgakee i ko aage aage krdo and then substring nikaalo simplee
tc:0(n) thats it
 */

/* longest common prefix lc 14

ye h meri approach
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String w1=strs[0];
        int n=w1.length();
        StringBuilder sb=new StringBuilder();

        for(int k=1;k<strs.length;k++){
            String w2=strs[k];
            int m=w2.length();

            if(n==0) return "";

            int i=0;
            int j=0;

            while(i<n && j<m){
                if(w1.charAt(i)!=w2.charAt(j)) break;
                sb.append(w1.charAt(i));
                i++;
                j++;
            }

            w1=sb.toString();
            sb.setLength(0);
            n=w1.length();
        }

        return w1;
    }
}

iski tc around 0(n*m) arri h right and sc0(m) where m=number of words 

now striver approach: seedha sort krlee array ko lexographically and then bhaii just compare first and last string orr kchhnii --> kyuki first and last hmesha choti orr bdi hongii so bss bhaii unme se min max check krlee and yee dkh paega letter wise konse h
dhyaan rkhio its not regular sort it is lexographical sort ;)

class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        int n=strs.length;
        String w1=strs[0];
        String w2=strs[n-1];

        int i=0;
        StringBuilder sb=new StringBuilder();

        while(i<w1.length() && i<w2.length()){
            if(w1.charAt(i)!=w2.charAt(i)) break;
            sb.append(w1.charAt(i));
            i++; 
        }

        return sb.toString();

    }
}

this is strivers approach around : 0(nlogn) + 0(m) and sc:0(ans)
 */

/* isomorphic string?? lc 205

class Solution {
    public boolean isIsomorphic(String s, String t) {
        int n=s.length();
        int m=t.length();

        if(n!=m) return false;

        HashMap<Character,Character> map=new HashMap<>();

        for(int i=0;i<n;i++){
            if(map.containsKey(s.charAt(i)) && map.get(s.charAt(i))!=t.charAt(i)) return false;
            map.put(s.charAt(i),t.charAt(i));
        }
        return true;
        
    }
}
i thought of this approach ki bhaii jse hi map me vo element h toh m yee check krlugaa same hi value dera h na if not toh falsee.....vrna true
but here it will fail for this badc and baba try it yourself it returns true but actual ans is false

so rather than this:
use array approach instead of mapping it stores kab last dkha gya tha elemetn

//Using unordered_map
//T.C : O(n)
//S.C : O(1) -> size of map will not exceed 256
public class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> mp1 = new HashMap<>();
        Map<Character, Character> mp2 = new HashMap<>();
        
        int m = s.length();
        
        for(int i = 0; i < m; i++) {
            
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            
            if((mp1.containsKey(ch1) && mp1.get(ch1) != ch2) || 
               (mp2.containsKey(ch2) && mp2.get(ch2) != ch1)) {
                return false;
            }
            
            mp1.put(ch1, ch2);
            mp2.put(ch2, ch1);
        }
        
        return true;
    }
}
either i can use thiss approach or can use array approach ki array me daldie ascii character
same tc and sc but more optimised

class Solution {
    public boolean isIsomorphic(String s, String t) {
        int arr1[]=new int[256];
        int arr2[]=new int[256];
        Arrays.fill(arr1,-1);
        Arrays.fill(arr2,-1);
        int n=s.length();

        for(int i=0;i<n;i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);

            if((arr1[ch1]!=-1 && arr1[ch1]!=ch2) || (arr2[ch2]!=-1 && arr2[ch2]!=ch1)) return false;

            arr1[ch1]=ch2;
            arr2[ch2]=ch1;
        }

        return true;
        
    }
}

arrays are much better than maps bcz array me direct lookup hota h tho map me b 0(1) me hojtaaa h but vhii bhaii kii isme phle hashing hoti h fir values store hori h and then find bucket and then collision handling means overall more overhead 
HashMap<char,char> isme char ki boxing hori h means more memoryy than arrays ...arrays contiguous hote h to aram se niklskta 
 */