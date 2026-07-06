

/* lru cache lc 146

bhaii simple si baat h .... mjhe cache implement krna h brute approach kya hogi if i just forget about 0(1) tc so simpleee add krte jao and get mee dkho ki h yaa ni...if h to remove krke last me add krdo so that least recently used ki vjhse priority bdhjae and less used delete hojae and put mee update krow iterate krkw or size validation orr normal add krdww

brute approach code:

class LRUCache {

    int n;
    // int sz; wont be needing it as can be done by list.size()
    List<int[]> list;

    public LRUCache(int capacity) {
        n=capacity;
        list=new ArrayList<>();    
    }
    
    public int get(int key) {
        for(int i=0;i<list.size();i++){
            if(list.get(i)[0]==key){
                int val=list.get(i)[1];
                int temp[]=list.get(i);
                list.remove(i);
                list.add(temp);

                return val;
            }
        }
        return -1;
        
    }
    
    public void put(int key, int value) {
        for(int i=0;i<list.size();i++){
            if(list.get(i)[0]==key){
                list.remove(i);
                list.add(new int[]{key,value});
                return;
            }
        }
        if(list.size()==n){
            list.remove(0);
            list.add(new int[]{key,value});
        }else{
            list.add(new int[]{key,value});

        }
    }
}

so thiss was our brute approach summary: kch ni kiaa h jo approach tere dimaag me aai h naa bss vahi implement kiaa h bss queue ki jagah normal list leli hmne usse indexing easy horiii thi bs thats it 

optimall approach?:
bhaii saaf seedhi btt m btata hu dekhhh jse m dkh para hu meraa na deletion around 0(n^2) timee lera h ek delete hua to baakiyo ko shift krne me utna time lgjaegaa heina....orr we can do one thing ki deletion krni hi h naa
toh 0(1) me kse krugz bhaii think in terms on linked list ki aisa way ki m udhr tk phoch jau or bss link change krkeee krdu hence i would need doubly linked list and apnaa map b chahie hoga us list p phochne ke liee


class LRUCache {

    class Pair{
        int key;
        int val;

        public Pair(int key, int val){
            this.key=key;
            this.val=val;
        }
    }

    class Node{
        Pair p;
        Node prev;
        Node next;

        public Node(Pair p){
            this.p=p;
            this.prev=null;
            this.next=null;
        }
    }

    int n;
    int sz;
    HashMap<Integer, Node> map;
    Node head;
    Node tail;


    public LRUCache(int capacity) {
        n=capacity;
        map=new HashMap<>();
        head=null;
        tail=null;
    }

    public Pair deleteNode(Node a){
        Node prev=a.prev;
        Node next=a.next;

        if(prev==null && next==null){
            head=null;
            tail=null;
        }
        else if(prev==null){
            head=head.next;
            head.prev=null;   
        }else if(next==null){
            tail=tail.prev;
            tail.next=null;
        }else{
            prev.next=a.next;
            next.prev=a.prev;
        }
        sz--;

        return a.p;
    }

    public Node addNode(Pair p){
        Node n=new Node(p);
        if(head==null && tail==null){
            head=tail=n;
        }else{
            n.prev=tail;
            tail.next=n;
            tail=tail.next;
        }
        sz++;
        return n;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;

        Node a=map.get(key);
        Pair p=deleteNode(a);
        Node n=addNode(p);
        map.put(key,n);

        return p.val;
    }
    
    public void put(int key, int value) {
        Pair p=new Pair(key,value);
        if(map.containsKey(key)){
            Node a=map.get(key);
            a.p.val=value;
            Pair pq=deleteNode(a);
            Node n=addNode(pq);
            map.put(key,n);

            return;
        }
        else if (sz==n){
            Pair pq=deleteNode(head);
            map.remove(pq.key);
            Node n=addNode(p);
            map.put(key,n);
        }else{
            Node n=addNode(p);
            map.put(key,n);
        }
    }
}

mik bhiayaa approach

add front krdooo and normal dll class use krlo standard library
LinkedList<Integer> list=new Linkedlist<>();

list.addFirst() --> for front
list.add --> to add at end
list.addLast
list.removeFirst
list.removeLast
list.getFirst
list.getLast

but khudsee hi krna and the only change iss ki usne start me add kiaa or apne end mee bssss nothing else baaki sb same h
 */

