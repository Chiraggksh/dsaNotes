package dsaNotes.Tries;

/* length of longest common prefix in all subarrays- lc 3043

bhaii jb bhi prefixx ki baat aaeee tohh tere dhyaan me prefix ana chahiee pta h kyu? coz tries are done this way onlyy

one thing to learn : to find number of digits do logbase10(num) +1 

lets think of efficient solution without trie:
toh jse 2 array di hui h phli array kee naa hrr ek element kee jitne bhi prefix bnskte h sets me utne daldooww and then takee 2nd array hrr number ka complete prefix check kroww and then check krow set me h yaa ni
andd bss fir jse hi pta chalaaa /10.../10 krte jaooo and then find length this is the solution

bhaii n^2 jo sochrha thaa usse toh bht behtrrr h yee 

class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        Set<Integer> set=new HashSet<>();

        for(int num:arr1){
            while(num>0){
                set.add(num);
                num=num/10;     
            }

        }

        int res=0;

        for(int num:arr2){
            while(!set.contains(num) && num>0){
                num=num/10;
            }
            if(num>0){
                res=Math.max(res,(int) Math.log10(num)+1);
            }
        }

        return res;
        
    }
}

iski tc: nlogN+mlogM
sc: nlogN isme dono me log base 10 h

yeee toh normal approach hogii then this can be done with tries as well 
 */
