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


 */
