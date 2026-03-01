package dsaNotes.GraphsN;
import java.util.*;

/* BASICS
graphs bhai non linear data structure h that is used to represent relationships among the nodes. It is g=(v,e) where v is nodes and e is edges
nodes actual entities hoti h where edges shows relationship between them
it is majorly used in social networks, gps and maps, computer networks, recommendation systems, ai and ml etcc bhtt jagah use hota h

undirected graphs: mtlb direction ni h hrrr nodes aapas me related h (dono direction se)
directed graphs: isme ek node relate krti h dusre node ko not both sides
weighted graphs: edges jo hoti h unka cost/time/distance hota h
unweighted graphs: edges doesnot have valuee

CYCLES IN GRAPHS:
bhaiii graphs me cycle means jis node se start hua tu usi node prr dobara phoch gyaa
there are 2 terms: undirected cyclic graphs, and directed acyclic graphs (dag) bss terms ka mtlbb smjho thats itt

PATH: path mtlb ek node se dusre node p jane me kya kya path lgra h 
DEGREE: degree mtlb nodes se kitne edges connected h 
        indegree mtlb hota h ki kitne edges us nodee p aarhe h and outdegree means kitne us nodes se bhrr jaare h

        ek property hmesha remember krioo : degree of graphs = 2* no of edges

Representations of graphs in java:
 graphs bhai 2 tariko se represent hoskte h either by adjacency matrix or either by adjacency list dono hi tarike h but better list vala tarika hota h as less space:
 n hmesha number of nodes btata h and m hmesha no of edges btata h

 Adjacency matrix: 

 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        int[][] graph = new int[v][v];

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        System.out.println("Enter edges (source destination):");

        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph[src][dest] = 1;
            graph[dest][src] = 1; // remove this line for directed graph
        }

        System.out.println("\nAdjacency Matrix:");

        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
iski sc:0(n^2) hence not appreciable so we use adjacency list in most cases

adjacency list:
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // initialize list
        for (int i = 0; i < v; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        System.out.println("Enter edges (source destination):");

        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph.get(src).add(dest);
            graph.get(dest).add(src); // remove for directed graph
        }

        System.out.println("\nAdjacency List:");

        for (int i = 0; i < v; i++) {
            System.out.print(i + " -> ");
            for (int neighbor : graph.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }

        sc.close();
    }

ek btt dhyaan rkhio ki iff weights hote edges mein too kya krte?
then ajacency matrix me 1 ki jgh toh weights daaldo and list me pairs ki form me store krr rhe hotee 
and ajcacency list me hum ese store krr skte h

class Edge {
    int dest;
    int weight;

    Edge(int d, int w) {
        dest = d;
        weight = w;
    }
}

public class WeightedGraph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();

        // initialize list
        for (int i = 0; i < v; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        System.out.println("Enter (source destination weight):");

        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            graph.get(src).add(new Edge(dest, wt));
            graph.get(dest).add(new Edge(src, wt)); // remove for directed
        }

        System.out.println("\nWeighted Adjacency List:");

        for (int i = 0; i < v; i++) {
            System.out.print(i + " -> ");
            for (Edge edge : graph.get(i)) {
                System.out.print("(" + edge.dest + ", " + edge.weight + ") ");
            }
            System.out.println();
        }

        sc.close();
    }
}

thats itt isse hmara pairs b store hgya weights ke sathh


Connected components:
bhai ek cheez hoti h keep this for learning purpose and how it actually is: zruri ni sare nodes connected ho kch ese bhi hoskte h ki new graph bnrha ho aisa kch so best way iss visited array lele and sbhi jtine bhi nodes h utne ki lele
fir koi bhi traversal algo lgae for i =0 to v (bfs(node)) thats itt and vis[i]=1 krtee jaoo bsss 
 */

