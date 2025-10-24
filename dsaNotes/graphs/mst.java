import java.util.*;

/* 
Mst toh pta hi h kya hota h -> minimum spanning tree
Kam cost vala tree -> such that V nodes and v-1 edges and all nodes reachable
Can be solved by Prims algo and kruskals algo:
*/

/*
PRIMS ALGO
Dekh bhai iski saaf seedhi learning ye h ki arbitrary koi bhi 2 point lelo -> and then ab mjhe ek aisa point laake do jo ki unvisited h 
and jiski cost baaki edges se kamm h toh ese imagine krr ki sare cost check krega jaha jaha visit krr skta h (means pq mein add krega), then dekhegaa ki
hmmm ye valaa kmm h toh iss vaale se jaata hu (min pq se remove krega) and then usko visited mark krdega and cost add krdega simple if that is not visited
and ese hi krta jayega jb tkk sare edges ho ni jati (in short jb tk sare vertices visit ni hojate)
*/

class Solution {
    
    class Pair{                     //pair class for priority queue
        int dist;
        int node;
        
        public Pair(int dist,int node){
            this.dist=dist;
            this.node=node;
        }
    }
    
    public int spanningTree(int V, int[][] edges) {
        // code here
        ArrayList<ArrayList<ArrayList<Integer>>> list=new ArrayList<>();
        for(int i=0;i<V;i++){
            list.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {         //ye toh normal matrix se adjacency list bnane ke lie 
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

            ArrayList<Integer> temp1 = new ArrayList<>();
            temp1.add(v);
            temp1.add(wt);
            list.get(u).add(temp1);

            ArrayList<Integer> temp2 = new ArrayList<>();
            temp2.add(u);
            temp2.add(wt);
            list.get(v).add(temp2);
        }

        PriorityQueue<Pair> pq=new PriorityQueue<>((x,y)->x.dist-y.dist);  //needed things jo ki chahie
        int vis[]=new int[V];
        int sum=0;
        
        pq.add(new Pair(0,0));
        
        while(!pq.isEmpty()){                   //main code for checking the adjacent nodes and then find the minimum
            int dist=pq.peek().dist;
            int node=pq.peek().node;
            pq.remove();
            
            if(vis[node]==1){continue;}
            vis[node]=1;
            sum+=dist;
            
            for(int i=0;i<list.get(node).size();i++){
                int adjnode=list.get(node).get(i).get(0);
                int adjdist=list.get(node).get(i).get(1);
                
                if(vis[adjnode]==0){
                    pq.add(new Pair(adjdist,adjnode));
                }
            }
            
        }
        
        return sum;
    }
}

/*
TIME COMPLEXITY OF PRIMS:
saaf seedhi baat h baakiyo me to kch lga ni hoga needs main is pq ke loop me hua h kaam toh 
while(!pq.isEmpty) ---> ye chlega for E
    remove horha h -------> logE

    for(every adjacent node) -----> worst case E ki ek element sare vertices se connected
    pq.add -------> logE

therefore, sum total ElogE + Elog E -> ElogE
*/


/*
DISJOINT SETS
Disjoint Sets -> ek aisa datastructure jo ki btadega ki ek particular vertex same component ka h ya ni in less time
Main function -> UltimateParent and Union (by rank and by size)

*/

//by arrays agar bhai list ayegi toh normal common sense se krlio main concept to yehi rhega na janab
class DisjointSets{
        ArrayList<Integer> rank;
        ArrayList<Integer> parent;
        
        public DisjointSets(int n){
            rank=new ArrayList<>();
            parent=new ArrayList<>();
            
            for(int i=0;i<n;i++){
                rank.add(0);
                parent.add(i);
            }
        }
        
        public int findUPar(int node){
            if(parent.get(node)==node){return node;}
            int ulp=findUPar(parent.get(node));
            parent.set(node,ulp);
            return parent.get(node);
        }
        
        public void Union(int u,int v){
            int ulp_u=findUPar(u);
            int ulp_v=findUPar(v);
            
            if(ulp_u==ulp_v){return;}
            
            if(rank.get(ulp_u)<rank.get(ulp_v)){
                parent.set(ulp_u,ulp_v);
            }
            
            else if(rank.get(ulp_u)>rank.get(ulp_v)){
                parent.set(ulp_v,ulp_u);
            }
            else{
                parent.set(ulp_v,ulp_u);
                int rank1=rank.get(ulp_u);
                rank.set(ulp_u,rank1+1);
            }
        }
    }

/*KRUSKALS ALGORITHM
Bhai ye dusra tarika h to find mst of any graph kch ni krna jitne bhi edges h usko weights type me sort krlo
and then for every 2 nodes of an edge check krow ki bcc same component k h kya (means ultimate parent same h ya ni)
agar ni h toh cost add krdoww and agar h tohh ht krdowww
 */


//code

