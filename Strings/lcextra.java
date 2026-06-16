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

/* lc 3838: weighted word mapping

class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder sb=new StringBuilder();

        for(String word:words){
            int sum=0;
            for(int i=0;i<word.length();i++){
                char ch=word.charAt(i);
                sum+=weights[ch-'a'];

            }
            sum=sum%26;
            sum=25-sum;
            sb.append((char)(sum+'a'));
        }

        return sb.toString();
    }
}

bhaii isme learning kaa yee tha ki jb bhi mjhe character milta h and if i need to find its index i generally do ch-'a' isse array me index and baaki jagah bhi miljata h 
now what if i have to convert into character so i can just do (char) num+'a' isse vo convert krdeta h letter mee good learning

 */

/* lc 3612: process strings with special operations 1 

bhaii simple easy marked h yee to jo jo bolaa h bss vo krdoww simple implementation based h bss yee dkhna h delete and reverse ksee krte h and whats its time and space complexity?
dekhhh main thing here iss time complexity: 

baaki sabme 0(1) h tc but ab dkhh and soch if a#### aisa kch hota to hmari value phle a hoti then aa then aaa then aaaa....means 1,2,4,8,16 aisa kchh right--> 2^5 hoga sum ismee means n hote to 2^n thats itt
or agar mathematically b dkhega to sum of gp so we can say -> 2^0+2^1+2^2+2^3 ese eseee to formulaa: a* r^(n-1) r -1 soooo 2*2(n-1)/1 so overall 2^n thats itt 
and vse hiii sc: 0(2^n)

class Solution {
    public String processStr(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(ch=='*'){
                if(sb.length()>0)  sb.deleteCharAt(sb.length()-1);
            }
            else if(ch=='#') sb.append(sb.toString()); //this will result in 2^n kyuki it is somehow forming GP 2->4->8->16 etc
            else if(ch=='%') sb.reverse();
            else sb.append(ch);
        }

        return sb.toString();
    }
}
 */