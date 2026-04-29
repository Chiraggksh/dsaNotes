package dsaNotes.GraphsN;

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
        ArrayList<ArrayList<ArrayList<Integer>>> list=new ArrayList<>();    //ye toh normal matrix se adjacency list bnane ke lie 
        for(int i=0;i<V;i++){
            list.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {         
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
        ArrayList<Integer> size;
        
        public DisjointSets(int n){
            rank=new ArrayList<>();
            parent=new ArrayList<>();
            // size=new ArrayList<>();
            
            for(int i=0;i<n;i++){
                rank.add(0);
                parent.add(i);
                // size.add(1);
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

        public void UnionBySize(int u,int v){
            int ulp_u=findUPar(u);
            int ulp_v=findUPar(v);
            
            if(ulp_u==ulp_v){return;}

            if(size.get(ulp_u)<size.get(ulp_v)){
                parent.set(ulp_u,ulp_v);
                size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
            }
            else{
                parent.set(ulp_v,ulp_u);
                size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
                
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
eg :Input: n = 4, connections = [[0,1],[0,2],[1,2]] -> iska mtlb total 4 components h (0,1,2,3) and unke connections die hue h terko
Output: 1
eg: Input: n = 6, connections = [[0,1],[0,2],[0,3],[1,2],[1,3]]
Output: 2
eg: Input: n = 6, connections = [[0,1],[0,2],[0,3],[1,2]]
Output: -1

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

        for(int i=0;i<connections.length;i++){          //function to calculate extra edges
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
        
        @SuppressWarnings("unchecked")   //as ese arrays bnane mein thodi dikkt hojati h 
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

/*
NUMBER OF ISLANDS 2 - ONLINE QUERIES

kch ni yrr simple h terko inputs die gye h (row,column ki form mein) unko 1-1 mark krta ja and btaa ki pure graph me total kitne components h (ye dynamically milre h points terko)
Always remember, jahaa kahi bhi dynamic graphs ajae and kuch union ya jodne ki baat hori ho to dhyaan rkhna ki disjoint sets hi use hoga
eg: Input: n = 4
m = 5
k = 4
A = {{1,1},{0,1},{3,3},{3,4}}

Output: 1 1 2 2

Input: n = 4
m = 5
k = 4
A = {{0,0},{1,1},{2,2},{3,3}}

Output: 1 2 3 4

HOW?
sabhi elements (m*n) khudko point krege pehele right? also if 11th node how we can show in row, col? -> m=4, n=5 -> 5*2(row) + 1(col) 
ese hi agar manlo 19 hoga toh -> 5*3 + 4 therefore: 3,4 simple

bhai simplee h dekhh kchni krna operations die hue h right?, sbhi operations prr ja ek visited array maintained rkh (that will help you ki kon konse marked h elements and kin kinko join kr skta hu)
for every operation if that is not marked -> first mark it, increase count and traverse in all 4 directions, if u find something marked then union krdo un 2 elements ka if their parents are not same taki same componenet ke hojae
and whenever you do union, always remember to decrease the count number thats it

 */

//code

class Islands2 {
    //disjoint sets ki class add
    public List<Integer> numOfIslands(int rows, int cols, int[][] operators) {
        // Your code here
        int vis[][]= new int [rows][cols];
        List<Integer> ans=new ArrayList<>();
        DisjointSets ds=new DisjointSets(rows*cols);
        int count=0;
        
        int dx[]={-1,0,1,0};
        int dy[]={0,1,0,-1};
        
        for(int i=0;i<operators.length;i++){
            int row=operators[i][0];
            int col=operators[i][1];
            
            if(vis[row][col]==1){
                ans.add(count);
                continue;
            }
            
            vis[row][col]=1;
            count++;
            
            for(int j=0;j<dx.length;j++){
                int nrow=row+dx[j];
                int ncol=col+dy[j];
                
                if((nrow>=0 && nrow<rows && ncol>=0 && ncol<cols) && vis[nrow][ncol]==1){
                    int u= cols*row + col;
                    int v= cols*nrow + ncol;
                    
                    if(ds.findUPar(u)!=ds.findUPar(v)){
                        ds.Union(u,v);
                        count--;
                    }
                    
                }
            }
            
            ans.add(count);
        }
        
        return ans;
    }
}


/*
MAKING A LARGE ISLAND?
bhaii you are given a graph and uske andrr 1-0 binary graph -> you can just change one cell and ek aisa cell change krna h so that you can get the maximum number of size of cell

APPROACH?
kchni pehle to jitne bhi components h un sbka union by size krdo and unko ek sath jodee rkho fir brute force krte krte jaha jaha 0 h udhr 1 krke dkho ki kon konse connection hoorhe h unko set me dalte jao
set me islie kyuki possible hoskta h ki same hi component (same parent) hmne brr brr daldie ho usse na size me bht issue ayega so better h pehle parents ko set me daldo and then check ki kahaa better size ara h
 */



//code pura

class LARGEISLAND {
    class DisjointSets{
        ArrayList<Integer> rank;
        ArrayList<Integer> parent;
        ArrayList<Integer> size;
        
        public DisjointSets(int n){
            rank=new ArrayList<>();
            parent=new ArrayList<>();
            size=new ArrayList<>();
            
            for(int i=0;i<n;i++){
                rank.add(0);
                parent.add(i);
                size.add(1);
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

        public void UnionBySize(int u,int v){
            int ulp_u=findUPar(u);
            int ulp_v=findUPar(v);
            
            if(ulp_u==ulp_v){return;}

            if(size.get(ulp_u)<size.get(ulp_v)){
                parent.set(ulp_u,ulp_v);
                size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
            }
            else{
                parent.set(ulp_v,ulp_u);
                size.set(ulp_u,size.get(ulp_u)+size.get(ulp_v));
                
            }

        }
    }

    public int largestIsland(int[][] grid) {
        int n=grid.length;
        DisjointSets ds=new DisjointSets(n*n);

        int dx[]={-1,0,1,0};
        int dy[]={0,1,0,-1};

        //sabse pehle hum sbhi existing components ka union krege -> union by size
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){continue;}
                for(int k=0;k<dx.length;k++){
                    int ni=i+dx[k];
                    int nj=j+dy[k];
                    if((ni>=0 && ni<n && nj>=0 && nj<n) && grid[ni][nj]==1){
                        int u=n*i+j;
                        int v=n*ni+nj;
                        ds.UnionBySize(u,v);
                    }
                }
            }
        }

        //now we will check at every point jaha value 0 h and mex nikaalenge
        int max=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){continue;}
                int size=0;
                HashSet<Integer> set=new HashSet<>();
                for(int k=0;k<dx.length;k++){
                    int ni=i+dx[k];
                    int nj=j+dy[k];
                    if((ni>=0 && ni<n && nj>=0 && nj<n) && grid[ni][nj]==1){
                       set.add(ds.findUPar(n*ni+nj));
                    }

                }
                
                for(Integer a: set){
                    size+=ds.size.get(a);
                }
                max=Math.max(max,size+1);


            }

        }
        
        //what if all are 1 fir to max nikal hi ni payega naa iska value 0 rhega thats why we are doing like this 
        for(int i=0;i<n*n;i++){
            max=Math.max(max,ds.size.get(ds.findUPar(i)));
        }

        return max;

        
    }
}


/*
MAXIMUM STONES REMOVAL:
vo stones remove krne h jo ki same row ya same column me koi orr unremoved stone rkhte h
ab how can we best thing is we can make and treat them as component or uss component size me 1 stone toh rhega hi -> if 3 components so we have deduced ans would be n (no of stones) - c (no of components)
Now how to find number of components ? -> simplee h either by traversal and also by disjoint sets but mjhe union bhi krna h to i will use disjoint sets!

 */

 class Stonesremoved {
    //disjoint sets class

    public int removeStones(int[][] stones) {
        int maxRow=0;
        int n=stones.length;
        int maxCol=0;
        
        //ye to sirf disjoint sets k lie h ki kitne elements h total vo pta krdega
        for(int i=0;i<n;i++){
            maxRow=Math.max(maxRow,stones[i][0]);
            maxCol=Math.max(maxCol,stones[i][1]);
        }
        int size=maxRow+maxCol+2;
        DisjointSets ds=new DisjointSets(size);
        
        // ye jo jo stones exist kr rhe h unka union krkee rkhrha h ki bcc ye iske components h
        for(int i=0;i<stones.length;i++){
            int row=stones[i][0];
            int col=stones[i][1] + maxRow +1;   
            
            
            ds.UnionBySize(row,col);

        }
        
        //now checking total kitne components h -> vo vo lelo jo ultimate parent bhi h orr uske under koi na koi component h means vo part h simpell
        int cnt=0;
        for(int i=0;i<size;i++){
           if(ds.findUPar(i)==i && ds.size.get(i)>1){
            cnt++;
           }
        }
        return n-cnt;

        /*ye jo tune tarika lgaya bht bdhia tha but you could have used one other tarika as well
        you can store all those rows and columns in hasmap with their freq as 1 and hashmap prr ki if par(node)==node hojae to count++ krdooo baaki sb same rhegaa
        usme bss ye rhega size check krne ki zrurt hi ni seedha map me dalo ki hn in inka union hua h baaki dkhlege simpelll
        */
        



        
    }
}