    class Kruskals{
    static class Edge implements Comparable<Edge>{
        int src;
        int dest;
        int weight;
        
        public Edge(int src,int dest,int weight){
            this.src=src;
            this.dest=dest;
            this.weight=weight;
        }
        
        @Override
        public int compareTo(Edge e1){
            return this.weight-e1.weight;        
        }
    }
   
    static int kruskalsMST(int V, int[][] edges) {
        //code here
        int sum=0;
        ArrayList<Edge> list=new ArrayList<>();
        
        
        for (int i = 0; i < edges.length; i++) {         //ye toh normal matrix se adjacency list bnane ke lie 
            int u = edges[i][0];
            int v = edges[i][1];
            int wt = edges[i][2];

           list.add(new Edge(u,v,wt));
        }
        
        Collections.sort(list); //agar iski jagah adjacency list bhi hoti naa toh 2 edges add hojati but no issues kyuki disjoint sets automatically discard krdega dusri vali ko
        
        DisjointSets ds=new DisjointSets(V);
        
        for(int i=0;i<list.size();i++){
            Edge e=list.get(i);
            int src=e.src;
            int dest=e.dest;
            int weight=e.weight;
            
            int par_src=ds.findUPar(src);
            int par_dest=ds.findUPar(dest);
            
            if(par_src!=par_dest){
                sum+=weight;
                ds.Union(src,dest);
            }
        }
        
        return sum;
        
        
    }
    }


/*
Why we arenot using priority queues and using normal sort?
Bhai saaf seedhi baat agar dynamically change krne hote ki new new add hote jaarhe h toh vo heap se baar baar minimum nikaal ke dedeta
but here hmpe to edges phle se hi h naa -> toh itna overhead kyu rkhna simplee si baat normal edges sort kroo and apna add krte rho simple

WHAT IS COMPARATOR?
Comparator bhai ek aisa interface h in java jo ki logic sort krne me help krta h ki agar me objects ko sort kruga to kse kruga pencho
saaf seedhi baat -> java int ko sort krr skta h, string ko krr skta h,double ko krr skta h but the moment koi orr class ajati h toh uska sorting rule bhi to
dena pdega naa hme ishhlie we use comparator thats itt nothing else
 */

/*
NUMBER OF PROVINCES NEW CONCEPT
dekh bhai abtk humne number of provinces (number of connected components) jo dkhre the vo by traversal technique dkhre the ki jse hi dfs brr brr call horha ho check kro
Now, we will do this by disjoint sets concept (ki pehle to sbko disjoint sets se save krle) and then loop chala from (0 to V) and check krr bosses kitne h (who are parent.get(node)==node) -> count++ krdio simple
ese hi hum pura traverse krege and miljyegaa simpelll
 */

//code of graph traversal :-
//input of the form : [[1, 0, 1],[0, 1, 0],[1, 0, 1]]

class Traversal {
    
    public static void dfs(int node, ArrayList<ArrayList<Integer>> adj,int vis[]){
        vis[node]=1;
        
        for(int a:adj.get(node)){
            if(vis[a]!=1){
                dfs(a,adj,vis);
            }
        }
    }
    static int numProvinces(ArrayList<ArrayList<Integer>> adj, int V) {
        
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();   //conversion of matrix to list
        for(int i=0;i<=V;i++){
            list.add(new ArrayList<>());
            
        }
        
        for(int i=0;i<adj.size();i++){
            for(int j=0;j<adj.get(i).size();j++){
                if(adj.get(i).get(j)==1 && i!=j){
                list.get(i+1).add(j+1);
                list.get(j+1).add(i+1);
            }}
        }
        // code here
        int count=0;                        //real code toh ye h janaab
        int vis[]=new int[V+1];
        
        for(int i=1;i<=V;i++){
            if(vis[i]!=1){
                count++;
                dfs(i,list,vis);
            }
        }
        
        return count;
    }
};

//disjoint sets concept

class DSMethod {
    
    //disjoint sets ki class add krdow
    
