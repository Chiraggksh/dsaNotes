package dsaNotes.Greedy;
import java.util.*;


/* Assign cookies
okayy bhaii toh u are a parent and u have 2 arrays: ek toh children ki with their greed factor = [1,5,3,3,4] and cookies size=[4,2,1,2,1,3]
tera kaam h ki max bccho ko satisfy krna and bccha satisfy tbhi hoga jab usko cookie >= hunger milegaa thats

bhaii dekh good approach iss ki ya to ek ek cookie le and check krr ki vo bcha lelega then aage bdhta jaa but isme na zroori ni h ki hoga hi hogaa jwb
better iss hme kya chahiee ki jis bcche ki kam bhukh h usko chota dedo naa, taki bda vala bda khaa ske and dono ka pet bhrjaee hme maximum krna tha naa yee
toh sort krdo dono ko and ek ek krke chlte jaoo --> isse tera 2 ptr bhi lggjaega and concept bhi hojaegaa

tc: 0(nlogn+mlogm+min(l,m))
sc:0(1)

 */

class Cookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i=0;
        int j=0;

        while(i<g.length && j<s.length){
            if(g[i]<=s[j]){
                i++;
            }
            j++;
        }

        return i;
    }
}