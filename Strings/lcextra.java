/* lc 2452 : words within 2 edits of dictionary

bhai iske constraint bht chotee h sooo aram se apnaa ek ek krkee checkk krrr brute force se question solve krr that would be besthht
trie ni lgaegeee hum -- tb use krte jb prefix matching hotiii 

class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> result = new ArrayList<>();

        for (String query : queries) {

            for (String s : dictionary) {
                int diff = 0;

                for (int i = 0; i < query.length(); i++) {
                    if (query.charAt(i) != s.charAt(i)) {
                        diff++;
                    }

                    if (diff > 2)
                        break;
                }

                if (diff <= 2) {
                    result.add(query);
                    break;
                }
            }
        }

        return result;
    }
}

normal brute approach tc:0(n*q*d)
 */

/* rotate string: lc 796

class Solution {
    public boolean rotateString(String s, String goal) {
        int n=s.length();
        if(n!=goal.length()) return false;

        for(int i=0;i<n;i++){
            if(s.charAt(i)==goal.charAt(0)){
                int k=0;
                boolean match=true;
                for(int j=i;j<n;j++){
                    if(s.charAt(j)!=goal.charAt(k++)){
                        match=false;
                        break;
                    }
                }
                for(int j=0;j<i && match;j++){
                    if(s.charAt(j)!=goal.charAt(k++)){
                        match=false;
                        break;
                    }
                }

                if(match) return true;
            }
        }

        return false;
    }
}

ye thi brute approach baaki approaches b dkhni h 
 */