/* TRAVERSALS: bfs and dfs

BFS: bfs bhai vahi h queues ko lekee chlta h and its so easyy tu ek brr kregaa sb smjh ajaega here queue is maintained and q me dalta rehga and usmee hrr ek node p traverse kregaa
isme tc: 0(v+2e) and sc: 0(3n) for queue, arr, and bfs list (if return list)

public class BFSDisconnected {

    static void bfs(ArrayList<ArrayList<Integer>> graph, int start, boolean[] visited) {
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int v = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < v; i++)
            graph.add(new ArrayList<>());

        System.out.print("Enter edges: ");
        int e = sc.nextInt();

        System.out.println("Enter edges:");
        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }

        boolean[] visited = new boolean[v];

        System.out.println("BFS Traversal of all components:");

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                bfs(graph, i, visited);
            }
        }

        sc.close();
    }
}


DFS: this is also same as bfs but isme queue ni lgti rather recursion lgti h ki brr br uss nodee p jake traverse krr rha h
iski tc:0(V+2e) and sc:0(n) as stack space, arr, etc in sbka near about 


public class DFSDisconnected {

    static void dfs(ArrayList<ArrayList<Integer>> graph, int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(graph, neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int v = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < v; i++)
            graph.add(new ArrayList<>());

        System.out.print("Enter edges: ");
        int e = sc.nextInt();

        System.out.println("Enter edges:");
        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }

        boolean[] visited = new boolean[v];

        System.out.println("DFS Traversal of all components:");

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                dfs(graph, i, visited);
            }
        }

        sc.close();
    }
}
 */

/* number of provinces
bhai isme terko matrix di hui h bss number of provinces btanee h ki kitne h so better option is traversal krle and visited arrays dekh jitni brr brr traversal hoga utna count++ krta rehh simpelll
tc: 0(n+V+2e) thats itt
 */

class NumberofProvinces {

    public void dfs(int i,List<List<Integer>> list, int vis[]){
        vis[i]=1;
        for(Integer a: list.get(i)){
            if(vis[a]==0){
                dfs(a,list,vis);
            }
        }
    }
    
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;

        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if (isConnected[i][j]==1){
                    list.get(i).add(j);

                }
            }

        }

        int vis[]=new int[n];
        int count=0;

        for(int i=0;i<n;i++){
            if(vis[i]==0){
                dfs(i,list,vis);
                count++;
            }

        }
        return count;

        
    }
}

/* number of islands
2d matrix di hui h bhaii terko bsss usme se 8 directions se island dhundnaa h
u have 

0110
0110
0010
0000
1101

so isme total islands h 3 : 

so tc:0(n^2) for loop in order to check for 1 and 0(n^2)*8 overall for dfs/bfs traversal ki itne mark hgyee h
 and  and sc: 0(n^2) for vis and 0(n^2) for queue is worst
 */


class IslandsDFS {

    static int[] rowDir = {-1,-1,-1, 0,0, 1,1,1};
    static int[] colDir = {-1, 0, 1,-1,1,-1,0,1};

    static void dfs(int r, int c, int[][] grid, boolean[][] visited) {
        visited[r][c] = true;

        for (int k = 0; k < 8; k++) {
            int newR = r + rowDir[k];
            int newC = c + colDir[k];

            if (newR >= 0 && newC >= 0 &&
                newR < grid.length && newC < grid[0].length &&
                grid[newR][newC] == 1 && !visited[newR][newC]) {

                dfs(newR, newC, grid, visited);
            }
        }
    }

    static int countIslands(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    dfs(i, j, grid, visited);
                    count++;
                }
            }
        }
        return count;
    }
}

class Pair {
    int row, col;

    Pair(int r, int c) {
        this.row = r;
        this.col = c;
    }
}
class IslandsBFS {

    static int[] rowDir = {-1,-1,-1, 0,0, 1,1,1};
    static int[] colDir = {-1, 0, 1,-1,1,-1,0,1};

    static void bfs(int r, int c, int[][] grid, boolean[][] visited) {
        Queue<Pair> q = new LinkedList<>();

        visited[r][c] = true;
        q.add(new Pair(r, c));

        while (!q.isEmpty()) {
            Pair curr = q.poll();

            for (int k = 0; k < 8; k++) {
                int newR = curr.row + rowDir[k];
                int newC = curr.col + colDir[k];

                if (newR >= 0 && newC >= 0 &&
                    newR < grid.length && newC < grid[0].length &&
                    grid[newR][newC] == 1 && !visited[newR][newC]) {

                    visited[newR][newC] = true;
                    q.add(new Pair(newR, newC));
                }
            }
        }
    }

