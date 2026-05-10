package dsaNotes.DP;

/* lc: 2770

bhai simple mne recursion dkhi ki yaha to options explore krne h hence recursion lgegii

f(arr,idx){
if(i==n-1) return 0;
vrna for(i=idx+1 to n){
   if(condition)...steps=f(arr,i) -> max me steps ki max value stored
}

return max;
}

as ek hi state change hori h toh we will take 1d array

class Solution {
    int n;

    public int solve(int arr[],int idx, int target,int dp[]){
      if(idx==n-1){
        return dp[idx]=0;
      }

      if(dp[idx]!=Integer.MIN_VALUE){
        return dp[idx];
      }
      int max=Integer.MIN_VALUE;

      for(int i=idx+1;i<arr.length;i++){
        if(Math.abs(arr[idx]-arr[i])<=target){
            int a=1+solve(arr,i,target,dp);
            max=Math.max(max,a);
        }
      }

      return dp[idx]=max;
    }

    public int maximumJumps(int[] nums, int target) {
        n=nums.length;
        int dp[]=new int[n+1];

        Arrays.fill(dp,Integer.MIN_VALUE); //-1 ni krrskte as it is valid ans possibility

        int result=solve(nums,0,target,dp);

        return result<0? -1: result;
    }
}
 */
