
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