    static int countIslands(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1 && !visited[i][j]) {
                    bfs(i, j, grid, visited);
                    count++;
                }
            }
        }
        return count;
    }
}

/*beautiful learning from this concept: bhai doubt yee tha ki chalo manlia queu mee add kr rhe h hum i,j jb bhi neighbour milrha then why cant we do vis[i][j] at starting of loop rather than what we are doing immediately after finding neighbour?
the anss iss ki hmara bfs break hojaegaa bhaii iski vjhseee.....multiple rows,cols queue me ajaegeee for eg 

11
11 h jsee tohh isme maanle 00 se start huaa tuu and tune queue me daldia 01 and 10 noww abhi visited ni h vooo.....then queue me aata h 10 fir hmne queu me daldia 11 ko and again at 01 : 11 add hogaa kyuki visited toh h ni
means hmari queue me 11 ki 2 entries h hence multiple entries so rule of the thumb always add the elements and mark them visited the moment u get the neighbour
 */


/*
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

//TIME COMPLEXITY FOR THIS -> O(n) for loop and O(V+2e) for traversal

//DISTANCE OF NEAREST CELL HAVING 1/0

class NearestCell {

    class Pair {
        int row;
        int col;
        int dist;

        public Pair(int row, int col, int dist) {
            this.row = row;
            this.col = col;
            this.dist = dist;
        }
    }

    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] ans = new int[n][m];
        int[][] vis = new int[n][m];
        Queue<Pair> q = new LinkedList<>();

        // Initialize queue with all 1's (sources)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    q.add(new Pair(i, j, 0));
                    vis[i][j] = 1; // Mark as visited immediately
                }
            }
        }

        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};

        while (!q.isEmpty()) {
            Pair p = q.poll();
            int row = p.row;
            int col = p.col;
            int dist = p.dist;

            ans[row][col] = dist;

            for (int i = 0; i < 4; i++) {
                int nrow = row + dx[i];
                int ncol = col + dy[i];

                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                    vis[nrow][ncol] == 0 && grid[nrow][ncol] == 0) {

                    vis[nrow][ncol] = 1;
                    q.add(new Pair(nrow, ncol, dist + 1));
                }
            }
        }

        // Convert 2D int array to ArrayList<ArrayList<Integer>>
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                temp.add(ans[i][j]);
            }
            res.add(temp);
        }

        return res;
    }
}

// **replace 0 with X
/*
Bhai ye tarikaa bht genwinn lgaa bc smjh hi ni aaya ki boundary h to kse kr skta hu dimaag bolrha flag lgalee and then traverse but agar dkhe to itni load lene ki zrurt kya hi h
simple observation ki boundary se related jo bhi honge vo sbhi nhi honge right?-> to sirf boundary pr traversal lgaloo simpell no?
usse bakarchodi ni rhegi and jo jo bcha jo visited ni h mtlb vo X me replace hojyegaa bss 
 */