    static int numProvinces(ArrayList<ArrayList<Integer>> adj, int V) {
        // code here
        
        DisjointSets ds=new DisjointSets(V);
        for(int i=0;i<V;i++){             //adjacency list me convert krne ki koi zrurt ni h bhaii simple jb matrix se horha h kaam to load kyu le -> traverse thodi na krna h
            for(int j=0;j<V;j++){
                if(adj.get(i).get(j)==1 && i!=j){
                    ds.Union(i, j);
                }
            }
        }

        int count=0;
        for(int i=0;i<V;i++){        //0 to v-1 hi chlega kyuki class me parent list bhi esehi defined h 
            if(ds.parent.get(i)==i){
                count++;
            }
        }
        
        return count;
    }}


/*
MINIMUM no of operations to make graph connected
bhai isme ye h ki different number of components die hue h hme we need to interchange edges such that ye sb ek component bnjae 

EXPLANATION: 
saaf seedhi baat h minimum number of edges jo hme chahie hongi to connect vo toh number of components-1 hi hongi hena (V-1) 
toh ans would be (NC-1) but wait hme bola h ki bhai edges shift krne h mtlb possibuble hoskta h ki extra edges bchi hi na ho jo ki connect naa krr pae (so count extra edges as well)
if extra edges >= nc-1 then we can say ki yess bhai possible h nd ye h anss

NOw how to perform this?
we can do this by disjoint sets (jo jo same component ka h to extra edge++ krdo and no of components same last vale se ki jo jo khudka head h vo count)
and then rest is pretty simple

 */

 class Network {
    //static class DisjointSets
    public int makeConnected(int n, int[][] connections) {
        DisjointSets ds=new DisjointSets(n);
        int extraEdges=0;

        for(int i=0;i<connections.length;i++){
            int ulp_u=ds.findUPar(connections[i][0]);
            int ulp_v=ds.findUPar(connections[i][1]);

            if(ulp_u!=ulp_v){
                ds.Union(connections[i][0],connections[i][1]);
            }else{
                extraEdges++;
            }
        }
        
        int nc=0;
        for(int i=0;i<n;i++){
            if(ds.parent.get(i)==i){
                nc++;
            }
        }

        if(extraEdges>=nc-1){ //compare with nc-1 kyuki vahi to edges h needed (ans) not with nc
            return nc-1;
        }
        return -1;
        
    }
}


/*
ACCOUNTS MERGE
bhai saaf seedhi baat h merge krna h un accounts ko jo ki same id ke h jse alg alg indexes die hue h hme ek hi bnde ke sare mails usko nikaalke dene h
ki chirag ki total yeh mails h and if alg chirag h jiski mail id different h toh we have to treat that as different
ek bhi mail common hogyi mtlb saaf seedhi baat h kaam bngyaa h

APPROACH?
bhai yehi approach ki sari ids pr traverse kro or usko hashmap me save krlo ki is mail ka index ye h
if vo mail ki value hashmap mein phle se exist krti h mtlb ki kisi orr bnde ki h toh union krdo indexes ka (mainly hm indexes se khel rhe h usi me ds union lga rhe h)

then hashmap pee iterate krow and hrr value ke ultimate parent ke node pr ans chipkado and then ans ko sort krke phle names add krdo simpelll
 */

//code
class AccountsMerge {
    //disjoint sets class

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        HashMap<String,Integer> map=new HashMap<>();
        int n=accounts.size();
        DisjointSets ds=new DisjointSets(n);

        for(int i=0;i<accounts.size();i++){    //ye code hrr mail pr jayega or usko hashmap pr store krega -> if value alr exist krti h uski toh us index ko purane se union krdega
            for(int j=1;j<accounts.get(i).size();j++){
                String mail=accounts.get(i).get(j);
                if(map.containsKey(mail)==false){
                    map.put(mail,i);
                }else{
                    ds.Union(map.get(mail),i);
                }

            }
        }
        @SuppressWarnings("unchecked")
        ArrayList<String> mailArr[]=new ArrayList[n];  
        for(int i=0;i<n;i++){
            mailArr[i]=new ArrayList<String>();
        }
        for(Map.Entry<String,Integer> it: map.entrySet()){    // ab ye hrr hashmap entry prr iterate krega and usme se value ke ultimate parent prr jayega orr uss array me add krdega 
            String mail=it.getKey();   
            int node=ds.findUPar(it.getValue());
            mailArr[node].add(mail);
        }

        List<List<String>> ans=new ArrayList<>();

        for(int i=0;i<n;i++){   //ye bss ek anss array bnayega ki starting me name add krdega baaki sbb same hi h ki value agar exist krti h to sort krdo and uske aage name add krdo bss huihuihui
            if(mailArr[i].size()==0){continue;}
            Collections.sort(mailArr[i]);
            ArrayList<String> temp=new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for(String it:mailArr[i]){
                temp.add(it);
            }
            ans.add(temp);

        }

        return ans;


    }
}



    