/* now lets talk about lfu cache

counter chahiee to kyu na counterr hashmap me store krloww and apna linked list doublyy value hongii and ordered rkhlo taki start se hi lelooo and apnaa ek or map jo ki key and adress node dkhrha hoo
bhaiiii good smjh agya tha bss implementation mee time lggyaaa

here is the code full
basically node liaa jisme sare key value and ctr stored h and next prev vgra null sb h
list class bnai jisme head and tail dummy node bnae h and size and head or tail adjacent bnadie constructor me

function bnae 2--> addFront jisme head and head.next k beech me daldiaa and delete (node) jisme prev and next node krkee krdia hmne  

lfu cache me 2 hashmaps, size, n, and minFreq
constructor me sb 0, capacity set and hashmap set

get me same if not then -1, else keymap se get node-> return val-> updateFreq func

updateFreqfunc (node):: keymap se remove, freqlist se remove node, if node.cnt==minFreq && size of list=0 to hmari min freq++....
then freqlist me contains krti h cnt+1 to vo list bnjaegi else new List()...node cnt +1 kia and then new list me add kia, freq map me add kia, keymap me add kia

ab btt ati h put funct: key,value
if map me h : node
if capacity is 0 to return
else node me exist to node.value=value and apna updatefreq list krdow node ki
else if size equal

list se nikaali minFreq and then keymap se remove ki last el and freqmap and curr size --

then currsize++
minFreq=1
then again list dkho h yaa ni and front me add and key node and freq node ko update

class LFUCache {

    class Node{
        int key;
        int val;
        int ctr;
        Node next;
        Node prev;
        public Node(int key, int val, int ctr){
            this.key=key;
            this.val=val;
            this.ctr=ctr;
        }
    }

    class List{
        Node head;
        Node tail;
        int size;

        public List(){
            head=new Node(0,0,0);
            tail=new Node(0,0,0);
            head.next=tail;
            tail.prev=head;
            size=0;
        }

        public void addFront(Node n){
            Node temp=head.next;
            temp.prev=n;
            n.next=temp;
            head.next=n;
            n.prev=head;
            size++;

        }

        public void deleteNode(Node n){
            Node prevNode=n.prev;
            Node nextNode=n.next;
            prevNode.next=nextNode;
            nextNode.prev=prevNode;
            size--;
        }
    }

    int n;
    int sz;
    int minFreq;
    HashMap<Integer,Node> keyMap;
    HashMap<Integer,List> ctrMap;

    public LFUCache(int capacity) {
        n=capacity;
        minFreq=0;
        sz=0;
        keyMap=new HashMap<>();
        ctrMap=new HashMap<>();
    }

    public void update(Node n){
        keyMap.remove(n.key);
        ctrMap.get(n.ctr).deleteNode(n);
        if(minFreq==n.ctr && ctrMap.get(minFreq).size==0){
            minFreq++;
        }
        n.ctr=n.ctr+1;
        List newList=new List();
        if(ctrMap.containsKey(n.ctr)){
            newList=ctrMap.get(n.ctr);
        }
        newList.addFront(n);
        keyMap.put(n.key,n);
        ctrMap.put(n.ctr,newList);
    }

    public int get(int key) {
        if(!keyMap.containsKey(key)) return -1;
        Node temp=keyMap.get(key);
        int val=temp.val;
        update(temp);

        return val;
        
    }
    
    public void put(int key, int value) {
        if(n==0) return;
        if(keyMap.containsKey(key)){
            Node temp=keyMap.get(key);
            temp.val=value;
            update(temp);
        }else{
            if(sz==n){
                List list=ctrMap.get(minFreq);
                keyMap.remove(list.tail.prev.key);
                list.deleteNode(list.tail.prev);
                if(ctrMap.get(minFreq).size==0){
                    ctrMap.remove(minFreq);
                }
                
                sz--;
            }
            sz++;
            minFreq=1;
            List newList=new List();
            if(ctrMap.containsKey(minFreq)){
                newList=ctrMap.get(minFreq);
            }
            Node newNode=new Node(key,value,1);
            newList.addFront(newNode);
            ctrMap.put(minFreq,newList);
            keyMap.put(newNode.key,newNode);

        }
        
    }
}
 
 */

