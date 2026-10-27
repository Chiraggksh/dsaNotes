
import java.util.*;


/* check if there is a valid path : lc 1391

bhaii saaf seedhi btt h ismee mjhe yee check krna h ki koi agar mjhe ek pixel dia hua h toh m kahaa jaa skta hu: ek left to right hoga toh m ya 0,-1 ja skta hu yaa 0,1 jaa skta hu
and m check kruga ki vaapis bhi jaa para hu hence mne ye approach lgaiii now:

visited array lgegi normak dfs lgegi so always always check back path:
abhi tk m check krra tha ki current cell kaha kaha jaaksta h ab merko ye b check krna h ki jaha vo gyaa h vo vaapiss aapaara h naa and if aapara h toh dfs vhaaa se chaalu krdo thats itt
*/
class ValidPath {
    int m;
    int n;
    HashMap<Integer, int [][]> map=new HashMap<>();

    public ValidPath(){
        map.put(1, new int[][]{{0,-1},{0,1}});
        map.put(2, new int[][]{{1,0},{-1,0}});
        map.put(3, new int[][]{{0,-1}, {1,0}});
        map.put(4, new int[][]{{0,1}, {1,0}});
        map.put(5, new int[][]{{0,-1}, {-1,0}});
        map.put(6, new int[][]{{-1,0}, {0,1}});

    }

