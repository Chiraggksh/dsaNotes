import java.util.*;

//basics me bhai vahi important important cheeze
/*
1-> What is graph? + Directed/Undirected + cycles?
2-> Path, Degree (Total Degree = 2*E)
3-> Edge weights and representations (if weighted graph toh pairs class add in adjacency list)
 */

//TRAVERSALS -> bfs, dfs TC= (V+2E)

//PROBLEMS:

/*
1-> Number of provinces 0(n) (for loop) + O(V+2E) (for traversal)
2-> Number of islands O(n^2)[for grid loop] + O(n^2*9) [for loop checking]
3-> Flood fill algo: matrix given sr,sc given jo new color h usko change kro and ki vo color aas paas agar same initial color h toh change hojae
    In short, zeher felna ki kaha kaaha fel skta h zeher -> O(n*2 * 4)
4-> Rotten oranges -> O(N^2*4)
** 5-> Cycle Detection in undirected graphs:-> O(V+2E): bhai isme thoda dimaag ghumm gyaa menee baaki sb sahi kia bss ek little mistake hogyi ki jb visited [neighbour]= 1 ki condition dalrha hu toh ye bhi to check krna h naa ki vo parent to nhi
       vrna toh vo vse hi cycle detect krdega hence think logically and calmnly -> mjhe queue me parent add krke bhjna hoga ki yele lund ke checkk krr if ye ni mtlb adjacent visited h mtlb cycle h simpell
                    
 */

 //code for bfs cycle detection: 

 class BFScycle {
    
    class Pair{
        int node;
        int parent;
        
        public Pair(int node,int parent){
            this.node=node;
            this.parent=parent;
        }
    }
    
    public boolean check(int i,int vis[], ArrayList<ArrayList<Integer>> list){
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(i,-1));
        vis[i]=1;
        
        while(!q.isEmpty()){
            int node=q.peek().node;
            int parent=q.peek().parent;
            q.remove();
            
            for(Integer a:list.get(node)){
                if(vis[a]==0){
                    vis[a]=1;
                    q.add(new Pair(a,node));
                }
                else if(a!=parent){   //ye vala concept main tha ki mjhe visited ke sath sath ye b check krna h ki vo parent toh ni
                    return true;
                }
            }
        }
        return false;
        
    }
    
    public boolean isCycle(int V, int[][] edges) {
        // Code here
        //ye to normal adjacency list bnane ke lie as traversal mein kaam aega
        ArrayList<ArrayList<Integer>> list =new ArrayList<>();
        
        for(int i=0;i<V;i++){
            list.add(new ArrayList<>());
        }
        
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            
            list.get(u).add(v);
            list.get(v).add(u);
        }
        
        //main requirements start
        int vis[]=new int[V];
        
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                if(check (i,vis,list)){
                    return true;
                }
            }
        }
        return false;
    }
}

//code for dfs cycle detection: 

//  public boolean check(int i, int parent, int vis[], ArrayList<ArrayList<Integer>> list){
//         vis[i]=1;
        
//         for(Integer a: list.get(i)){
//             if(vis[a]==0){
//                 if(check(a,i,vis,list)){return true;} //ye thoda important h ki bcc aage vaale me aagya cycle to kse check krega
//             }
            
//             else if(a!=parent){
//                 return true;
//             }
//         }
        
//         return false;
        
//     }


//DISTANCE OF NEAREST CELL HAVING 1/0
