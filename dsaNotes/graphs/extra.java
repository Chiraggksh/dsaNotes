import java.util.*;
/*
STRONGLY CONNECTED COMPONENTS - KOSARAJU's ALGORITHM
Bhai sabse pehle yee baat krte h ki strong connected components mtlb kya iska mtlb ye h ki agar 2 nodes die ho (in that component) to vo u->v bhi jaraha ho and v->u bhi jarha hu
it works only in directed graphs (kyuki obvious h) and strongly connected components ke andrr hi ese sare nodes hote h

THOUGHT PROCESS? -> kch ni h bhai dkh agar koi bhi traversal algo lgayga jse dfs, bfs to dikkt rhegi as you dont know ki konsa scc h tu sare nodes traverse krlega but how would you make sure ki yahi scc ke nodes h
to behtrr h ki jitne bhi edges h na unko reverse krdee agar reverse krdie to jitne edges scc ke part the vo to vahi rhege heinaa vo to kaan ulte pkdlo ya seedhe ek hi baat rhi so better vse rkho
and baaki agar ulte hgye to aap pura traverse ni krr paoge but here is this thing how to check starting node kiss tarike se dkhnaa h
thats where starting time and finishing time will come

ALGO
1- sort the edges according to finish time (isse hmee first element hmesha scc1 ka milega so we can tell ki yaha se dfs chlao tbhi pta lgega)-> correct order btadeta h when reverse hoga to kaha se shuru krna h
2- reverse the graph (kyuki yahi to thought process h)
3- do dfs (isse sirf scc ka nodes ayege)

Agar mein finishing time use na kru to aisa hoskta h ki sare nodes ki visit krjae dfs mein -> hme chahie scc therefore finishing time se 

eg: if overall structure SCC1 → SCC2 → SCC3
If you don’t use finishing time:

Start DFS from 1:

You’ll go: 1 → 2 → 3 → 4 → 5 → 6
→ You visited everything 😅

You’ll think the entire graph is one SCC — wrong!

With finishing time (Kosaraju’s idea):

1️⃣ Run DFS on original graph → record finishing times.

SCC3 finishes first (since no outgoing edges).

SCC2 finishes next.

SCC1 finishes last.
Stack = [SCC3 nodes, SCC2 nodes, SCC1 nodes]

2️⃣ Reverse the graph.

Now the direction of arrows becomes SCC3 → SCC2 → SCC1.

3️⃣ Pop from stack (which gives SCC1 first now).

Start DFS from SCC1 → stays within SCC1 only.

Next DFS from SCC2 → only SCC2.

Next DFS from SCC3 → only SCC3.

Each DFS gives exactly one SCC ✅
 */

class Kosaraju {
    //ye vala function mjhee traverse krke dega and stack me order wise dalke dedega ki konsa scc pehle chlega
    public void dfs(int i,int vis[], ArrayList<ArrayList<Integer>> adj, Stack<Integer> st){
        vis[i]=1;
        for(Integer a: adj.get(i)){
            if(vis[a]==0){
                dfs(a,vis,adj,st);
            }
        }
        st.push(i);
        
    }
    
    //ye vala function normal dfs traversal ke lie
    public void dfs3(int i,int vis[], ArrayList<ArrayList<Integer>> adj){
        vis[i]=1;
        for(Integer a: adj.get(i)){
            if(vis[a]==0){
                dfs3(a,vis,adj);
            }
        }
    }
    
    
    // Function to find number of strongly connected components in the graph.
    public int kosaraju(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V=adj.size();
        int vis[]=new int[V];
        Stack<Integer> st=new Stack<>();
        
        //ye stack me order ke lie
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                dfs(i,vis,adj,st);
            }
        }
        
        //this is for reversing
        ArrayList<ArrayList<Integer>> adjT=new ArrayList<>();
        for(int i=0;i<V;i++){
            adjT.add(new ArrayList<>());
        }
        
        for(int i=0;i<V;i++){
        vis[i]=0;
             
        for(Integer it: adj.get(i)){
            adjT.get(it).add(i);
            
        }
        
        }
        

        //this is to get actual scc number
        int scc=0;
        while(!st.isEmpty()){
            int a=st.pop();
            if(vis[a]==0){
                scc++;
                dfs3(a,vis,adjT);
            }
            
        }
        
        return scc;
        
        
    }
}
