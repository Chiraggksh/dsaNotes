


/* lc 347 : bUCKET SORT:  top k frequent elements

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