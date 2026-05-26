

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