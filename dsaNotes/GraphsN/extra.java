package dsaNotes.GraphsN;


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


/*
BRIDGES IN GRAPH -> bridges vo edges hongi jinko htane ke baad hmara graph 2 or more components mein btt jae

INTUITION: we have 2 things time of insertion and lowest time insertion -> bhai saaf seedhi abat h ek to store rkhega ki kya kis time pe insertion h or agar m koi edge htarha houga to dusra node check krega
ki apart from parent mere adjacent node ki minimum insertion kitna h (agar km hua parent ke insertion se) mtlb even if edge htado to bhi phochjaegaa kse na kse but agar manlee bdi hoti adjacent lowest insertion
means ki vo sbb bdd me traverse hoga phele uss parent ki hi zrurt pdegiii so that will be acted as a bridge main ye intuition h in concepts ki 

tin[]= time of insertion
low[]= min lowest time of insertion of all adjacent nodes apart from parents 

main ye btau hmm kyu dkhre h lowest bhai saaf seedhi baat ki a->b h agar b ko a se pehle koi node milrha h jo usko traverse krade ya even equal toh bdhia btt h kitna rasta kaatle aram se traverse hojauga
lkin agar lowest a ke baad vala h means agar a ne rasta bnd krdiaa to sara kaam khrbb hojaegaa 
 */

 //code
 class Tarjans {
   int timer;

    public void dfs(int node, int parent, int[] vis, int[] tin, int[] low,
                    List<List<Integer>> adj, List<List<Integer>> bridges) {
        vis[node] = 1;
        tin[node] = low[node] = timer++;

        for (int nei : adj.get(node)) {
            if (nei == parent) continue;

            if (vis[nei] == 0) {
                dfs(nei, node, vis, tin, low, adj, bridges);
                low[node] = Math.min(low[node], low[nei]);

                // ✅ correct bridge condition
                if (low[nei] > tin[node]) {
                    bridges.add(Arrays.asList(node, nei));
                }
            } else {
                // back edge
                low[node] = Math.min(low[node], tin[nei]);
            }
        }
    }

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> edge : connections) {
            int u = edge.get(0), v = edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] vis = new int[n];
        int[] tin = new int[n];
        int[] low = new int[n];
        List<List<Integer>> ans = new ArrayList<>();
        timer = 0;

        // ✅ Call DFS on all components
        for (int i = 0; i < n; i++) {
            if (vis[i] == 0)
                dfs(i, -1, vis, tin, low, adj, ans);
        }

        return ans;
    }
}

// time complexity is just dfs (v+2E) and space bhi yahi v+2e graphs k lie and 3n for requirements simpelll

/*
ARTICULATION POINT 
ye bhi same bridges in the graph jaisa h but isme vo "nodes" jinke htne prr graph components mein bttjae unhe kehte h
so we will use same concept inc-> increasing time of insertion 
                            low -> isme apart from parent and visited nodes


sb same rhega but purane vali condition thi if(low[it]> tm[node]) -> then bridge
now, it will be if (low[it]>= tm[node])(kyuki equal bhi hoga to b dikkt h as vo node to delete hi hojyegaa naa) && parent!=-1 (ye islie kyuki root element to sara saang bnadega)

Q-> why we are taking insertion time not lowest time?
why visited nodes? isme kya change aega?
kyuki we cant hve lowest time kyuki vo uske via ayegaa but if we remove that node toh how you will be able to reach therefore, visited node agar ho to time of insertion lo nothing else

 */

class Articulation {
    
    static int timer;
    
    //main function for articulation point 
    public static void dfs(int node,int parent, int vis[],int ins[],int low[], int mark[], ArrayList<ArrayList<Integer>> list){
        vis[node]=1;
        ins[node]=low[node]=timer++;
        int child=0;
        
        for(Integer a:list.get(node)){
            if(a==parent){
                continue;
            }
            if(vis[a]==0){
                dfs(a,node,vis,ins,low,mark,list);
                low[node]=Math.min(low[node],low[a]);
                
                if(low[a]>=ins[node] && parent!=-1){
                    mark[node]=1;
                }
                
                child++;
                
                
                
            }else{
                low[node]=Math.min(low[node],ins[a]);
                
            }
        }
        
        if(child>1 && parent==-1){
            mark[node]=1;
        }
    }
    
    
    
    
    static ArrayList<Integer> articulationPoints(int V, int[][] edges) {

        //this is to convert edges to adj list
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        
        for(int i=0;i<V;i++){
            list.add(new ArrayList<>());
            
        }
        
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            
            list.get(u).add(v);
            list.get(v).add(u);
        }
        
        //requirements
        int vis[]=new int[V];
        int ins[]=new int [V];
        int low[]=new int[V];
        int mark[]=new int[V]; //mark islie kyuki same articulation point brr brr aaskta h hence ek hi brr toggle krdo baad me ans me add krdena simplee
        timer=1;
        
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                dfs(i,-1,vis,ins,low,mark,list);
            }
            
        }
        
        ArrayList<Integer> ans=new ArrayList<>();
        
        for(int i=0;i<V;i++){
            if(mark[i]==1){
                ans.add(i);
                
            }
        }
        
        if(ans.size()==0){
            ans.add(-1);
        }
        return ans;
        
        
    }
}
