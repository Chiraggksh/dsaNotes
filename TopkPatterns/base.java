
/* lecture 1

top k from sorted structures: array, list, 2d etc

 ek scenario deta hu bhaii suppose 2 array arr1=9,5,7 and arr2=8,1,6 i give u a task ki top k sum pair vale jo nikalskte h unka pair btaoooooo
 jse top 4 pair sum would be: 9,8...9,6...7,8....5,8 aisaa kchhh

 now normal approach kya hogi brute: generate all pair sum and then apna sort krr and then find the top k aisa kch heina...but my question iss isse to n^2 chli jaegii only bcz of generating all pair sum
 what if we sort the numbers? tb bhi koi dikkt ni kyukiii hme to bss pairs chahieee sorted se ye hoga sum bhi ek particular order follow krega

 is ordering se bcch skte h humm and notice kregaa ki sort krke sum lega to sum bhi sorted fashion me aega...
 9,8..9,6...9,1 --> 17,15,10
 and similar 15,13,8 and third 13,11,6 and then you can apply your logic

 if min sum chahiee hota to ascending order me krdetaa paaji thats itt

 toh basically ye pattern tb useful h jb tjhse top k, smallest k, largest k poocha hoo to heap hmesha mn me ana chahiee 

 how heap helps? tjhe isme sare pairs ni nikaalne
 
 eg: 1,7,11
     2,4,6 

     ab dkh normally kya krtaa hu yee krta naa sbhi pairs nikaalta fir sort krta and then sum nikaalta...hmne best dkhaa
     top k chahie to sort krliaa (min 3 sum chahiee question me dia h)
     so first we know min sum dono array ke min se milega so priority queue me dalde min heap : 3,0,0 (sum,idx,idx)
     now niklega and result me store (1,2) and teraa ab dilemnaa ye h ki min sum orr konsa hoskta h yaa to i+1,j orrr i,j+1 hoskta h heinaa
     to ek kaam kroww dono ko krloo and min heap me daldoo....and jse jse minheap se nikalta rhegaa vse vse result me store krtee jaoo and dheere dheere apka kaam bntaa jaegaa bhaiiji

sorted kch bhi hoskta h ki linked list, stream, array, 2d yaa kch bhii and then mergee yaa kch krna ho
manlo array me possible subarray me jo max number h vo nikaalo and top ke 3 hence sare possibility se better kse krowww


problem pattern:
-> top k, best k, kth smallest, kth largest
-> merge k sorted list/ arrays
-> sorted rows in 2d matrix find top k
-> sorted columns in 2d matrix find top k
-> pair sums find top k
-> sub array sums find top k 

aisa kchhh
check: avoiding all possibility, can heap help, you only care about next best thats it not all
  
 */

/* lc 373: find k pairs with smallest sums

brute approach:
generate krow all and then store and then sort and then find top k smallest etcc


optimal appraoch:
my approach haa good observation actually i was doing this 

class Solution {
    class Triplet{
        int sum;
        int a;
        int b;

        public Triplet(int sum, int a, int b){
            this.sum=sum;
            this.a=a;
            this.b=b;
        }
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums1.length;
        int m=nums2.length;
        PriorityQueue<Triplet> pq=new PriorityQueue<>((a,b)-> a.sum-b.sum); //iski jagah we can use (a,b)-> Integer.compare(a.sum-b.sum) or Comparator.comparingInt(x->x.sum) aisaa kchhh
        pq.add(new Triplet(nums1[0]+nums2[0], 0,0));

        while(!pq.isEmpty()){
            Triplet t=pq.poll();
            int sum=t.sum;
            int a=t.a;
            int b=t.b;

            if(a<n-1){
                int sum1=nums1[a+1]+nums2[b];
                pq.add(new Triplet(sum1,a+1,b));
            }
            if(b<m-1){
                int sum2=nums1[a]+nums2[b+1];
                pq.add(new Triplet(sum2,a,b+1));
            }
            List<Integer> temp=new ArrayList<>();
            temp.add(nums1[a]);
            temp.add(nums2[b]);
            ans.add(temp);
            if(ans.size()==k) break;

        }
        return ans;

    }
}

but isme brr brr same cheezeee jari thi eg 
You start with

(0,0)

From (0,0) you insert

(1,0)
(0,1)

Now suppose (0,1) is popped.

It inserts

(1,1)

Later (1,0) is popped.

It also inserts

(1,1)

So (1,1) is inserted twice.

ab iska solution ye hoskta h ki either i use visited array: to check (but isme memory limit aari h yaa fir single pass kaa dhyan rkhu, 0,0..1,0 pure array1 daldo and array 2 j+1 add krte rhoww aisa kch?)

1) visited array ki dikkt thi naa: n*m hora tha to memory limit ara tha abe bhaii set me krlee store thats itt... no? set me pair to store ni krrskta as vo alg object smjhegaa so do one thing: code bnale khudsee
i first used 10 but vo work ni kiaa but m work krgya whyy?

are bhaii simple si baat tu a*10+b krra h for getting unique values heinaa but b tb tk unique dega jb tk tera b less than 10 h again jse hi 10 se bda hua to sari calculation bigad jayegiiii heinaa and then againn sbb vahi same values aegii
hme aisa chahieee ki b see bdaa ho taki sari values alg aee....b se bdaa apna m rhaa usse bda to b hogaaa ni heinaa so bss sortedd yahi tha hmaraa kaam janaab 

2) add all nums1 elements and just do i,j+1 to avoid duplicates this is another appraoch


class Solution {
    class Triplet{
        int sum;
        int a;
        int b;

        public Triplet(int sum, int a, int b){
            this.sum=sum;
            this.a=a;
            this.b=b;
        }
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums1.length;
        int m=nums2.length;
        Set<Integer> set=new HashSet<>();
        PriorityQueue<Triplet> pq=new PriorityQueue<>((a,b)-> a.sum-b.sum);
        pq.add(new Triplet(nums1[0]+nums2[0], 0,0));
        set.add(0*m+0);

        while(!pq.isEmpty()){
            Triplet t=pq.poll();
            int sum=t.sum;
            int a=t.a;
            int b=t.b;

            if(a<n-1 && !set.contains((a+1)*m+b)){
                int sum1=nums1[a+1]+nums2[b];
                pq.add(new Triplet(sum1,a+1,b));
                set.add((a+1)*m+b);
            }
            if(b<m-1 && !set.contains((a*m)+(b+1))){
                int sum2=nums1[a]+nums2[b+1];
                pq.add(new Triplet(sum2,a,b+1));
                set.add((a*m)+(b+1));
            }
            List<Integer> temp=new ArrayList<>();
            temp.add(nums1[a]);
            temp.add(nums2[b]);
            ans.add(temp);
            if(ans.size()==k) break;

        }
        return ans;

    }
}
 */

