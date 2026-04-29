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

