
/* lc 1963: min swaps to make string balanced

bhaiii bdi achi approach h yeee simple si btt h paranthesis balanced dkhne h mtlb stacks hi lgegaa


class Solution {
    public int minSwaps(String s) {
      
        int open=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='['){
                open++;
            }else if(open>0){
                open--;
            }
        }

        return (open+1)/2;
    }
}

this is optimised

earlier i used using stacks:
class Solution {
    public int minSwaps(String s) {
        Stack<Character> st=new Stack<>();
        int open=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='['){
                st.push(ch);
                open++;
            }else if(!st.isEmpty() && ch==']' && st.peek()=='['){
                st.pop();
                open--;
            }else{
                st.push(ch);
            }
        }

        return (open+1)/2;
    }
}
 */

/* lc 1190: reverse substrings bw each pair of paranthesis

my naive approach told me thiss

class Solution {
    public String reverseParentheses(String s) {
        Stack<Character> st=new Stack<>();
        int n=s.length();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch==')'){
                StringBuilder sb=new StringBuilder();
                while(st.peek()!='('){
                     sb.append(st.pop());
                }
                st.pop();
                String c=sb.toString();
                for(int j=0;j<c.length();j++){
                    char ch1=c.charAt(j);
                    st.add(ch1);
                }
                continue;
            }
            st.add(ch);
        }

        char charArr[]=new char[st.size()];
        int i=st.size()-1;

        while(!st.isEmpty()){
            char ch=st.pop();
            charArr[i--]=ch;
        }

        return new String(charArr);
    }
}

now mik bhaii approach:

approach 1: brute: teri approach sahi thi bhaiii but usse bhi achi appraoch ekk orr h....simple sii baat h iterate krr apna 0 to n se and then jse hi opening bracket aee
usko rkhne k liee store krdee and check krlee result m kis element k bdd rkhnaa h reverse begin....so tuu apnaa normal esee side by sides result me dalta b jata h and jse hi aataa h ) to tu stack mee jaake dkhtaa h and nikaal deta h
ki nearest element konsaa h ( valaa and then u reverse so this will be logicc goood approachhhh


class Solution {

    public String reverseParentheses(String s) {
        Stack<Integer> openBracket = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                openBracket.push(result.length());
            } else if (ch == ')') {
                int start = openBracket.pop();
                reverse(result, start, result.length() - 1);
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    private void reverse(StringBuilder sb, int start, int end) {
        while (start < end) {
            char temp = sb.charAt(start);
            sb.setCharAt(start++, sb.charAt(end));
            sb.setCharAt(end--, temp);
        }
    }
}

optimised approach based on order: ki reverse utni brr krogee jitni brr order chlraa hogaaa and hencee it will result in ans
use right to left and left to right approach it would be easierrr.....

class Solution {
    public String reverseParentheses(String s) {
        int n=s.length();
        Stack<Integer> st=new Stack<>();
        int idx[]=new int[n];

        boolean l2r=true;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                st.add(i);
            }else if(ch==')'){
                int val=st.pop();
                idx[val]=i;
                idx[i]=val;
            }
        }

        int i=0;
        StringBuilder res=new StringBuilder();
        while(i<n){
            char ch=s.charAt(i);
            if(ch=='(' || ch==')'){
                i=idx[i];
                l2r=!l2r;
            }else{
                res.append(s.charAt(i));
            }
            
            i=(l2r)?i+1:i-1;
        }

        return res.toString();
    }
}

good approach bhaiijiii....tc kam hogyiiii

 */

/* lc 32: longest valid parentheses

bhaii simple si btt h jse hi paranthesis ki btt hogi hmaree logic mee stack kyu aata h kyuki hmee recent visited ko check krna hota h heinaaa
then we moved to one optimal approach ki stack ki b zrurt ni just opencount++ kro and close ate hi -- kroww jse hi -ve value hojati h simply return false
vrna apnaa validd h

soo hmnee yahi logic lgaayaa isme......hm stacks se bhi krrskte h but for now normal iterative way sochte h ki ekk iteration mee simply ksee krrskte h
left to right traverse kroo and open++ close++ 2 variables rkhloww......nowww jse hi close>open hojataa h tooo invalid hojaegiii so tu sari values 0,0 krteee rehhh

now here is this thing: (() yeee dkhee too open zyadaa h hece ans 2 hona chahiee but left to right traverse krega to count hi ni hoga.....hence u came up with approach ki right to left bhi krlee ek iteration and bss logic changee so that esee cases ko bhi checkkk krr paee tuu....

class Solution {
    public int longestValidParentheses(String s) {
        int n=s.length();
        int open=0;
        int close=0;
        int res=0;

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='('){
                open++;
            }else{ close++;}

            if(open==close){
                res=Math.max(res,open+close);
            }

            if(close>open){
                close=0;
                open=0;
            }
            
        }

        open=0;
        close=0;

        for(int i=n-1;i>=0;i--){
            char ch=s.charAt(i);
            if(ch=='('){
                open++;
            }else{ close++;}

            if(open==close){
                res=Math.max(res,open+close);
            }

            if(open>close){
                open=0;
                close=0;
            }
            

        }

        return res;
    }
}

this is code
 */