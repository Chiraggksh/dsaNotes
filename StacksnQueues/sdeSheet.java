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