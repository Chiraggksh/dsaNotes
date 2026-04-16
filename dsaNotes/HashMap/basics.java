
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

/*
 */