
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