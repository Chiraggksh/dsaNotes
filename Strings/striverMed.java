

/* sort character by frequency lc 451

class Solution {
    class Pair{
        char character;
        int frequency;

        public Pair(char character, int frequency){
            this.character=character;
            this.frequency=frequency;
        }
    }
    public String frequencySort(String s) {
        int n=s.length();
        Pair arr[]=new Pair[256];

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(arr[ch]==null){
                arr[ch]=new Pair(ch,1);
            }
            else{
                arr[ch].frequency++;
                

            }

        }

        Arrays.sort(arr, (a, b) -> {
            if(a == null && b == null) return 0;
            if(a == null) return 1;
            if(b == null) return -1;

            return b.frequency - a.frequency;
});

        StringBuilder sb=new StringBuilder();
        int i=0;

        while(i<arr.length && arr[i]!=null){
            Pair p=arr[i];
            char foundch=p.character;
            int foundfreq=p.frequency;

            for(int j=0;j<foundfreq;j++){
                sb.append(foundch);
            }
        
            i++;
        }

        return sb.toString();

        
    }
}
 */

/* lc 1614: maximum learning depths of paranthesis

class Solution {
    public int maxDepth(String s) {
        int max=0;
        int count=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                count++;
                max=Math.max(max,count);
            }
            if(s.charAt(i)==')'){
                count--;
            }
        }

        return max;
        
    }
}
 */

/* roman numerals to integer: lc 13

class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int val=0;
        int i=0;
        int n=s.length();

        while(i<n-1){
            char ch=s.charAt(i);

            if(ch=='I'){
                if(s.charAt(i+1)!='V' && s.charAt(i+1)!='X'){
                    val+=map.get(ch);
                }else{
                    val+=map.get(s.charAt(i+1))-1;
                    i++;
                }
            }
            else if(ch=='X'){
                if(s.charAt(i+1)!='L' && s.charAt(i+1)!='C'){
                    val+=map.get(ch);
                }else{
                    val+=map.get(s.charAt(i+1))-map.get(s.charAt(i));
                    i++;
                }
            }

            else if(ch=='C'){
                if(s.charAt(i+1)!='D' && s.charAt(i+1)!='M'){
                    val+=map.get(ch);
                }else{
                    val+=map.get(s.charAt(i+1))-map.get(s.charAt(i));
                    i++;
                }
            }

            else{
                val+=map.get(ch);
            }

            i++;
        }

        if(i==n-1){
            val+=map.get(s.charAt(n-1));
        }

        return val;

        
    }
} 

this was my approach now
striver: bhai observer krr shanti see dkhegaa to pta lgega jb char chotu h after the big tbhi subtractive pair lgraa h.....andd why u are having loop excessive logicc simple si baat
us char pe value minnus krde and baad me add
simplee hoajegaa


class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int val=0;
        int n=s.length();

        for(int i=0;i<n-1;i++){
            char ch=s.charAt(i);
            char ch1=s.charAt(i+1);

            if(map.get(ch)<map.get(ch1)){
                val-=map.get(ch);
            }else{
                val+=map.get(ch);
            }
        }

        val+=map.get(s.charAt(n-1));
        return val;

        
    }
}
 */