
/* DSU - disjoint sets union

dsu ek aisa concept h let me give you a scenario suppose m poochta hu node u and node v same component ke h ya ni?
toh normally tu traverse krega dfs/ bfs lgake heinaa and it will cost around 0(v+e) but what if i say u can find all this in constant time?

isme kaam ata h hmara dsu--> 2 functions hote h find parent and union (either by rank or by size)

union by rank smjhte h pehle:

ek rank array lelia and ek parent array leliaa: rank sari 0 and parent abhi jo node h usi se initialise sb alg alg h

now kuch steps hote h if union krna h:
1) find ultimate parent of both nodes
2) find rank of parent of u and parent of v
3) connect smallest to highest rank always...if same rank to kisi se bhi krdow connect but same rkhna eg: rank[u]++ and par[v]=u as simple as that

bss thats itt now example se smjhata hu consider there are 7 nodes 1,2,3,4,5,6,7
toh tune rank arr bnai= 0,0,0,0,0,0,0 and parent array: 1,2,3,4,5,6,7

now if union 1,2 --> same parent and same rank so rank[1]++ and par[2]=1 so 1,0,0,0,0,0,0 and 1,1,3,4,5,6,7
now union 2,3 --> pu=1 and pv=3 and rank 1 and 0 so 3 connected to 1 ....rank[1]++ and par[3]=1 2,0,0,0,0,0,0, and 1,1,1,4,5,6,7
union 4,5 --> same parent and same rank so 2,0,0,1,0,0,0 and 1,1,1,4,4,6,7
union 6,7 --> same so 2,0,0,1,0,1,0 and 1,1,1,4,4,6,6
union 5,6 --> pu=4 and pv=6 and rank 4=1 and rank 6=1 so 2,0,0,2,0,1,0 and 1,1,1,4,4,4,6

ab m question poochu does 1 and 7 belong to same group? find both ultimate parent if same to yess vrna ni

but bhaii ek btt ye bhi to dkh tu to kehrha tha ki 0(1) me miljaega but dont u think ultimate parent search krne me logn kaam krna pdegaa
hence we do path compression here:
jse hi ek brr find krte ho to array me changes krdoww ki bhaii uski value direct ultimate parent daldo taki krna na pde brr brr check
therefore union becomes O(4alpha)
dhyaan rkhna rank tbhi bdhegi jbb equal ranks hogi vrna ni vrna sirf parents ko set krdoww thats itt

now full code for dsu is as follows:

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


dsu by size?
simple size sbkaa 1 rkhoww jse phle hum rank 0 krre thee and then 

class DSU {

    List<Integer> parent;
    List<Integer> size;

    public DSU(int n) {

        parent = new ArrayList<>();
        size = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            parent.add(i);
            size.add(1);        // Initially every component has size 1
        }
    }

    public int findParent(int node) {

        if (node == parent.get(node))
            return node;

        int ulp = findParent(parent.get(node));
        parent.set(node, ulp);      // Path Compression

        return ulp;
    }

    public void union(int u, int v) {

        int pu = findParent(u);
        int pv = findParent(v);

        if (pu == pv)
            return;

        if (size.get(pu) < size.get(pv)) {

            parent.set(pu, pv);
            size.set(pv, size.get(pv) + size.get(pu));

        } else {

            parent.set(pv, pu);
            size.set(pu, size.get(pu) + size.get(pv));
        }
    }
}

as simple as that isme rank ka hisaab kitaab kchni hota bhaijii just simple apna jsee sizee ko add krte jaoo and parent set krdoww thats itt
 */