class Replace{
    public void dfs(int i, int j, int n, int m, char[][] grid, int[][] vis, int[] dx, int[] dy) {
        vis[i][j] = 1;

        for (int k = 0; k < 4; k++) {
            int nrow = i + dx[k];
            int ncol = j + dy[k];

            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                grid[nrow][ncol] == 'O' && vis[nrow][ncol] == 0) {
                dfs(nrow, ncol, n, m, grid, vis, dx, dy);
            }
        }
    }

    public void fill(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] vis = new int[n][m];
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};

        // Step 1: Traverse boundary and mark all 'O's connected to boundary
        for (int j = 0; j < m; j++) {
            if (grid[0][j] == 'O' && vis[0][j] == 0)
                dfs(0, j, n, m, grid, vis, dx, dy);
            if (grid[n - 1][j] == 'O' && vis[n - 1][j] == 0)
                dfs(n - 1, j, n, m, grid, vis, dx, dy);
        }

        for (int i = 0; i < n; i++) {
            if (grid[i][0] == 'O' && vis[i][0] == 0)
                dfs(i, 0, n, m, grid, vis, dx, dy);
            if (grid[i][m - 1] == 'O' && vis[i][m - 1] == 0)
                dfs(i, m - 1, n, m, grid, vis, dx, dy);
        }

        // Step 2: Replace unvisited 'O' with 'X'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 'O' && vis[i][j] == 0)
                    grid[i][j] = 'X';
            }
        }
    }
}


 /*
NUMBER OF ENCLAVES
dekh bhai yee dono problem naa ek jaisi hi h ki boundary ko check krna hi pdega ki agar boundary me ek opening thread h toh usse linked sare elements bhi ni honge count
esee hi vo tha puranee vala toh isme 3 tareekee hoskte h 
lets revise all these 3 ways :

bfs, dfs and toggle one 
  */

  class Enclaves{
    // User function Template for Java


    
    public void dfs(int i,int j,int vis[][],int grid[][],int dx[],int dy[],int m,int n){
        vis[i][j]=1;
        
        for(int k=0;k<dx.length;k++){
            int nrow = i + dx[k];
            int ncol = j + dy[k];

            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                grid[nrow][ncol] == 1 && vis[nrow][ncol] == 0) {
                      dfs(nrow,ncol,vis,grid,dx,dy,m,n);
                }
        }
    }

    int numberOfEnclaves(int[][] grid) {

        // Your code here
        int n=grid.length;
        int m=grid[0].length;
        int dx[]={-1,0,1,0};
        int dy[]={0,1,0,-1};
        
        int vis[][]=new int[n][m];
        
        for(int j=0;j<m;j++){
            if(grid[0][j]==1 && vis[0][j]==0){
                dfs(0,j,vis,grid,dx,dy,m,n);
            }
            if(grid[n-1][j]==1 && vis[n-1][j]==0){
                dfs(n-1,j,vis,grid,dx,dy,m,n);
            }
        }
        
        for(int i=0;i<n;i++){
            if(grid[i][0]==1 && vis[i][0]==0){
                dfs(i,0,vis,grid,dx,dy,m,n);
            }
            
            if(grid[i][m-1]==1 && vis[i][m-1]==0){
                dfs(i,m-1,vis,grid,dx,dy,m,n);
            }
        }
        
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && vis[i][j]==0){
                    count++;
                }
            }
        }
        
        return count;
    }

  }

/*
ye toh h dfs vala portion ki bc traverse krte jao, bfs mein b sb same rehna h bss jo bhi boundaries condition h unko ek hi bari me queue mein add krdo, alg alg bhi krr skte ho but pure potential ke sath use kro na queue ka
so aaram se hum queue me dalte h boundary elements and then we see ki bkcc hmm ye sare visited h simple sober
now comes flag valaa part ki ksee krr skte h -> woww bhai ye bhi ek pyara concept h flag vala toh ki simple dfs lgao and if koi bhi element boundary condition me aajta h mtlb siyappa h
 */

//sample code:

/*
dfs(i,j,vis,grid,dx,dy){
vis[i][j]=1;
boolean enclosed=true;
if(i==0 || i==n-1 || j==0 || j==m-1){
    enclosed=false; // ye islie kiaa kyuki agar abhi hi return -1 krdega naa to boundary elements ko traverse ni krr paega tohh sirf value ko false krr jisko dkhkee hm check krege
}

for(boundary (bvc)&& grid(i,j)=1 && vis(i,j)=0){

      if(dfs==-1){enclosed=false;}
      else{
      count+=res;
      }

}

if(!enclosed){return -1;}
else{return count;}
}
 */

/*
DISTINCT ISLANDS -> ye b accha qosan h easy h bss shape ko sets ki form me save krloo thats it and return krdo size set ka
 */

 //code
 // User function Template for Java

class DistinctIslands {
    //ye vaala function normal hmne bnaya h taki hm string me change krr ske
    private String toString(int u,int v){
        return Integer.toString(u)+" "+Integer.toString(v);
    }
    
