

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


 */