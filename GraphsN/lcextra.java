package dsaNotes.GraphsN;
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