/* design minStack

bhaiii sb changa tha main btt ye thi ki minElement ko ksee stored rkhoge orr agar delete hgya to ksee aage kaam me laoge

first approach would be ki jb jb push krre ho uss time p jo min el tha vo b daldo pair me that would be easeier and stack ko implement krdoww via linked list
now this will take all tc in 0(1) and sc would be in 0(2n)

code: now its in your decision ki arraylist rkhni h yaa linked list rkhni h main thing is min el store krna tha vo hmne at that point of time pair me store krliaa mst
class MinStack {
    List<int []> list;

    public MinStack() {
        list=new ArrayList<>();
    }
    
    public void push(int value) {
        if(list.size()==0) list.add(new int[]{value,value});
        else{
            int temp[]=list.get(list.size()-1);
            int el=temp[1];
            if(value<el){
                list.add(new int[]{value,value});
            }else{
                list.add(new int[]{value,el});
            }
        }
        
    }
    
    public void pop() {
        list.remove(list.size()-1);

    }
    
    public int top() {
        int temp[]=list.get(list.size()-1);
        return temp[0];
        
    }
    
    public int getMin() {
        int temp[]=list.get(list.size()-1);
        return temp[1];
        
    }
}


how to optimise space complexity? KI 0(N) ME AJAEEE
bhaii approach yee btaii bhaii nee ki jse normal push, pop, top krra thaa vse krr and min el bnaa the moment minel update hora hoga to vo el push mtt krr balki 2*currentMin-previousminEl dalde stack mee and minel krde 10
ab kbhi getMin agya to 10 and peek agya to b min value if it is modified and pop hua to previous min bhi nikal aegaa by 2*value-currentMin bss simpleeee

how?:
10<12 so 10 is smaller min

val-min(previous)<0
means val+val-min<val
newVal<val hmeshaaa bss yehi check krna h and isi ke basis p decision hoga...as simple as thattt

so code:
class MinStack {
    List<Long> list;
    long minEl;

    public MinStack() {
        list=new ArrayList<>();    
    }
    
    public void push(int value) {
        if(list.size()==0){
            list.add(1L* value);
            minEl=1L*value;
            return;
        }
        if(value>=minEl){
            list.add((long) value);
        }else{
            list.add(2L*value-minEl);
            minEl=1L*value;
        }
        
    }
    
    public void pop() {
        long el=list.get(list.size()-1);
        if(el<minEl){
            minEl=2*minEl-el;
        }
        list.remove(list.size()-1);   
    }
    
    public int top() {
        long el=list.get(list.size()-1);
        if(el<minEl){
            return (int)minEl;
        }else{
            return (int)el;
        } 
    }
    
    public int getMin() {
        return (int)minEl;
        
    }
}

one more option i can do just minval ka ek stack or bnalu and add krtaa rhu good approach
 */

/* stock span problem lc 901 

brute force hogi ki array me back traverse kroww and 0(n) hojaegaa tc
class StockSpanner {
    List<Integer> list;

    public StockSpanner() {
        list=new ArrayList<>();
    }
    
    public int next(int price) {
        list.add(price);
        int i=list.size()-1;
        int count=0;
        while(i>=0 && list.get(i)<=price){
            i--;
            count++;
        }

        return count;
        
    }
}
every next function is 0(n^2) as every next is counting for number of days

better approach use monotonic stack 
class StockSpanner {
    class Pair{
        int el;
        int idx;

        public Pair(int el,int idx){
            this.el=el;
            this.idx=idx;
        }
    }
    Stack<Pair> st;
    int idxCtr;

    public StockSpanner() {
        st=new Stack<>();
        idxCtr=0;
    }
    
    public int next(int price) {
     
        while(!st.isEmpty() && st.peek().el<=price){
            st.pop();
        }
        int val;
        if(st.isEmpty()){
            val=idxCtr+1;
        }else{
            val=idxCtr-st.peek().idx;
        }
        
        st.push(new Pair(price,idxCtr++));
        return val;
   
    }
}

tc: 0(2n) ek hi brr push horaa and ek hi baar pop horaa bhaijiii

 */