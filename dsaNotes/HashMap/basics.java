
/* hashset

bhai best cheez h yee isme insert, remove, search sbb 0(1) me hojata h unlike linked list and arrays
isko hum unordered kehte h --> 
ordered vaalo ko kehtee h treeset and uspee kaam krtee h humm but iski tc: add, search and remove ki 0(logn) hotii h
treeset is made from bst -- binary search tree tbhi balance rehta h
 */

/* distinct numbers in array:

set me add krdo and set.size()
orrr array lelo 2001 as constraint -1000 to 1000 and loop and then check if false then true and count++ and then if true h means phle se tha so count ni krege thats it

 */

/* 2 sum:
bhaii yee tohh tuu brute se bhi krr skta h, apnaa 2 ptr se bhi krr skta h, ya fir better approach 
agar indexes ni pucha tbb tohh tuu hashset lgalee and if yee poocha h ki number na btao rather indexes btao tb toh bhaii har har gange --> apna hashmap se use krlio
 */

/* pairs with difference k
https://www.geeksforgeeks.org/problems/pairs-with-difference-k1713/1

// User function Template for Java
class Solution {
    int countPairs(int[] arr, int k) {
        // code here
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int count=0;
        
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i]+k)){
                count+=map.get(arr[i]+k);
            }
            if(map.containsKey(arr[i]-k)){
                count+=map.get(arr[i]-k);
            }
            
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        return count;
    }
}


 */

/* missing element in range:
bhaii terkoo range di hui h and array and your work is to ki low to high me konse element h jo ni h uss array mee
so yaa toh set se krloww: ki set me daldo elements and then min to max ka loop and check if exists -- sort krne ki zrurt ni as already sorted itt iss
iski tc: 0(n + high-low +1)

class Solution {
    public ArrayList<Integer> missingRange(int[] arr, int low, int high) {
        // code here
        HashSet<Integer> set=new HashSet<>();
        int n=arr.length;
        
        for(int i=0;i<n;i++){
            if(arr[i]>=low && arr[i]<=high){
                set.add(arr[i]);
            }
        }
        
        ArrayList<Integer> ans=new ArrayList<>();
        
        for(int i=low;i<=high;i++){
            if(!set.contains(i)){
                ans.add(i);
                
            }
        }
        
        return ans;
    }
} yee hmara codeee

ya fir low se high tkk kaa array bnaloo --> same approach bhaii rather than having it saved in set : have array of low-high+1 and then tuu bss sbhi p traverse krr and apna add krde element if in range
arr[el-low] aisa kch krkee 
nd then low to high ka loop and then u can just check if !=1 h tohh bhaii htjaegaaaa
 */