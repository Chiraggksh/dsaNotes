/*
STRONGLY CONNECTED COMPONENTS - KOSARAJU's ALGORITHM
Bhai sabse pehle yee baat krte h ki strong connected components mtlb kya iska mtlb ye h ki agar 2 nodes die ho (in that component) to vo u->v bhi jaraha ho and v->u bhi jarha hu
it works only in directed graphs (kyuki obvious h) and strongly connected components ke andrr hi ese sare nodes hote h

THOUGHT PROCESS? -> kch ni h bhai dkh agar koi bhi traversal algo lgayga jse dfs, bfs to dikkt rhegi as you dont know ki konsa scc h tu sare nodes traverse krlega but how would you make sure ki yahi scc ke nodes h
to behtrr h ki jitne bhi edges h na unko reverse krdee agar reverse krdie to jitne edges scc ke part the vo to vahi rhege heinaa vo to kaan ulte pkdlo ya seedhe ek hi baat rhi so better vse rkho
and baaki agar ulte hgye to aap pura traverse ni krr paoge but here is this thing how to check starting node kiss tarike se dkhnaa h
thats where starting time and finishing time will come

ALGO
1- sort the edges according to finish time (isse hmee first element hmesha scc1 ka milega so we can tell ki yaha se dfs chlao tbhi pta lgega)
2- reverse the graph (kyuki yahi to thought process h)
3- do dfs (isse sirf scc ka nodes ayege)
 */
