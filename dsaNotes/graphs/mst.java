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
class GfG {
    int[] par, rank;

    public GfG(int n) {
        par = new int[n + 1];
        rank = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            par[i] = i;
            rank[i] = 0;
        }
    }

    int find(int x) {
        if (par[x] == x) return x;
        return par[x] = find(par[x]);
    }

    void unionSet(int x, int z) {
        int ulp_x = find(x);
        int ulp_z = find(z);

        if (ulp_x == ulp_z) return;

        if (rank[ulp_x] < rank[ulp_z]) par[ulp_x] = ulp_z;
        else if (rank[ulp_x] > rank[ulp_z]) par[ulp_z] = ulp_x;
        else {
            par[ulp_z] = ulp_x;
            rank[ulp_x]++;
        }
    }
}

/*KRUSKALS ALGORITHM
Bhai ye dusra tarika h to find mst of any graph kch ni krna jitne bhi edges h usko weights type me sort krlo
and then for every 2 nodes of an edge check krow ki bcc same component k h kya (means ultimate parent same h ya ni)
agar ni h toh cost add krdoww and agar h tohh ht krdowww
 */