/* merge k sorted lists 

jo bhi merge ki knowledge thi naa bhaii meri mne vahi lgaadii and ye code likha

class Solution {
    public List<ListNode> merge(ListNode a, List<ListNode> list){
        List<ListNode> ans=new ArrayList<>();
        int j=0;
        ListNode temp=a;
        int m=list.size();

        while(j<m && temp!=null){
            if(list.get(j).val<=temp.val){
                ans.add(list.get(j));
                j++;
            }else{
                ans.add(temp);
                temp=temp.next;
            }
        } 

        while(j<m){
            ans.add(list.get(j));
            j++;
        }
        while(temp!=null){
            ans.add(temp);
            temp=temp.next;
        }

        return ans;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        List<ListNode>ans=new ArrayList<>();
    
        for(int i=0;i<lists.length;i++){
            ans=merge(lists[i],ans);
        }

        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;

        for(ListNode a:ans){
            temp.next=a;
            temp=temp.next;
        }
        return dummy.next;

    }
}

tc for this: n1+n2 hoga first me and then n1+n2+n3 and n1+n2+n3+n4 etc etc.....asssume all to n...2n,3n,4n..kn...n*(k*k+1/2) aisaa kchh so n^3 tcc
and it got accepted huihuihui and then bhaii again we did with ourr priority queue approach and it got solved as well and divide conquer as well


class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->a.val-b.val);
        for(ListNode a:lists){
            if(a!=null) pq.add(a);
        }
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;

        while(!pq.isEmpty()){
            ListNode a=pq.poll();
            temp.next=a;
            temp=temp.next;
            if(a.next!=null) pq.add(a.next);
        }

        return dummy.next;
    }
}

sc:0(k) wont exceed this and tc:0(n*logk)

divide and conquer: self try: n*logk*k aisa kch hoga tc uska
try it yourself: same hi h bhaii basically aapne merge to kia hi kiaa...bddmee mergesort bhi lgadia as simple as that

class Solution {

    public ListNode mergeTwoSortedLists(ListNode l1, ListNode l2) {

        if(l1 == null)
            return l2;

        if(l2 == null)
            return l1;

        if(l1.val <= l2.val) {
            l1.next = mergeTwoSortedLists(l1.next, l2);
            return l1;
        } else {
            l2.next = mergeTwoSortedLists(l1, l2.next);
            return l2;
        }
    }

    public ListNode partitionAndMerge(int start, int end, ListNode[] lists) {

        if(start == end)
            return lists[start];

        if(start > end)
            return null;

        int mid = start + (end-start)/2;

        ListNode l1 = partitionAndMerge(start, mid, lists);
        ListNode l2 = partitionAndMerge(mid+1, end, lists);

        return mergeTwoSortedLists(l1, l2);
    }

    public ListNode mergeKLists(ListNode[] lists) {

        int n = lists.length;

        if(n == 0)
            return null;

        return partitionAndMerge(0, n-1, lists);
    }
}

this will be its code with tc: logk for mergesort * n*k for merging overall total 

 */

/* max total subarray value 2: lc 3691
 */