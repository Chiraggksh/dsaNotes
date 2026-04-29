package dsaNotes.RecursionBacktracking;
import java.util.*;

//Leetcode 3577 -> 
/*
You are given an array complexity of length n.

There are n locked computers in a room with labels from 0 to n - 1, each with its own unique password. The password of the computer i has a complexity complexity[i].

The password for the computer labeled 0 is already decrypted and serves as the root. All other computers must be unlocked using it or another previously unlocked computer, following this information:

You can decrypt the password for the computer i using the password for computer j, where j is any integer less than i with a lower complexity. (i.e. j < i and complexity[j] < complexity[i])
To decrypt the password for computer i, you must have already unlocked a computer j such that j < i and complexity[j] < complexity[i].
Find the number of permutations of [0, 1, 2, ..., (n - 1)] that represent a valid order in which the computers can be unlocked, starting from computer 0 as the only initially unlocked one.

Since the answer may be large, return it modulo 109 + 7.

Note that the password for the computer with label 0 is decrypted, and not the computer with the first position in the permutation.


SOLUTION: saaf seedhi btt pencho iska mtlb arr[0] se koi bhi chota ya uske braabr element ni hona chahie heina? agarr bda hoga toh aram se arr[0] se unlock hojaega and any permutation can be done 
           so very ezzz concept 
 */

class Complexity {
    public int countPermutations(int[] complexity) {
        long result =1;
        long mod=1_000_000_007L;
        int n=complexity.length;
        for(int i=1;i<n;i++){
            if(complexity[i]<=complexity[0]){
                return 0;
            }
            result=(result*i)%mod;
        }

        return (int) result;
        
    }
}


//All concepts related to permutation: 

/*
See i was given an array =[1,2,3] mera main kaam bss ye tha ki normally iske jitne bhi permutations hoskte h i given them to you so how can i
[1,2,3][1,3,2][2,1,3][2,3,1][3,1,2][3,2,1] -> n! cases bnege

we can generate a recursion tree for this as well ki pehle ek element lo then aage function call kro -> 
First approach is ki ek boolean array bnalo jo ki visited ko naape rkhega and check krega so best we will do is agar element visited ni h toh hm visit krege and list me add krege
and then again function call krege thats itt-> and then vahi normal base case and backtrack ka logic ki list se remove and visited unmarked kyuki aage ke cases bhi check krne hmkoo

isse iski tc: 0(n!*n) and sc:0(n)
 */

class Permutation1 {

    public void helper(List<List<Integer>> ans, boolean used[],List<Integer> temp,int nums[]){

        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp)); //new arraylist islie as temp is just a reference
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(!used[i]){
                used[i]=true;
                temp.add(nums[i]);

                helper(ans,used,temp,nums);

                temp.remove(temp.size()-1); //backtracking logic ye vala h
                used[i]=false;
            }
        }


    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        boolean used[]=new boolean[nums.length];
        helper(ans,used,new ArrayList<>(),nums);
        return ans;
        
    }
}

//alternate approach
/*
Alternate approach for this can be ki extra space na lge so we can use the concept of swapping elements and jse jse element swap hote rhe hmara idx++ hote rhe (see register for more clarity)

 */

class Permutations2 {

    public void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public void helper(List<List<Integer>> ans, int idx ,int nums[]){

        if(idx==nums.length){
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                temp.add(nums[i]);
            }
            ans.add(temp);
            return;
            
        }

       for(int i=idx;i<nums.length;i++){
        swap(nums,i,idx);
        helper(ans,idx+1,nums);
        swap(nums,i,idx);
       }


    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        helper(ans,0,nums);
        return ans;
        
    }
}

/* finding subsets of array and listing all:
leetcode 78: 

ye toh tha mera previous code:
class Solution {

    public static void func(List<Integer>curr,int nums[],List<List<Integer>> result, int i){
            if(i==nums.length){
                result.add(new ArrayList<>(curr));
                return;
            }
            func(curr,nums,result,i+1);
            curr.add(nums[i]);
            func(curr,nums,result,i+1);
            curr.remove(curr.size()-1);
            }


  
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        func(curr,nums,result,0);
        return result;
        
    }
}
 */
