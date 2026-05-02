package dsaNotes.Basics;


/* lc : 788 rotated digits:
 
bhaii mne socha ek ek element p jake 
class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();

    public Solution(){
        map.put(0,0);
        map.put(1,1);
        map.put(8,8);
        map.put(2,5);
        map.put(5,2);
        map.put(6,9);
        map.put(9,6);
    }
    public boolean isNice(int x){
        int b=x;
        int ans=0;

        while(b!=0){
            int c=b%10;
            if(c==3 || c==4 || c==7) return false;
            ans=(ans*10)+map.get(c);

            b=b/10;

        }

        if(ans==x) return false;
        return true;
    }

    public int rotatedDigits(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isNice(i)){
                count++;
            }
        }

        return count;
        
    }
} but it will break kyuki mera anss rotated form mee aara h mjhe rotate krnaa thee

so beshht approach ans nikaalne ki zrurt kyu h bss ye check krr ki 2,5,6,9 aara h yaa ni agar ek brr bhi aara h means digit change hogi and then u are good to go bhaiii
class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();

    public Solution(){
        map.put(0,0);
        map.put(1,1);
        map.put(8,8);
        map.put(2,5);
        map.put(5,2);
        map.put(6,9);
        map.put(9,6);
    }
    public boolean isNice(int x){
        while(x!=0){
            int c=x%10;
            if(c==3 || c==4 || c==7) return false;
            else if(c==2 || c==5 || c==6 || c==9) return true;
        

            x=x/10;

        }

        return false;
        
    }

    public int rotatedDigits(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isNice(i)){
                count++;
            }
        }

        return count;
        
    }
} both failedd bhaii ye bhi fail hgyaa 

now watch codestory with mik approach::

1) areee bhaii appraoch to sahi thi but ek glti krdii tune phle hi return kradia but ek btt bta agar 2,5,6,9 k baad koi invalid number aaya to? vo to fir b count krra h ni? hence think logically 

class Solution {
    HashMap<Integer,Integer> map=new HashMap<>();

    public Solution(){
        map.put(0,0);
        map.put(1,1);
        map.put(8,8);
        map.put(2,5);
        map.put(5,2);
        map.put(6,9);
        map.put(9,6);
    }
    public boolean isNice(int x){
        boolean changed=false;
        while(x!=0){
            int c=x%10;
            if(c==3 || c==4 || c==7) return false;
            else if(c==2 || c==5 || c==6 || c==9) changed=true;
        

            x=x/10;

        }

        return changed;
        
    }

    public int rotatedDigits(int n) {
        int count=0;

        for(int i=1;i<=n;i++){
            if(isNice(i)){
                count++;
            }
        }

        return count;
        
    }
}
tc: 0(n)* log base 10 (num)

now approach 2: baaki recursion and dp se hi hojaegaa
 */