    public boolean dfs (int [][] grid, boolean visited[][], int i, int j){
        if(i==m-1 && j==n-1) return true;

        visited[i][j]=true;

        for(int [] d: map.get(grid[i][j])){
            int nrow=i+d[0];
            int ncol=j+d[1];

            if(nrow<0 || nrow>=m || ncol<0 || ncol>=n || visited[nrow][ncol]) continue;

            for(int backd[]: map.get(grid[nrow][ncol])){
                if(nrow+backd[0]==i && ncol+backd[1]==j){
                    if(dfs(grid,visited,nrow,ncol)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean hasValidPath(int[][] grid) {
       m=grid.length;
       n=grid[0].length;

       boolean visited[][]=new boolean[m][n];
       return dfs(grid, visited, 0,0);


    }
}


/* lc 3629 : min jumps to reach end via teleportation

bhaaii is problem me src dia h dest dia h: and terko +1,-1 yaa any idx j jaa skta h so it can be seen graphs problem h yee
graphs dijikstra bhi leskte h but here as cost =1 se h toh normal bfs lgaloo naa

//ye bdd me complete kregee achesse pdhke

 */

/* find champion lc: 2923

see mne socha ki adj list bnaleta hu and then check so i did this 
class Solution {
    public int findChampion(int[][] grid) {
        int n=grid.length;
        List<List<Integer>> adjList=new ArrayList<>();
        int ans=-1;

        for(int i=0;i<n;i++){
            adjList.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    adjList.get(i).add(j);
                    if(adjList.get(i).size()==n-1){
                        return i;
                    }
                }
            }
        }

        return ans;

    }
}

but always remember one thing jb bhi aise problems aae naa jaha graphs kaa h but traverse ni krnaa bss degree check krni always think in terms of indegree/outdegree etc

class Solution {
    public int findChampion(int[][] grid) {
        int n=grid.length;
        int outdegree[]=new int[n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    outdegree[i]++;
                    if(outdegree[i]==n-1){
                        return i;
                    }
                }
            }
        }

        return -1;
    }
} hence this good approach
 */

/* champions 2 - graphs
lc 2924

isme bhi same concept lgegaaa same indegree ka logic

class Solution {
    public int findChampion(int n, int[][] edges) {
        int indegree[]=new int[n];

        for(int i=0;i<edges.length;i++){
            indegree[edges[i][1]]++;
        }
        int ans=-1;
        int count=0;

        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                ans=i;
                count++;
            }

            if(count>1){
                return -1;
            }
        }

        return ans;
    }
}

sorteddd
 */

/* lc 3532 path existence queries in graph 1 

this was my naive approach jo mne khudse sochii
class Solution {
    public boolean canReach(int nums[], int maxDiff, int start, int end){
        if(start>end) return canReach(nums,maxDiff,end,start);
        if(start==end) return true;
        while(start<nums.length-1 && start!=end){
            if(nums[start+1]-nums[start]>maxDiff) return false;
            start++;
        }
        return true;

    }
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int m=queries.length;
        boolean ans[]=new boolean[m];

        for(int i=0;i<m;i++){
            int u=queries[i][0];
            int v=queries[i][1];

            if(canReach(nums,maxDiff,u,v)) ans[i]=true;
            else ans[i]=false;
        }

        return ans;
    }
}

now mik approach:

brute approach kya hogi: bhai simple si baat h nums ko dkhkee max diff ko dhyaan me rkhte hue phle to graph bnaloww (means adjacency list) and then queries vali jitni bhi h usme dfs/ bfs lgado u and v ki iff hopara to bdhiaa bttt vrna ni h koi node
but iski tc q*v+e for dfs

class Solution {
    private boolean dfs(int cur, int target, Map<Integer, List<Integer>> adj, boolean[] visited) {
        if (cur == target)
            return true;

        visited[cur] = true;

        for (int ngbr : adj.getOrDefault(cur, new ArrayList<>())) {
            if (!visited[ngbr]) {
                if (dfs(ngbr, target, adj, visited))
                    return true;
            }
        }

        return false;
    }

    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i + 1 < n; i++) {
            if (nums[i + 1] - nums[i] <= maxDiff) {
                adj.computeIfAbsent(i, k -> new ArrayList<>()).add(i + 1);
                adj.computeIfAbsent(i + 1, k -> new ArrayList<>()).add(i);
            }
        }

        boolean[] result = new boolean[queries.length];
        for (int j = 0; j < queries.length; j++) {
            int u = queries[j][0];
            int v = queries[j][1];
            boolean[] visited = new boolean[n];
            result[j] = dfs(u, v, adj, visited);
        }
        return result;
    }
}

approach 2: bhaii list bnane k bdd dfs kyu krna? hmee to component check krna h naa ki component kaa h yaa nii sirf yehi to btanaa h naa simplee si btt normal dsu ni lgaa skte kya?
bss fir dsu lgaoo and hudududud krlowww

class Solution {
    class DSU{
        List<Integer> rank;
        List<Integer> parent;

        public DSU(int n){
            rank=new ArrayList<>();
            parent=new ArrayList<>();
            for(int i=0;i<n;i++){
                rank.add(0);
                parent.add(i);
            }
        }

        public int findParent(int node){
            if(node==parent.get(node)) return node;
            int ulp=findParent(parent.get(node));
            parent.set(node,ulp);
            return parent.get(node);
        }

        public void union(int u,int v){
            int pu=findParent(u);
            int pv=findParent(v);

            if(pu==pv) return;

            if(rank.get(pu)>rank.get(pv)){
                parent.set(pv,pu);
            }else if (rank.get(pv)>rank.get(pu)){
                parent.set(pu,pv);
            }else{
                parent.set(pv,pu);
                rank.set(pu,rank.get(pu)+1);
            }
        }
    }

    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int n1=nums.length;
        DSU d=new DSU(n1);
        for(int i=0;i+1<n1;i++){
            if(nums[i+1]-nums[i]<=maxDiff){
                d.union(i,i+1);
            }
        }

        int m=queries.length;
        boolean ans[]=new boolean[m];
        for(int i=0;i<m;i++){
            int u=queries[i][0];
            int v=queries[i][1];

            ans[i]=d.findParent(u)==d.findParent(v);

        }
        return ans;
        
    }
}

approach 3: without dsu bhi krr skte h bhaii simple si btt ki dfs hrr p mtt maar...ek array bnale and 0 to n-1 tk ki and bsss shuru se chlta jaa and jo jo unvisited h unko mark krta ja bht kam dfs lgegii and ek array bnjaegii ye btane k liee ki same component h yaa ni
bss firr


approach 4: no need to make adjacency list bhaijii jo brute tune khudse likhi thi why not usko pre compute krloww phle se hi ki pta chal jae kon konse elementss aa sktee h and then simpleee apnaa check krloww in constant time it would be veryy easyy bhaiii

//code:
class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries){
    int m=queries.length;
    boolean ans[]=new boolean[m];
    int component[]=new int[n];
    int idx=0;

    for(int i=1;i<n;i++){
        if(nums[i]-nums[i-1]>maxDiff){
            idx++;
        }
        component[i]=idx;
    }

    for(int i=0;i<m;i++){
        int u=queries[i][0];
        int v=queries[i][1];
        ans[i]=component[u]==component[v];

    }
    return ans;
        
    }
}
 */

/* 2685: count no of complete components

best optimal approach jo mne khudse krii

class Solution {
    class Pair{
        int numComp;
        int edgeCount;

        public Pair(int numComp,int edgeCount){
            this.numComp=numComp;
            this.edgeCount=edgeCount;
        }
    }

    public int countCompleteComponents(int n, int[][] edges) {
        int comp[]=new int[n];
        HashMap<Integer,Pair> map =new HashMap<>();

        int idx=0;
        int filledZeroes=0;
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            
            if(comp[u]==0 && comp[v]==0){
                idx++;
                comp[u]=idx;
                comp[v]=idx;
                filledZeroes+=2;
                map.put(idx, new Pair(2,1));
            }else{
                int cu=comp[u];
                int cv=comp[v];
                if(cu==cv){
                    map.get(cu).edgeCount+=1;
                }else if(cu!=0 && cv!=0){
                    for(int j=0;j<n;j++){
                        if(comp[j]==cv){
                            comp[j]=cu;
                        }
                    }
                    Pair temp1=map.getOrDefault(cu,new Pair(0,0));
                    Pair temp2=map.getOrDefault(cv,new Pair(0,0));
                    temp2.numComp+=temp1.numComp;
                    temp2.edgeCount+=temp1.edgeCount+1;
                    map.remove(cv);
                    map.put(cu, temp2);
                }else if(comp[u]!=0) {
                    comp[v]=comp[u];
                    filledZeroes+=1;
                    map.get(cu).numComp+=1;
                    map.get(cu).edgeCount+=1;
                } else {
                    filledZeroes+=1;
                    comp[u]=comp[v];
                    map.get(cv).numComp+=1;
                    map.get(cv).edgeCount+=1;
                }
            }
        }
        int count=0;
        for(Integer a:map.keySet()){
            Pair temp=map.get(a);
            int n1=temp.numComp;
            int edges1=temp.edgeCount;
            if(((n1*(n1-1))/2)==edges1){
                count++;
            }
        }
        return count+(n-filledZeroes);
    }
}
 here we goo ;)

all other approaches?


 */

/* min cost with alternating directions 3: lc 4003

how will u ..if u see tjhe basically sari recursion ni lgaani bhaiii jb cost bdhe hi jari h to recursion se to messup krra h tuuu brother....greedily bhi kaam chl jaega....if u just think too tu dijikstra lgakee khtm krrskta h iss problem ko
dp lele dp(i,j,parity).....which means min cost to readh i,j with p parity
then pq me daldo cost,i,j,p ..... 4 direction me check kro...

for eg if one direction i,j+1...to m gya and check kiaaa if dp[i,j+1,!p](next direction jo check krra hu)> dp[i][j][p] (current direction) + (i+1)*(j+1+1) + penalty(if any) to m pq me daldugaa....else ni daluuu current b daldenaaaaa. apnaa
(v+elogv) so around nlogn dijikstraa ki tc yee hotiii h yee hojaegaaa......

ques: why not usi time poll krke nikaal lo ...why brute?...kyuki bhaiii hmee chahieee thaaa ki min of both chahieee parity and !parity at that moment thats ittt
sirf isilieee

class Solution {
    long dp[][][];

    class Pair implements Comparable<Pair>{
        long cost;
        int i;
        int j;
        int parity;

        public Pair(long cost, int i, int j, int parity){
            this.cost=cost;
            this.i=i;
            this.j=j;
            this.parity=parity;
        }

        @Override
        public int compareTo(Pair p2){
            return (int)this.cost-(int)p2.cost;
        }
    }

    public long minCost(int m, int n, int[][] penalty) {
        dp=new long[m][n][2];
        for(long a[][]:dp){
            for(long b[]: a){
                Arrays.fill(b,Long.MAX_VALUE);
            }
        }
        dp[0][0][1]=1;

        PriorityQueue<Pair> pq=new PriorityQueue<>();
        pq.add(new Pair(1,0,0,1));

        while(!pq.isEmpty()){
            Pair p=pq.poll();
            long cost=p.cost;
            int i=p.i;
            int j=p.j;
            int parity=p.parity;
            
            if(cost>dp[i][j][parity]) continue; //big chance on getting outdated: however code still works mann

            if(parity==1){
                if(j-1>=0 && (dp[i][j-1][(parity+1)%2]> (cost+((i+1)*(j-1+1))+penalty[i][j]))){
                    dp[i][j-1][(parity+1)%2]=cost+((i+1)*(j-1+1))+penalty[i][j];
                    pq.add(new Pair(dp[i][j-1][(parity+1)%2],i,j-1,(parity+1)%2));
                }
                if(i-1>=0 && (dp[i-1][j][(parity+1)%2]> (cost+((i-1+1)*(j+1))+penalty[i][j]))){
                    dp[i-1][j][(parity+1)%2]=cost+((i-1+1)*(j+1))+penalty[i][j];
                    pq.add(new Pair(dp[i-1][j][(parity+1)%2],i-1,j,(parity+1)%2));
                }
                if(j+1<n && (dp[i][j+1][(parity+1)%2]> (cost+((i+1)*(j+1+1))))){
                    dp[i][j+1][(parity+1)%2]=cost+((i+1)*(j+1+1));
                    pq.add(new Pair(dp[i][j+1][(parity+1)%2],i,j+1,(parity+1)%2));
                }
                if(i+1<m && (dp[i+1][j][(parity+1)%2]> (cost+((i+1+1)*(j+1))))){
                    dp[i+1][j][(parity+1)%2]=cost+((i+1+1)*(j+1));
                    pq.add(new Pair(dp[i+1][j][(parity+1)%2],i+1,j,(parity+1)%2));
                }
                

            }else{
                if(j-1>=0 && (dp[i][j-1][(parity+1)%2]> (cost+((i+1)*(j-1+1))))){
                    dp[i][j-1][(parity+1)%2]=cost+((i+1)*(j-1+1));
                    pq.add(new Pair(dp[i][j-1][(parity+1)%2],i,j-1,(parity+1)%2));
                }
                if(i-1>=0 && (dp[i-1][j][(parity+1)%2]> (cost+((i-1+1)*(j+1))))){
                    dp[i-1][j][(parity+1)%2]=cost+((i-1+1)*(j+1));
                    pq.add(new Pair(dp[i-1][j][(parity+1)%2],i-1,j,(parity+1)%2));
                }

                if(j+1<n && (dp[i][j+1][(parity+1)%2]> (cost+((i+1)*(j+1+1))+penalty[i][j]))){
                    dp[i][j+1][(parity+1)%2]=cost+((i+1)*(j+1+1)+penalty[i][j]);
                    pq.add(new Pair(dp[i][j+1][(parity+1)%2],i,j+1,(parity+1)%2));
                }
                if(i+1<m && (dp[i+1][j][(parity+1)%2]> (cost+((i+1+1)*(j+1))+penalty[i][j]))){
                    dp[i+1][j][(parity+1)%2]=cost+((i+1+1)*(j+1)+penalty[i][j]);
                    pq.add(new Pair(dp[i+1][j][(parity+1)%2],i+1,j,(parity+1)%2));
                }

            }

            if(dp[i][j][(parity+1)%2]>cost+penalty[i][j]){
                dp[i][j][(parity+1)%2]=cost+penalty[i][j];
                pq.add(new Pair(dp[i][j][(parity+1)%2],i,j,(parity+1)%2));
            }
        }

        return Math.min(dp[m-1][n-1][0],dp[m-1][n-1][1]);

    }
}

 */

/* lc 815 bus routes:

least busses source to target to dhyan ana chahiee bfs me....
intuition kyaa bolta: 

u were given source heina orr ab sbki knowledge honi chahehiee heinaa ki konse stops route p konse konse bus aati h to hmne map bnaya orr usme store krliee indexes ki kaha kaha h..just indexes not stops

thenn hm source k sare elements legeee...and queue me daldie eg 1 k sareee indexes daldie....ek ek krkeee index khola....if niklgya destination to sizee dedo....vrna apnaa
if same indexxx h bhaii tb to nii kyuki champu thodi hu ki same index k brr brr daluga....if koi orr index h to daldoo bss thats it.....
iske liee mjhe visited array bhi rkhna pdegaa bhaiii ki check krrsku ki haa ye yeee to phle hi alr visited h to inko ni krnaa check thats it and u are good to gooo

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if(source==target) return 0;
        HashMap<Integer,List<Integer>> map=new HashMap<>();

        for(int i=0;i<routes.length;i++){
            for(int j=0;j<routes[i].length;j++){
                map.computeIfAbsent(routes[i][j],k-> new ArrayList<>()).add(i);
            }
        }

        Queue<Integer> q=new LinkedList<>();
         int vis[]=new int[routes.length];
        for(Integer a:map.getOrDefault(source,new ArrayList<>())){
            q.add(a);
            vis[a]=1;
        }

        int count=0;
       
       
        while(!q.isEmpty()){
            count=count+1;
            int sz=q.size();
            while(sz>0){
                int x=q.poll();
                int temp[]=routes[x];
              

                for(Integer a:temp){
                    if(a==target) return count;
                    List<Integer> temp2=map.get(a);

                    for(Integer b:temp2){
                        if(vis[b]!=1){
                            q.add(b);
                            vis[b]=1;
                        }
                    }
                }
                sz--;
            }
        }
        return -1;
    }
}
standard bfs it was just implementation error little 
 */

/* lc 3310: remove methods from project

normal dfs implementation it was bhaiii

class Solution {
    public void dfs(int vis[],int k, List<List<Integer>> adjList){
        vis[k]=1;
        for(Integer a:adjList.get(k)){
            if(vis[a]!=1){
                dfs(vis,a,adjList);
            }
        }
    }

    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
       List<List<Integer>> adjList=new ArrayList<>();
       for(int i=0;i<n;i++){
        adjList.add(new ArrayList<>());
       } 

       int vis[]=new int[n];
       for(int i=0;i<invocations.length;i++){
        adjList.get(invocations[i][0]).add(invocations[i][1]);
       }

       dfs(vis,k,adjList);
       boolean valid=true;

       for(int i=0;i<invocations.length;i++){
        if(vis[invocations[i][0]]!=1 && vis[invocations[i][1]]==1){
            valid=false;
            break;
        } 
       }

    

       List<Integer> ans=new ArrayList<>();

       for(int i=0;i<n;i++){
        if(!valid || vis[i]!=1){
            ans.add(i);
        }
       }
       return ans;
    }
}
 */

/* leetcode 3629: minimum jumps to reach end via prime teleportation

bhaijii jb bhi esaa jumps vali btt aee naa ki aage piche yaa kisi particular idx pe jaana h...to u shd think in terms of graph traversal
and min chahieee to obv dijikstraa dkhogee but the catch is heree cost at every thing is 1 so simplee apply bfs.....

jse hi you apply bfs....now queue lgegii and apniii level hrr ekk count and level ko check krtee rhogee and queue se nikaalte rhogeee
now ques iss graph kse bnaoge

so u must know prime number check by sieve of erastothenes methodd
  */


/* lc 3963: create grid with exactly one path

simple h bhaii normal apnaa full boundary traverse kroww top me left to right and then top to bottom,,,,

class Solution {
    public String[] createGrid(int m, int n) {
      StringBuilder sb=new StringBuilder();
      StringBuilder sb1=new StringBuilder();
      String[] ans=new String[m];
      int idx=0;

      for(int i=0;i<n;i++){
        sb.append('.');
        if(i!=n-1) sb1.append('#');
      } 
      sb1.append('.');
      String a=sb.toString();
      String b=sb1.toString();

      ans[idx++]=a;
    

      for(int i=1;i<m;i++){
        ans[idx++]=b;
      }

      return ans;


    }
}

create both strings phle hi as u have to add same strings: less tc
*/
