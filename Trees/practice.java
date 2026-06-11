package dsaNotes.Trees;
import java.util.*;
public class practice {
     int val;
     practice left;
     practice right;
     practice() {}
      practice(int val) { this.val = val; }
      practice(int val, practice left, practice right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }


  //POTD: smallest subtree with all the deepest nodes
/*
isme bhaii aisa kchni sirf LCA hi lgega just u have to have knowledge of how u are storing depths bss baaki same hi h
 */

//2 pass approach:
class LCAwithDepth {
    HashMap<Integer, Integer> map=new HashMap<>();
    int max=0;
     
    public practice lca(practice root){
        if(root==null || map.get(root.val)==max){
            return root;
        }

        practice left=lca(root.left);
        practice right=lca(root.right);

        if(left!=null && right!=null){return root;}

        return left==null?right:left;
    }

    public void depth(practice root,int depth){
        if(root==null){return;}

        map.put(root.val,depth);
        max=Math.max(max,depth);

        depth(root.left,depth+1);
        depth(root.right,depth+1);

    }
    public practice subtreeWithAllDeepest(practice root) {
        depth(root,0);
        return lca(root);
        
    }
}

//this one is 0(2n) this is 2 passs approach

//1 pass approach?

/* lc 3558 : no of ways to assign edge weights 1

bhai simple si baat edges btane the so i used my previous learnings and mne ye function daldiaa

class Solution {
    public int assignEdgeWeights(int[][] edges) {
        int n=edges.length;
        int arr[]=new int[n+2];
        Arrays.sort(edges,(a,b)->a[0]-b[0]); //coz first value may or maynot be computed hence phle hi sort krlow so that aage no issues
        int modulo=(int)1e9+7;
        int maxLen=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            arr[edges[i][1]]=arr[edges[i][0]]+1;
            maxLen=Math.max(maxLen,arr[edges[i][1]]);
        }

        return (int) (Math.pow(2,maxLen-1))%modulo;
        
    }
}

but isme Math.pow overflow krra h so we came up with binary exponentiation concept ki brr brr base ko n times multiply krne ki jaghh 
-> hr step pee to mod se mod krdoww so that no overflow 
-> binary representation kii hrr step prr any exponent can be represented as power of 2 for eg 13 ki binary form hogi 1101: means 8+4+1: 13 hojaegiii so bss each step p base*base hojaegaa compute 
and you can do $base^{13} = base^8 \times base^4 \times base^1$

bhaii vse dkhi jaeee toh good approach h ab smjh aari h bss pattern ydd rkh whenever power is bht bdi just break it into powers of 2 by binary
jse 2^5 simple ex we do 5=101.....
public int power(int base, int pow, int modulo){
        long ans=1;
        while(pow>0){
            if((pow&1)==1){
                ans=ans*base%modulo;
            }
            base=(int)((long)(base*base)%modulo);
            pow>>=1;

        }
        return (int) ans;
    }
        so ye function hoga but didnt work

now code story with mik approach:

tjhe depth of binary tree nikalna aata h right?
class Solution {
    public int maxDepth(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int leftDepth = 0;
        int rightDepth = 0;

        if (root.left != null) {
            leftDepth = maxDepth(root.left);
        }

        if (root.right != null) {
            rightDepth = maxDepth(root.right);
        }

        return 1 + Math.max(leftDepth, rightDepth);
    }
} this will be our code then 

hum is question me bhi same traverse krege but there are few things to keep in mind: bhai pehli btt ye binary tree ni h it is like graph based tree jiske 1 ya 2 ya multiple childrens hoskte h 
hence think logically and also u need to see 
so lets learn iterating on graph based trees

dfs based approach krlow by using adjacency list and visit array ki jagah just use parent as tree hi toh h naa bhaii
now aage valaa logic when we get the length how can we?
total possibility 2^depth but isme se odd chahiee: so dkh bhaii if u have even path like 2,2 ya 1,1 even if u flip just one u can do that: even se odd me hojaega and odd se even me hojaegaa
and vice versaaa 

areee mori maiyaa veryyy easy bhaii ab tk tu krra tha number total/2 right? are vahi to huaa 2^d/2= 2^d-1 thats itt
now power function:

learn binary exponentiation key: maths concept check maths concept:
done with thiss now next ans nikl aega
so tc: pura iterate ni krre 0(n) as worst case me sare nodes iterate krne pdree h + binary log(d-1)
and space complexity hogi 0(v+e)

class Solution {
    long modulo=(long) 1e9+7;

    public long power(long base,long exp){
        if(exp==0) return 1;

        long ans=power(base,exp/2);
        ans=(ans*ans)%modulo;
        if(exp%2!=0){
            ans=(ans*base)%modulo;
        }

        return ans;

    }

    public int findDepth(List<List<Integer>> list, int node, int parent){
        int max=0;
        for(Integer a: list.get(node)){
            if(a==parent) continue;
            int ans=1+ findDepth(list,a,node);
            max=Math.max(max,ans);
        }
        return max;

    }

    public int assignEdgeWeights(int[][] edges) {
        int n=edges.length;
        List<List<Integer>> list=new ArrayList<>();

        for(int i=0;i<n+2;i++){
            list.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            list.get(edges[i][0]).add(edges[i][1]);
            list.get(edges[i][1]).add(edges[i][0]);
        }

        int maxDepth=findDepth(list,1,-1);

        return (int) power(2,maxDepth-1);
    }
}

hence this will be our final code and sortedd one

 */

