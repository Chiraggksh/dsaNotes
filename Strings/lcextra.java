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

