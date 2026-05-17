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

/* 
 */
