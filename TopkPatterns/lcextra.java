
/* TIME COMPLEXITY OF ALL PQ OPERATIONS:

add: logn
remove smallest: logn
view: 0(1)
remove specific: 0(n) as searching bhi krni hoti h
if contains: 0(n)
size: 0(1)
isEmpty: 0(1)
clear : 0(n)
 */

/* lc 703: kth largest element in a stream

bhaii hmne sbse phle pq dhyaan me aya tha but ni socha....so we thought of making a list and then usme iterate kia and last nikaala....fir observe kiaa ki val bdi hogi tbhi kaam aegaa
to list ki jagah ek lastUsed array bnaii and then usme changes kiee

class KthLargest {
    List<Integer> lastUsed=new ArrayList<>();
    int sz;
    int k;

    public KthLargest(int k, int[] nums) {
        sz=nums.length;
        this.k=k;
        
        Arrays.sort(nums);

        int i=sz-k;
        if(i<0){
            for(int j=0;j<nums.length;j++){
                lastUsed.add(nums[j]);
            }
        }else{
            while(i<sz){
            lastUsed.add(nums[i]);
            i++;
        }
        }
    }
    
    public int add(int val) {
        if(lastUsed.size()<k){
            lastUsed.add(val);
        }else{
            if(val>lastUsed.get(0)){
            lastUsed.set(0,val);
            }
        }
        Collections.sort(lastUsed);
        

        return lastUsed.get(0);
    
    }
}

something like this:
noww what will we do: priority queue ki approach bhi dkhte h ki kse kseee bnskta h yee (jb bhi ese questions ae think in terms of heap paiji)

ratne ke usme bola jata h if largest ho to min heap lo and smallest ho to max heap lo
ydd mtt kroww logic smjho

bhaiii bhaiii bhaii good approach yawrr...simple si baat h agar tjhse kth largest pucha h toh terko min elements htane pdegee and max rkhne pdege heina and min htane h to min uparr ana chahieee pq me so min heap
and kth smallest chahiee ek window me to mjhe jo jo max ata rhega usko htauga hence we do max heap
as simple as that
isme bhi eseee hi size k hi rkho, bdh jae to delete krdooo vrna ni and bss kaam hojaegaa paaji

class KthLargest {
    PriorityQueue<Integer> pq=new PriorityQueue<>();
    int k;

    public KthLargest(int k, int[] nums) {
        this.k=k;
        for(int i=0;i<nums.length;i++){
            pq.add(nums[i]);
        }
    }
    
    public int add(int val) {
      
            pq.add(val); //if you thinking ki val chotu hoga to discard krdege to think again....if window is smaller than k then we would still need smaller elements.....rather extra conditions lgao keep it as it is...just add into pq and then remove it
            
        
        while(pq.size()>k){
            pq.poll();
        }
        return pq.peek();
    }
}

 */

/* lc 347 : top k frequent elements

class Solution {
    class Pair{
        int freq;
        int num;
        public Pair(int freq, int num){
            this.freq=freq;
            this.num=num;
        }
    }
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map= new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
       PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)-> b.freq-a.freq);

       for(Integer a:map.keySet()){
        pq.add(new Pair(map.get(a),a));
       }

       int ans[]=new int[k];
       int idx=0;
       while(!pq.isEmpty()){
        ans[idx++]=pq.poll().num;
        if(idx==k) break;
       }
       return ans;

}}

bhaiii ye jo tunee approach use kri this was so naive appraoch ki freq bnake pq me daldi thekee....orr tu apnaa pq ki jagah vector me dalke sort bhi krr skta thaa ...
and then nikaal skta thaaa
but isse b behtrr approach in less than nlogn

you could have done with min heap

approach 1:

min heap leloo and jiski freq choti h usko htadoo simplee...size>k ni hona chahieee so overall 
map me freq and then min heap se work...log(k) me hi aegaa 
tc: nlogk
brute force me nlogn lgraa thaa paijiii

approach 2: dimaag yee lgaaya ki hme freq k basis p store krna pdra h hence sort bhi krna pdega isiliee to nlogn aaraa h naa...so better freq k terms me store krllloo apne array mee isse linearly solve hojaega thats itt

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int maxFreq=0;

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            maxFreq=Math.max(maxFreq,map.get(nums[i]));
        }

        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<=maxFreq;i++){
            list.add(new ArrayList<>());
        }
        for(Integer a:map.keySet()){
            int val=map.get(a);
            list.get(val).add(a);
        }

        int res[]=new int [k];
        int idx=0;
        for(int i=maxFreq;i>=0;i--){
            if(list.get(i).size()==0) continue;
            for(Integer a:list.get(i)){
                if(idx==k) break;
                res[idx++]=a;
             
            }
            if(idx==k) break;
        }
        return res;


    }
}


 */