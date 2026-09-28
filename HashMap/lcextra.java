
/* lc 1807: evaluate bracket pairs of string

class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        HashMap<String,String> map=new HashMap<>();
        int n=s.length();
        StringBuilder sb=new StringBuilder();

        for(List<String> temp:knowledge){
            map.put(temp.get(0),temp.get(1));
        }

        int i=0;
        while(i<n){
            char ch=s.charAt(i);
            if(ch=='('){
                i+=1;
                StringBuilder temp=new StringBuilder();
                while(s.charAt(i)!=')'){
                    temp.append(s.charAt(i++));
                }
                String val="?";
                if(map.containsKey(temp.toString())){
                    val=map.get(temp.toString());
                }
                sb.append(val);
            }else{
                sb.append(ch);
            }
            i=i+1;
        }

        return sb.toString();
    }
}

wrote this approachh

mik approach:

same tc another clean approach

 StringBuilder result = new StringBuilder();
        StringBuilder temp = new StringBuilder();
        boolean bracketOpened = false;
        int i = 0;

        while (i < n) {
            char c = s.charAt(i);
            if (c == '(') {
                bracketOpened = true;
            } else if (c == ')') {
                result.append(mp.getOrDefault(temp.toString(), "?"));
                bracketOpened = false;
                temp = new StringBuilder();
            } else if (bracketOpened) {
                temp.append(c);
            } else {
                result.append(c);
            }

            i++;
        }

        return result.toString();
    }


or something:

StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < n) {
            if (s.charAt(i) == '(') {
                int j = s.indexOf(")", i + 1);
                String temp = s.substring(i + 1, j);
                result.append(mp.getOrDefault(temp, "?"));
                i = j;
            } else {
                result.append(s.charAt(i));
            }

            i++;
        }
        return result.toString();
 */