
/* implement stack and queues using arrays:

very easy btt isme mjheee sb edge cases b dkhne pdege ki kitne elements leskta hu and kitne nii

class myStack {
    int arr[];
    int k;
    int size;

    public myStack(int n) {
        // Define Data Structures
        size=n;
        arr=new int[n];
        k=-1;
    }

    public boolean isEmpty() {
        // check if the stack is empty
        if(k==-1) return true;
        return false;
    }

    public boolean isFull() {
        // check if the stack is full
        if(k+1==size) return true;
        return false;
    }

    public void push(int x) {
        // Inserts x at the top of the stack
        if(isFull()) return;
        arr[++k]=x;
    }

    public void pop() {
        // Removes an element from the top of the stack
        if(isEmpty()) return;
        k--;
    }

    public int peek() {
        // Returns the top element of the stack
        if(k==-1) return -1;
        return arr[k];
    }
}
    
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

//QUEUE:
array me add same, just top and rear

class myQueue {
    int arr[];
    int capacity;
    int start;
    int end;

    // Constructor
    public myQueue(int n) {
        // Define Data Structures
        arr=new int[n];
        capacity=n;
        start=-1;
        end=-1;
    }

    public boolean isEmpty() {
        // Check if queue is empty
        if(start==-1 && end==-1 ) return true;
        return false;
    }

    public boolean isFull() {
        // Check if queue is full
        if(((end+1)%capacity)==start) return true;
        return false;
    }

    public void enqueue(int x) {
        // Enqueue
        if(isFull()) return;
        end=(end+1)%capacity;
        arr[end]=x;
        if(start==-1){
            start=0;
        }
    }

    public void dequeue() {
        // Dequeue
        if(isEmpty()) return;
        
        if(start==end){
            start=-1;
            end=-1;
            return;
        }
       
        start=(start+1)%capacity;
    }

    public int getFront() {
        // Get front element
        if(start==-1) return -1;
        return arr[start];
    }

    public int getRear() {
        // Get last element
        if(end==-1) return -1;
        return arr[end];
    }
}

ab basic glti meri ye thi: remove vali functionality ni aari thi smjh but then approach ai ki bhaii jse hi start==end h means ek hi element bcha and if pop ara h to dono ko -1 set krdoo...isse simple hojaegaa isEmpty function b 
 */


/* Implement stack using queues:

i was thinking reverse logic lgaauu but vmro u only need to do by queues onlyy nothing else: 

class MyStack {
    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1=new LinkedList<>();
        q2=new LinkedList<>();

        
    }
    
    public void push(int x) {
        if(!q1.isEmpty()){
            q1.add(x);        
        }else{
            q2.add(x);
        }
    }
    
    public int pop() {
        int top=-1;
        if(q1.isEmpty() && q2.isEmpty()){
            return -1;
        }
        if(!q1.isEmpty()){
            while(!q1.isEmpty()){
                top=q1.remove();
                if(q1.isEmpty()){
                    break;
                }
                q2.add(top);
            }
        }else{
            while(!q2.isEmpty()){
                top=q2.remove();
                if(q2.isEmpty()){
                    break;
                }
                q1.add(top);
            }
        
            
        
        }
        return top;
        

        
    }
    
    public int top() {
        int top=-1;
        if(q1.isEmpty() && q2.isEmpty()){
            return -1;
        }
        if(!q1.isEmpty()){
            while(!q1.isEmpty()){
                top=q1.remove();
                q2.add(top);
            }
        }else{
            while(!q2.isEmpty()){
                top=q2.remove();
                q1.add(top);
            }
            
        }
        return top;
        

        
    }
    
    public boolean empty() {
        return q1.isEmpty() && q2.isEmpty();
        
    }
}

so this will be our approach to make stack...just remove and add on other this was ourr stack using 2 queues

now follow up question: can it be done with just 1 queue?

bhaii bhaii bhaiii next level approach....abe 2nd queue ki zrurt kyuu h seedha first me hi rear side me add krdee naa more simpler approach...extra queue b ni lgegii and push mee hi reverse krde to maintain stack order
isse push lega 0(n) and baaki 0(1) se hojaegee...so jse hi push kree is tarah se krde ki recent element top p hoo baaki its so cakewalk my boi

class MyStack {

    Queue<Integer> q1;


    public MyStack() {
        q1=new LinkedList<>();
    }
    
    public void push(int x) {
        q1.add(x);
    
        for(int i=1;i<q1.size();i++){
            q1.add(q1.remove());
        }  
    }
    
    public int pop() {
        return q1.remove();     
    }
    
    public int top() {
        return q1.peek();       
    }
    
    
    public boolean empty() {

        return q1.size()==0;
        
    }
}

more simpler appraoch vaii
 */

/* QUEUE using Stack

simple same hi approach bhaii ab m 1 stack se to krr hi skta bcz stack khudme add ni krrskta rear me and fyda ni hence 2 stack lgege

class MyQueue {
    Stack<Integer> s1;
    Stack<Integer> s2;

    public MyQueue() {
        s1=new Stack<>();
        s2=new Stack<>();
        
    }

    public void reverse(Stack<Integer> s1, Stack<Integer>s2){
        if(!s1.isEmpty()){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
        }else{
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }
    }
    
    public void push(int x) {
        reverse(s1,s2);
        if(!s1.isEmpty()){
            s1.push(x);
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
        }else{
            s2.push(x);
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }

    }
    
    public int pop() {
        if(!s1.isEmpty()) return s1.pop();
        else if(!s2.isEmpty()) return s2.pop();
        return -1;
        
    }
    
    public int peek() {
        if(!s1.isEmpty()) return s1.peek();
        else if(!s2.isEmpty()) return s2.peek();
        return -1;

        
    }
    
    public boolean empty() {
        return s1.size()==0 && s2.size()==0;
        
    }
}
this was my approach
m dusri appraoch b use krskta tha where push me 0(1) and baaki 0(n) tc lera hoo aisa kchh
 */