    public void dfs(int i,int j,int vis[][] ,int [][] grid,ArrayList<String> vec,int i0,int j0,int 
    dx[] ,int []dy,int n,int m){
        vis[i][j]=1;
        vec.add(toString(i-i0,j-j0));
        
        for(int k=0;k<dx.length;k++){
            int nrow = i + dx[k];
            int ncol = j + dy[k];

            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m &&
                grid[nrow][ncol] == 1 && vis[nrow][ncol] == 0) {
                      dfs(nrow,ncol,vis,grid,vec,i0,j0,dx,dy,n,m);
                }
        }
        
        
    }

    int countDistinctIslands(int[][] grid) {
        // Your Code here
        HashSet<ArrayList<String>> set=new HashSet<>();
        int n=grid.length;
        int m=grid[0].length;
        
        int vis[][]=new int[n][m];
        int[] dx = {-1,0,1,0}; int[] dy = {0,1,0,-1};
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && vis[i][j]==0){
                    ArrayList<String> vec=new ArrayList<>();
                    dfs(i,j,vis,grid,vec,i,j,dx,dy,n,m);
                    set.add(vec);
                }
            }
        }
        
        return set.size();
    }
}

/*
BIPARTITE GRAPHS? -> bhai isme agar tu sochra h ki normal parent vala cycle detection kaam krega to janaab ni tu vertices thodi check krra h tu toh color check krra h naa vo kse rkhega
therefore, we need a color array smjha? ab sbb link horha h? ab sbbb clear horha h? heinaa ki kse kse kya tha 
bs thats ittt hence we will use color array -> ab chahe tu yee bipartite bfs se krr ya dfs se krr ki farq penda
 */

 class Bipartite {
    
    public boolean bfs(int node,int color[], ArrayList<ArrayList<Integer>> list){
        Queue<Integer> q=new LinkedList<>();
        q.add(node);
        color[node]=0;
        
        while(!q.isEmpty()){
            int n=q.remove();
            
            for(Integer a: list.get(n)){
                if(color[a]==-1){
                    color[a]=1-color[n];
                    q.add(a);
                }
                else{
                    if(color[a]==color[n]){
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean isBipartite(int V, int[][] edges) {
    
        //normal list bnane ke liee from edges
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
        
        int color[]=new int[V];
        
        for(int i=0;i<V;i++){
            color[i]=-1;
        }
        
        for(int i=0;i<V;i++){
            if(color[i]==-1){
                if(bfs(i,color,list)==false){
                    return false;
                }
            }
        }
        
        return true;
    }
}


/*
DETECT CYCLE IN DIRECTED GRAPH?
bhai saaf seedhi baat h m purana vala kyu ni lgaa skta? kyuki purane concept me sbb undirected tha tohh hrr jagah ja skta tha but isme to aisa bhi possible hoskta h ki vo element visited ho
and still cycle na ho firr kya kroge? mtlb directed mein tmhari algo chudegiii ishliee think logically and have path knowledge 
how?
ki jo jo path ara h usko mark krta ja and if vo path ka hissa hota h toh cycle h vrna ni and obvv isme tu dfs hi lgaa skta h bss visited array rkh and path array rkh 
 */

 class DirectedCycle {
    
    public boolean dfs(int node, int vis[],  ArrayList<ArrayList<Integer>> list, int path[]){
        vis[node]=1;
        path[node]=1;
        
        for(Integer a:list.get(node)){
            if(vis[a]==0){
                if(dfs(a,vis,list,path)){return true;}
            }
            else if(path[a]==1){
                return true;
            }
        }
        
        path[node]=0;
        return false;
    }
    public boolean isCyclic(int V, int[][] edges) {
        // code here
        //normal list bnane ke liee from edges
        ArrayList<ArrayList<Integer>> list=new ArrayList<>();
        
        for(int i=0;i<V;i++){
            list.add(new ArrayList<>());
        }
        
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            
            list.get(u).add(v);
        }
        
        int vis[]=new int[V];
        int path[]=new int[V];
        
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                if(dfs(i,vis,list,path)){
                    return true;
                }
            }
        }
        return false;
    }
}


/*
WORD LADDER:
are bcc saaf seedhi baat h word dia hua h usi me transformation lgani h and if vo transformation wordlist me match krni chahie toh ye btao total kitni transformation lgegi simplee
toh tu kya krrskta h simple si baat h 
 */