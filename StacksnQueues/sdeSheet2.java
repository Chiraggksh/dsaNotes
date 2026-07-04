
/* next smaller element:

class Solution {

    // Function to find next smaller element using stack
    public int[] nextSmallerElement(int[] arr) {
        int n = arr.length;

        // Stack to keep potential next smaller elements
        Stack<Integer> st = new Stack<>();

        // Initialize result array with -1
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Pop elements from stack that are not smaller
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }

            // If stack not empty, top is the next smaller element
            if (!st.isEmpty()) {
                ans[i] = st.peek();
            }

            // Push current element to stack
            st.push(arr[i]);
        }

        // Return result
        return ans;
    }
}

nge ki hi trhhh h yee qosan

 */

/* largest rectangle in histogram

brute approach kya hogii bhaii hrr ek indx p jaa and keep on checking till the smallest number is encountered from both left and right and hrr idx ke el kaa max nikalta jaa
ab iss approach ko dkhte hi intuition dhyaan me agyi ki mkccc yee to previous smallest element and next smallest element dhundnaa chahraa h bss  

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int left[]=new int[n];
        int right[]=new int[n];
        Stack <Integer> s=new Stack<>();

        //nsl
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            left[i]=s.isEmpty()?-1:s.peek();

            s.push(i);
        }

        s.clear();

        //nsr
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            right[i]=s.isEmpty()?n:s.peek();

            s.push(i);
        }

        int maxarea=0;
        for(int i=0;i<n;i++){
            int height=heights[i];
            int width=right[i]-left[i]-1;
            int area=height*width;

            maxarea=Math.max(area,maxarea);

        }

        return maxarea;
    }
}

and this will be our codee good simple and intuitive approach
isme tc: 0(3n) and sc0(3n)

optimised approach 2: if asked can u do in single pass?
puraa data to chahiee hi naa bhaiii 

woww kya next level cheez seekhi h bhaiii...
bhaiii pse rkhnee lgee hum ek loop me pse bnaane lgee and then bnate rhege as loong as hum pop na krre ho if pop krre h means that el in stack is greater than the element at i indx heina...so hme nse and pse dono milgyee so bss lgado formula that is the intuition
bs ek edge case if iteration k bdd fir b el bche h means there are no nse at right hence n lenge uska 

tc 0(2n) and sc 0(n)

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        Stack<Integer> st=new Stack<>();
        int max=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                int el=heights[st.pop()];
                int nse=i;
                int pse=st.isEmpty()? -1: st.peek();
                max=Math.max(max, el*(nse-pse-1));
            }
            st.push(i);
        }

        while(!st.isEmpty()){
            int el=heights[st.pop()];
            int nse=n;
            int pse=st.isEmpty()?-1:st.peek();

            max=Math.max(max, el*(nse-pse-1));

        }

        return max;

    }
} this will be code 
 */