/* next greater el 1 and 2 lc 496 and 503

jb bhi hm stack ya queue me order wise dalte h el toh we can say it is monotonic in nature

brute me tc: n^2 and sc 0(n) 

abee bhaii very puddu approach thi yee to....thoda sa sochta to hojata yee bta tjhe el ke right me dkhna h heina...right mee nearest vala dkhna h jo ki bda ho heina?
why not just piche se traverse krow and store in stack (lifo)? bhaii kitna ezzz hojaegaa....just stack me store krte chloww orr jo us el se chota h to pop krdoo (dont worry aage kbhi kaam ni aee yee) and jo bda h uska return krdoo thats it
so this is one such eg of monotonic stack--> kyuki isme el decreasing order me store kie jaree h toh jb tu apne right me dkhegaa to terko inc order me el dikhege where first inc one would be your anss itni ezz approach thi iski bhaii
0(2n) tc hogii and then 0(2n) for stack and array hogi sc

main approach to yee thi now jo hmara ques h 496 that is somewhat diff
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int arr2[]=new int[nums2.length];
        Stack<Integer> st=new Stack<>();

        for(int i=nums2.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }
            arr2[i]=st.isEmpty()? -1: st.peek();
            st.push(nums2[i]);
        }

        int arr1[]=new int[nums1.length];

        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    arr1[i]=arr2[j];
                }
            }
        }

        return arr1;
        
    }
}

bhaii yee theek h smjhaa mnee dkhaa but isse behtrrr cant we just use hashmap ya array to just solve that,...hashmap me nge store krlee yaa fir 

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[]=new int[10001];
        Stack<Integer> st=new Stack<>();

        for(int i=nums2.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }
            ans[nums2[i]]=st.isEmpty()? -1: st.peek();
            st.push(nums2[i]);
        }

        int arr1[]=new int[nums1.length];

        for(int i=0;i<nums1.length;i++){
            arr1[i]=ans[nums1[i]];
        }

        return arr1;
        
    }
}

now NGE 2: bhaii re yee mne khudki approach lgaii 

but first brute force appraoch yee hogi:

class Solution {

    // Function to find the next greater element for each element in the circular array
    public int[] nextGreaterElements(int[] arr) {
        int n = arr.length;

        // To store the next greater elements
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        // Traverse each element to find its next greater
        for (int i = 0; i < n; i++) {
            int currEle = arr[i];

            // Look ahead in circular manner
            for (int j = 1; j < n; j++) {
                int ind = (i + j) % n;

                if (arr[ind] > currEle) {
                    ans[i] = arr[ind];
                    break;
                }
            }
        }

        return ans;
    }
}

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        Stack<Integer> st=new Stack<>();
        int max=nums[0];
        int maxIdx=-1;

        for(int i=0;i<n;i++){
            if(nums[i]>=max){
                max=nums[i];
                maxIdx=i;
            }
        }

        for(int i=maxIdx;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()? -1:st.peek();
            st.push(nums[i]);
        }

        for(int i=n-1;i>maxIdx;i--){
            while(!st.isEmpty() && st.peek()<=nums[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()? -1:st.peek();
            st.push(nums[i]);

        }

        return ans;


        
    }
}

mstt bdhiaa hgyaaa iski same as niche vali tc and sc 

now striver's approach
jb bhi circular aae na bhaii jst think in doubling the input direction, by that way u can think in some good approach 


// Function to find the next greater element for each element in the array
    public int[] nextGreaterElements(int[] arr) {
        int n = arr.length;

        // To store the next greater elements
        int[] ans = new int[n];

        // Stack to help find next greater elements in reverse traversal
        Stack<Integer> st = new Stack<>();

        // Traverse the array twice in reverse to simulate circular array
        for (int i = 2 * n - 1; i >= 0; i--) {
            int ind = i % n;
            int currEle = arr[ind];

            // Pop all elements from stack that are less than or equal to current
            while (!st.isEmpty() && st.peek() <= currEle) {
                st.pop();
            }

            // Only fill result in the first pass (i < n)
            if (i < n) {
                if (st.isEmpty()) {
                    ans[ind] = -1;
                } else {
                    ans[ind] = st.peek();
                }
            }

            // Push current element to stack
            st.push(currEle);
        }

        return ans;
    }
bhai re ye b good approach 0(4n) and sc0(2n) 


 */

/* sort a stack:

stack me elements die hue h decreasing order me krdow such that top element hmara greatest el ho

class Solution {
    // Function to insert element in sorted order
    public void insert(Stack<Integer> stack, int temp) {
        if (stack.isEmpty() || stack.peek() <= temp) {
            stack.push(temp);
            return;
        }

        // Pop the top element and recursively insert
        int val = stack.pop();
        insert(stack, temp);

        // Push the popped element back
        stack.push(val);
    }

    // Function to sort the stack
    public void sortStack(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int temp = stack.pop();
            sortStack(stack);
            insert(stack, temp);
        }
    }

 */